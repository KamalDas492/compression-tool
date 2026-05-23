package util;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.file.Path;

public class FileHandler {
    public static InputStream openInputStream(Path filePath) throws FileNotFoundException {
        return new BufferedInputStream(new FileInputStream(filePath.toFile()));
    }
}
