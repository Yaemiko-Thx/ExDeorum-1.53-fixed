package thedarkcolour.exdeorum.client;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.NativeImage;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.forgespi.language.IModFileInfo;
import net.minecraftforge.forgespi.locating.IModFile;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;
import thedarkcolour.exdeorum.ExDeorum;

public class CompostColors {
    public static final String VANILLA_COMPOST_COLORS_FILE = "vanilla_compost_colors.txt";
    public static final Path COMPOST_COLORS_CONFIGS = Paths.get("config/exdeorum/compost_colors");
    public static final Object2ObjectOpenHashMap<Item, Vector3i> COLORS = new Object2ObjectOpenHashMap();
    public static final Vector3i DEFAULT_COLOR = new Vector3i(53, 168, 42);

    public static void loadColors() {
        COLORS.clear();
        loadVanilla();
        loadModded();
    }

    public static boolean isLoaded() {
        return !COLORS.isEmpty();
    }

    private static void loadVanilla() {
        Path vanillaColors = ModList.get().getModFileById("exdeorum").getFile().findResource(new String[]{"vanilla_compost_colors.txt"});
        if (!Files.exists(vanillaColors)) {
            if (ExDeorum.DEBUG) {
                debugCompute();
                export("minecraft");
            } else {
                ExDeorum.LOGGER.error("Failed to load vanilla colors!");
            }
        } else {
            readColorFile("minecraft", vanillaColors);
        }
    }

    private static void debugCompute() {
        TextureAtlas atlas = Minecraft.m_91087_().m_91304_().m_119428_(InventoryMenu.f_39692_);
        int atlasWidth = atlas.f_276067_;
        int atlasHeight = atlas.f_276070_;
        NativeImage image = new NativeImage(atlasWidth, atlasHeight, false);

        try {
            GlStateManager._bindTexture(atlas.m_117963_());
            image.m_85045_(0, false);

            for (Entry<ResourceKey<Item>, Item> entry : ForgeRegistries.ITEMS.getEntries()) {
                Item item = entry.getValue();
                BakedModel model = Minecraft.m_91087_().m_91291_().m_115103_().m_109394_(item);
                if (model != null) {
                    TextureAtlasSprite sprite = model.getParticleIcon(ModelData.EMPTY);
                    if (sprite.m_247685_().equals(InventoryMenu.f_39692_)) {
                        int width = sprite.m_245424_().m_246492_();
                        int height = sprite.m_245424_().m_245330_();
                        int pixels = 0;
                        int totalR = 0;
                        int totalG = 0;
                        int totalB = 0;

                        for (int i = sprite.f_118349_; i < sprite.f_118349_ + width; i++) {
                            for (int j = sprite.f_118350_; j < sprite.f_118350_ + height; j++) {
                                int pixel = image.m_84985_(i, j);
                                if (pixel != 0) {
                                    totalB += pixel >> 16 & 0xFF;
                                    totalG += pixel >> 8 & 0xFF;
                                    totalR += pixel & 0xFF;
                                    pixels++;
                                }
                            }
                        }

                        putColor(pixels, totalR, totalG, totalB, item);
                    }
                }
            }
        } catch (Throwable var19) {
            try {
                image.close();
            } catch (Throwable var18) {
                var19.addSuppressed(var18);
            }

            throw var19;
        }

        image.close();
    }

    private static void loadModded() {
        ObjectSet<String> readMods = readModdedColorFiles();

        for (Entry<ResourceKey<Item>, Item> entry : ForgeRegistries.ITEMS.getEntries()) {
            String modid = entry.getKey().m_135782_().m_135827_();
            if (!readMods.contains(modid)) {
                String id = entry.getKey().m_135782_().m_135815_();
                IModFileInfo modFile = ModList.get().getModFileById(modid);
                if (modFile != null) {
                    IModFile jarFile = modFile.getFile();
                    Path modelPath = jarFile.findResource(new String[]{"assets/" + modid + "/models/item/" + id + ".json"});
                    if (Files.exists(modelPath)) {
                        JsonObject modelJson = parseModelJson(modelPath, modid, id);
                        if (modelJson != null && modelJson.get("textures") instanceof JsonObject textureMap) {
                            String texture = findFirstTexture(textureMap);
                            if (texture != null) {
                                Path texturePath = jarFile.findResource(new String[]{"assets/" + modid + "/textures/" + texture + ".png"});
                                if (Files.exists(texturePath)) {
                                    try (InputStream stream = Files.newInputStream(texturePath)) {
                                        BufferedImage img = ImageIO.read(stream);
                                        int width = img.getWidth();
                                        int height = img.getHeight();
                                        int pixels = 0;
                                        int totalR = 0;
                                        int totalG = 0;
                                        int totalB = 0;

                                        for (int x = 0; x < width; x++) {
                                            for (int y = 0; y < height; y++) {
                                                int pixel = img.getRGB(x, y);
                                                if (pixel != 0) {
                                                    totalR += pixel >> 16 & 0xFF;
                                                    totalG += pixel >> 8 & 0xFF;
                                                    totalB += pixel & 0xFF;
                                                    pixels++;
                                                }
                                            }
                                        }

                                        putColor(pixels, totalR, totalG, totalB, entry.getValue());
                                        if (ExDeorum.DEBUG) {
                                            ExDeorum.LOGGER.debug("Item {}:{} has color {}", new Object[]{modid, id, COLORS.get(entry.getValue())});
                                        }
                                    } catch (IOException var26) {
                                        ExDeorum.LOGGER.error("Failed to read texture file for item {}:{}", modid, id);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Map<String, List<Item>> entries = COLORS.keySet()
            .stream()
            .sorted(Comparator.comparing(ForgeRegistries.ITEMS::getKey))
            .collect(Collectors.groupingBy(item -> ForgeRegistries.ITEMS.getKey(item).m_135827_()));

        for (Entry<String, List<Item>> entryx : entries.entrySet()) {
            if (!readMods.contains(entryx.getKey())) {
                export(entryx.getKey(), entryx.getValue());
            }
        }
    }

    @Nullable
    private static String findFirstTexture(JsonObject textureMap) {
        return textureMap.get("layer0") instanceof JsonPrimitive primitive ? new ResourceLocation(primitive.getAsString()).m_135815_() : null;
    }

    private static ObjectSet<String> readModdedColorFiles() {
        File colorsFolder = COMPOST_COLORS_CONFIGS.toFile();
        ObjectOpenHashSet<String> readMods = new ObjectOpenHashSet();
        readMods.add("minecraft");
        if (colorsFolder.exists() && colorsFolder.isDirectory()) {
            String[] children = colorsFolder.list();
            if (children != null) {
                for (String child : children) {
                    if (child.endsWith(".txt")) {
                        String modid = child.replace(".txt", "");
                        if (ModList.get().isLoaded(modid) && !modid.equals("minecraft") && readColorFile(modid, COMPOST_COLORS_CONFIGS.resolve(child))) {
                            readMods.add(modid);
                        }
                    }
                }
            }
        }

        return readMods;
    }

    @Nullable
    private static JsonObject parseModelJson(Path modelPath, String modid, String id) {
        try {
            JsonObject exception;
            try (
                InputStream stream = Files.newInputStream(modelPath);
                InputStreamReader streamReader = new InputStreamReader(stream);
            ) {
                try {
                    exception = GsonHelper.m_13864_(IOUtils.toString(streamReader));
                } catch (JsonParseException var9) {
                    ExDeorum.LOGGER.error("Failed to parse model file for item {}:{}", modid, id);
                    return null;
                }
            }

            return exception;
        } catch (IOException var12) {
            ExDeorum.LOGGER.error("Failed to read model file for item {}:{}", modid, id);
            return null;
        }
    }

    private static void putColor(int pixels, int totalR, int totalG, int totalB, Item item) {
        if (pixels > 0 && (totalR | totalG | totalB) != 0) {
            int tint = getTint(item);
            Color c;
            if (tint == 0) {
                c = new Color(totalR / pixels, totalG / pixels, totalB / pixels).brighter();
            } else {
                c = new Color(
                    (float)totalR / pixels / 255.0F * ((tint >> 16 & 0xFF) / 255.0F),
                    (float)totalG / pixels / 255.0F * ((tint >> 8 & 0xFF) / 255.0F),
                    (float)totalB / pixels / 255.0F * ((tint & 0xFF) / 255.0F)
                );
            }

            Vector3i color = new Vector3i(c.getRed(), c.getGreen(), c.getBlue());
            COLORS.put(item, color);
        }
    }

    private static int getTint(Item item) {
        return ExDeorum.DEBUG && FMLEnvironment.dist == Dist.CLIENT ? Minecraft.m_91087_().getItemColors().m_92676_(new ItemStack(item), 0) : 0;
    }

    private static boolean readColorFile(String modid, Path path) {
        try {
            boolean var21;
            try (
                InputStream stream = Files.newInputStream(path);
                InputStreamReader streamReader = new InputStreamReader(stream);
                BufferedReader reader = new BufferedReader(streamReader);
            ) {
                int readColors = 0;
                int lineNumber = 0;

                String line;
                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    if (!line.startsWith("//")) {
                        StringTokenizer tokenizer = new StringTokenizer(line, ", #");

                        try {
                            ResourceLocation id = new ResourceLocation(modid, tokenizer.nextToken());
                            Item item = (Item)ForgeRegistries.ITEMS.getValue(id);
                            String token = tokenizer.nextToken();
                            int color = Integer.parseInt(token, 16);
                            if (item != null && item != Items.f_41852_) {
                                readColors++;
                                COLORS.put(item, new Vector3i(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF));
                            } else {
                                ExDeorum.LOGGER.error("Failed to read line {} of compost colors file {} - Unknown item {}", new Object[]{lineNumber, path, id});
                            }
                        } catch (NoSuchElementException | NumberFormatException var16) {
                            ExDeorum.LOGGER
                                .error(
                                    "Failed to read line {} of compost colors file {} - Invalid format: {}", new Object[]{lineNumber, path, var16.getMessage()}
                                );
                        }
                    }
                }

                if (readColors > 0) {
                    ExDeorum.LOGGER.debug("Read {} compost colors from compost colors file {}", readColors, path);
                    return true;
                }

                ExDeorum.LOGGER.debug("Ignoring empty compost colors file {}", path);
                var21 = false;
            }

            return var21;
        } catch (IOException var20) {
            ExDeorum.LOGGER.error("Error reading colors file {} : {}", path, var20);
            return false;
        }
    }

    public static void export(String modid) {
        export(
            modid,
            COLORS.keySet()
                .stream()
                .filter(key -> ForgeRegistries.ITEMS.getKey(key).m_135827_().equals(modid))
                .sorted(Comparator.comparing(ForgeRegistries.ITEMS::getKey))
                .toList()
        );
    }

    private static void export(String modid, List<Item> sortedToExport) {
        try {
            if (createConfigFolder(COMPOST_COLORS_CONFIGS)) {
                Path path = COMPOST_COLORS_CONFIGS.resolve(modid + ".txt");
                File file = path.toFile();
                if (file.exists() && file.delete() || file.createNewFile()) {
                    try (
                        FileWriter fileWriter = new FileWriter(file);
                        BufferedWriter writer = new BufferedWriter(fileWriter);
                    ) {
                        ArrayList<Item> alphabeticalItems = new ArrayList<>(sortedToExport);
                        alphabeticalItems.sort(Comparator.comparing(itemx -> ForgeRegistries.ITEMS.getKey(itemx).m_135815_()));
                        writer.write(
                            "// Compost colors for " + modid + ". You may add your own colors, change existing ones, or remove colors that aren't needed.\n"
                        );

                        for (Item item : alphabeticalItems) {
                            if (COLORS.containsKey(item)) {
                                writer.write(ForgeRegistries.ITEMS.getKey(item).m_135815_());
                                writer.write(", #");
                                Vector3i colorVec = (Vector3i)COLORS.get(item);
                                writer.write(Integer.toHexString(new Color(colorVec.x, colorVec.y, colorVec.z).getRGB() & 16777215));
                                writer.write(10);
                            }
                        }
                    }

                    return;
                }
            }

            ExDeorum.LOGGER.error("Unable to save compost colors for mod \"{}\"", modid);
        } catch (IOException var14) {
            var14.printStackTrace();
        }
    }

    public static boolean createConfigFolder(Path configPath) {
        File colorsFolder = configPath.toFile();
        File configFolder = configPath.getParent().toFile();
        return (configFolder.exists() || configFolder.mkdir()) && (colorsFolder.exists() || colorsFolder.mkdir());
    }
}
