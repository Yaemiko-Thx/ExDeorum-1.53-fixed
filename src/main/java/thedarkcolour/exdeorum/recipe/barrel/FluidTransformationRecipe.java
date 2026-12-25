package thedarkcolour.exdeorum.recipe.barrel;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.Objects;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;
import thedarkcolour.exdeorum.recipe.BlockPredicate;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.WeightedList;
import thedarkcolour.exdeorum.registry.ERecipeSerializers;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

public class FluidTransformationRecipe implements Recipe<Container> {
    private final ResourceLocation id;
    public final Fluid baseFluid;
    public final Fluid resultFluid;
    public final int resultColor;
    public final BlockPredicate catalyst;
    public final WeightedList<BlockState> byproducts;
    public final int duration;

    public FluidTransformationRecipe(
        ResourceLocation id, Fluid baseFluid, Fluid resultFluid, int resultColor, BlockPredicate catalyst, WeightedList<BlockState> byproducts, int duration
    ) {
        this.id = id;
        this.baseFluid = baseFluid;
        this.resultFluid = resultFluid;
        this.resultColor = resultColor;
        this.catalyst = catalyst;
        this.byproducts = byproducts;
        this.duration = duration;
    }

    public boolean m_5818_(Container pContainer, Level pLevel) {
        return false;
    }

    public ItemStack m_5874_(Container pContainer, RegistryAccess pRegistryAccess) {
        return ItemStack.f_41583_;
    }

    public boolean m_8004_(int pWidth, int pHeight) {
        return false;
    }

    public ItemStack m_8043_(RegistryAccess pRegistryAccess) {
        return ItemStack.f_41583_;
    }

    public ResourceLocation m_6423_() {
        return this.id;
    }

    public RecipeSerializer<?> m_7707_() {
        return (RecipeSerializer<?>)ERecipeSerializers.BARREL_FLUID_TRANSFORMATION.get();
    }

    public RecipeType<?> m_6671_() {
        return (RecipeType<?>)ERecipeTypes.BARREL_FLUID_TRANSFORMATION.get();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            FluidTransformationRecipe that = (FluidTransformationRecipe)o;
            return this.resultColor == that.resultColor
                && this.duration == that.duration
                && Objects.equals(this.id, that.id)
                && Objects.equals(this.baseFluid, that.baseFluid)
                && Objects.equals(this.resultFluid, that.resultFluid)
                && Objects.equals(this.catalyst, that.catalyst)
                && Objects.equals(this.byproducts, that.byproducts);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.baseFluid, this.resultFluid, this.resultColor, this.catalyst, this.byproducts, this.duration);
    }

    public static class Serializer implements RecipeSerializer<FluidTransformationRecipe> {
        public FluidTransformationRecipe fromJson(ResourceLocation id, JsonObject json) {
            Fluid baseFluid = RecipeUtil.readFluid(json, "base_fluid");
            Fluid resultFluid = RecipeUtil.readFluid(json, "result_fluid");
            int resultColor = GsonHelper.m_13927_(json, "result_color");
            int duration = GsonHelper.m_13927_(json, "duration");
            BlockPredicate catalyst = RecipeUtil.readBlockPredicate(id, json, "catalyst");
            WeightedList<BlockState> byproducts = WeightedList.fromJson(
                json.getAsJsonArray("byproducts"), element -> element.isJsonPrimitive() ? RecipeUtil.parseBlockState(element.getAsString()) : null
            );
            if (catalyst == null) {
                throw new JsonSyntaxException("Failed to read barrel fluid transformation recipe catalyst");
            } else if (byproducts == null) {
                throw new JsonSyntaxException("Failed to read barrel fluid transformation recipe byproducts");
            } else {
                return new FluidTransformationRecipe(id, baseFluid, resultFluid, resultColor, catalyst, byproducts, duration);
            }
        }

        public void toNetwork(FriendlyByteBuf buffer, FluidTransformationRecipe recipe) {
            buffer.writeRegistryId(ForgeRegistries.FLUIDS, recipe.baseFluid);
            buffer.writeRegistryId(ForgeRegistries.FLUIDS, recipe.resultFluid);
            buffer.writeInt(recipe.resultColor);
            recipe.catalyst.toNetwork(buffer);
            recipe.byproducts.toNetwork(buffer, (buf, state) -> buf.m_236818_(Block.f_49791_, state));
            buffer.m_130130_(recipe.duration);
        }

        @Nullable
        public FluidTransformationRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            Fluid baseFluid = (Fluid)buffer.readRegistryId();
            Fluid resultFluid = (Fluid)buffer.readRegistryId();
            int resultColor = buffer.readInt();
            BlockPredicate catalyst = RecipeUtil.readBlockPredicateNetwork(id, buffer);
            if (catalyst == null) {
                return null;
            } else {
                WeightedList<BlockState> byproducts = WeightedList.fromNetwork(buffer, buf -> (BlockState)buf.m_236816_(Block.f_49791_));
                int duration = buffer.m_130242_();
                return new FluidTransformationRecipe(id, baseFluid, resultFluid, resultColor, catalyst, byproducts, duration);
            }
        }
    }
}
