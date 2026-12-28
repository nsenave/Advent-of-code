package fr.nsenave.aoc2026;

import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;

public class TestResourceHelper {

    public static Path resourcePath(String relativePath) throws FileNotFoundException {
        try {
            URL resource = TestResourceHelper.class.getClassLoader().getResource(relativePath);
            if (resource == null)
                throw new FileNotFoundException("Resource " + relativePath + " not found.");
            return Path.of(resource.toURI());
        } catch (URISyntaxException e) {
            throw new FileNotFoundException("Unable to create URI for resource: " + relativePath);
        }
    }

}
