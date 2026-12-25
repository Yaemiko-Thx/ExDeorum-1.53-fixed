package thedarkcolour.exdeorum.blockentity.logic;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import thedarkcolour.exdeorum.config.EConfig;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.tag.EItemTags;

public class SieveLogic {
    private final SieveLogic.Owner owner;
    private final boolean mechanical;
    private ItemStack contents = ItemStack.f_41583_;
    protected ItemStack mesh = ItemStack.f_41583_;
    private float progress;
    private float efficiency;
    private int fortune;
    private long lastTime = 0L;
    private final long minInterval;

    public SieveLogic(SieveLogic.Owner owner, boolean mechanical) {
        this.owner = owner;
        this.mechanical = mechanical;
        this.minInterval = ((Integer)EConfig.SERVER.sieveIntervalTicks.get()).intValue();
    }

    public ItemStack getMesh() {
        return this.mesh;
    }

    public boolean isValidInput(ItemStack stack) {
        return !this.getDropsFor(stack).isEmpty();
    }

    public boolean isValidMesh(ItemStack stack) {
        return stack.m_204117_(EItemTags.SIEVE_MESHES);
    }

    public void startSifting(ItemStack stack) {
        this.contents = stack;
        this.owner.markUpdated();
    }

    public void sift(float incrementProgress, long time) {
        if (time >= this.lastTime + this.minInterval) {
            this.lastTime = time;
            this.progress = this.progress + incrementProgress * this.efficiency;
            if (this.progress >= 0.99999F) {
                ServerLevel level = this.owner.getServerLevel();
                LootContext context = RecipeUtil.emptyLootContext(level);
                RandomSource rand = level.f_46441_;
                boolean limitDrops = this.contents.m_41720_() == Items.f_151016_ && (Boolean)EConfig.SERVER.limitMossSieveDrops.get();
                boolean handledAnyDrops = false;
                boolean hasDrops = false;

                for (SieveRecipe recipe : this.getDropsFor(this.contents)) {
                    int amount = this.getResultAmount(recipe, context, rand);

                    while (amount > 0) {
                        hasDrops = true;
                        ItemStack result = new ItemStack(recipe.result, 1);
                        result.m_41751_(recipe.getResultNbt());
                        int stackAmount = Math.min(amount, recipe.result.getMaxStackSize(result));
                        result.m_41764_(stackAmount);
                        amount -= stackAmount;
                        boolean handleDrop = this.owner.handleResultItem(result, level, rand);
                        handledAnyDrops = handledAnyDrops || handleDrop;
                        if (limitDrops && rand.m_188503_(5) != 0) {
                            break;
                        }
                    }
                }

                if (!handledAnyDrops && hasDrops) {
                    this.progress = 1.0F;
                } else {
                    this.contents = ItemStack.f_41583_;
                    this.progress = 0.0F;
                }
            }

            this.owner.markUpdated();
        }
    }

    protected List<? extends SieveRecipe> getDropsFor(ItemStack contents) {
        return RecipeUtil.getSieveRecipes(this.mesh.m_41720_(), contents);
    }

    protected int getResultAmount(SieveRecipe recipe, LootContext context, RandomSource rand) {
        if (recipe.byHandOnly && this.mechanical) {
            return 0;
        } else {
            int amount = recipe.resultAmount.m_142683_(context);

            for (int i = 0; i < this.fortune; i++) {
                if (rand.m_188501_() < 0.3F) {
                    amount += recipe.resultAmount.m_142683_(context);
                }
            }

            return amount;
        }
    }

    public void setMesh(ItemStack mesh) {
        this.setMesh(mesh, true);
    }

    public void setMesh(ItemStack mesh, boolean needsUpdate) {
        this.mesh = mesh;
        this.efficiency = 1.0F + mesh.getEnchantmentLevel(Enchantments.f_44984_) * 0.17F;
        this.fortune = mesh.getEnchantmentLevel(Enchantments.f_44987_);
        if (mesh.m_41619_()) {
            this.progress = 0.0F;
            this.contents = ItemStack.f_41583_;
        }

        if (needsUpdate) {
            this.owner.markUpdated();
        }
    }

    public void saveNbt(CompoundTag nbt) {
        if (!this.contents.m_41619_()) {
            nbt.m_128365_("contents", this.contents.serializeNBT());
        }

        if (!this.mechanical && !this.mesh.m_41619_()) {
            nbt.m_128365_("mesh", this.mesh.m_41739_(new CompoundTag()));
        }

        nbt.m_128350_("progress", this.progress);
    }

    public void loadNbt(CompoundTag nbt) {
        if (nbt.m_128441_("contents")) {
            this.contents = ItemStack.m_41712_(nbt.m_128469_("contents"));
        } else {
            this.contents = ItemStack.f_41583_;
        }

        if (nbt.m_128435_("progress") == 2) {
            this.progress = nbt.m_128448_("progress") / 100.0F;
        } else {
            this.progress = nbt.m_128457_("progress");
        }

        if (!this.mechanical) {
            if (nbt.m_128441_("mesh")) {
                this.setMesh(ItemStack.m_41712_(nbt.m_128469_("mesh")), false);
            } else {
                this.setMesh(ItemStack.f_41583_, false);
            }
        }
    }

    public ItemStack getContents() {
        return this.contents;
    }

    public void setContents(ItemStack contents) {
        this.contents = contents;
    }

    public float getProgress() {
        return this.progress;
    }

    public void setProgress(float progress) {
        this.progress = progress;
    }

    public interface Owner {
        ServerLevel getServerLevel();

        boolean handleResultItem(ItemStack var1, ServerLevel var2, RandomSource var3);

        void markUpdated();

        SieveLogic getLogic();
    }
}
