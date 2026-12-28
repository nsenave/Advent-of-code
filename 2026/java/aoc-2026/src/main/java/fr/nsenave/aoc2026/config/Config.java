package fr.nsenave.aoc2026.config;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Config {

    private static final String PROPERTY_FILE_NAME = "config.properties";
    private static final String INPUTS_FOLDER_PROP = "inputs.folder";

    private static Config CONFIG;

    private Path inputsFolder;

    private Config() {
        loadProperties();
    }

    void loadProperties() {
        Properties properties = new Properties();
        try(InputStream configInputStream = this.getClass().getClassLoader().getResourceAsStream(PROPERTY_FILE_NAME)) {
            if (configInputStream == null)
                throw new ConfigurationException(PROPERTY_FILE_NAME + " file not found.");
            properties.load(configInputStream);
            String value = properties.getProperty(INPUTS_FOLDER_PROP);
            if (value == null)
                throw new ConfigurationException("Property " + INPUTS_FOLDER_PROP + " is not defined.");
            inputsFolder = Path.of(value);
            if (Files.notExists(inputsFolder))
                throw new ConfigurationException("The directory: " + inputsFolder + " doesn't exist.");
            if (! Files.isDirectory(inputsFolder))
                throw new ConfigurationException(inputsFolder + " is not a directory.");
        } catch (IOException ioException) {
            throw new ConfigurationException("Unable to read " + PROPERTY_FILE_NAME + " file.");
        }
    }

    public static Path resolveInputPath(String fileName) throws FileNotFoundException {
        if (CONFIG == null)
            CONFIG = new Config();
        Path resolved = CONFIG.inputsFolder.resolve(fileName);
        if (Files.notExists(resolved))
            throw new FileNotFoundException("File: " + fileName + " doesn't exist in inputs folder.");
        return resolved;
    }

}
