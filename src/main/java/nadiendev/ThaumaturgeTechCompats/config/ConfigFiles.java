package nadiendev.ThaumaturgeTechCompats.config;

import net.neoforged.fml.loading.FMLPaths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

/** Every config of the mod lives in config/ThaumaturgeTechCompats/ instead of loose in config/. */
public final class ConfigFiles {
    public static final String FOLDER = "ThaumaturgeTechCompats";
    private static final String OLD_PREFIX = "thaumaturgetechcompats-";
    private static final Logger LOGGER = LoggerFactory.getLogger("thaumaturgetechcompats");

    private ConfigFiles() {
    }

    /** Name to pass to registerConfig: the file inside the mod folder (NeoForge creates the folder if it is missing). */
    public static String path(String fileName) {
        return FOLDER + "/" + fileName;
    }

    /** Absolute path of a config file inside the mod folder, for code that reads a config before NeoForge loads it. */
    public static Path resolve(String fileName) {
        return FMLPaths.CONFIGDIR.get().resolve(FOLDER).resolve(fileName);
    }

    /** Moves the old loose thaumaturgetechcompats-*.toml files into the folder. Never overwrites a file already there. */
    public static void migrate() {
        Path configDir = FMLPaths.CONFIGDIR.get();
        Path folder = configDir.resolve(FOLDER);
        try (DirectoryStream<Path> files = Files.newDirectoryStream(configDir, OLD_PREFIX + "*.toml")) {
            for (Path old : files) {
                if (!Files.isRegularFile(old)) {
                    continue;
                }
                Path target = folder.resolve(old.getFileName().toString());
                try {
                    Files.createDirectories(folder);
                    if (Files.exists(target)) {
                        LOGGER.warn("Config {} already exists in {}/, leaving the old file {} where it is", target.getFileName(), FOLDER, old);
                        continue;
                    }
                    Files.move(old, target);
                    LOGGER.info("Moved config {} to {}/", old.getFileName(), FOLDER);
                } catch (IOException | RuntimeException exception) {
                    LOGGER.warn("Could not move config {} to {}/", old, FOLDER, exception);
                }
            }
        } catch (IOException | RuntimeException exception) {
            LOGGER.warn("Could not look for old configs in {}", configDir, exception);
        }
    }
}
