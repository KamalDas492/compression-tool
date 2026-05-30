package util;

import java.io.*;
import java.nio.file.Path;

public class FileHandler {
    public static InputStream openInputStream(Path filePath) throws FileNotFoundException {
        return new BufferedInputStream(new FileInputStream(filePath.toFile()));
    }

    public static OutputStream openOutputStream(Path filePath) throws FileNotFoundException {
        return new BufferedOutputStream(new FileOutputStream(filePath.toFile()));
    }
}
