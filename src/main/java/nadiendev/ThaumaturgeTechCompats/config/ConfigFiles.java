package nadiendev.ThaumaturgeTechCompats.config;

import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

/** All the configs of the mod live in config/ThaumaturgeTechCompats/ instead of loose in config/. */
public final class ConfigFiles {
    public static final String FOLDER = "ThaumaturgeTechCompats";

    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String OLD_PREFIX = "thaumaturgetechcompats-";

    private ConfigFiles() {
    }

    /** The name to register a config with: the file inside the folder of the mod. */
    public static String path(String fileName) {
        return FOLDER + "/" + fileName;
    }

    /** The folder of the mod inside the config folder of the game. */
    public static Path folder() {
        return FMLPaths.CONFIGDIR.get().resolve(FOLDER);
    }

    /** The real file of a config registered with {@link #path(String)}. */
    public static Path file(String fileName) {
        return folder().resolve(fileName);
    }

    /**
     * Creates the folder and moves the old loose thaumaturgetechcompats-*.toml files into it.
     * It never overwrites a file that already exists in the folder. Must run before any config is registered.
     */
    public static void migrate() {
        Path target = folder();
        try {
            Files.createDirectories(target);
        } catch (IOException exception) {
            LOGGER.warn("Could not create the config folder {}", target, exception);
            return;
        }
        Path configDir = FMLPaths.CONFIGDIR.get();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(configDir, OLD_PREFIX + "*.toml")) {
            for (Path old : stream) {
                if (!Files.isRegularFile(old)) {
                    continue;
                }
                Path destination = target.resolve(old.getFileName().toString());
                if (Files.exists(destination)) {
                    continue;
                }
                try {
                    Files.move(old, destination);
                    LOGGER.info("Moved the config {} to {}", old.getFileName(), destination);
                } catch (IOException | RuntimeException exception) {
                    LOGGER.warn("Could not move the config {} to {}", old, destination, exception);
                }
            }
        } catch (IOException | RuntimeException exception) {
            LOGGER.warn("Could not look for old configs in {}", configDir, exception);
        }
    }
}
