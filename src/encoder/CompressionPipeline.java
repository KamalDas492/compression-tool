package encoder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class CompressionPipeline {
    public static void runBatch(Path sourcePath, Path targetPath) {
        if(!Files.exists(sourcePath) || !Files.isDirectory(sourcePath)) {
            System.err.println("Source Path is not a valid directory");
            return;
        }
        try(Stream<Path> paths = Files.walk(sourcePath)) {
            paths.filter(Files::isRegularFile)
                    .forEach(filePath -> {
                        processSingleFile(filePath, targetPath);
                    });
            System.out.println("All files are processed!");
        } catch (IOException e) {
            System.err.println("Could not find or read the folder. Error: " + e.getMessage());
        }
    }

    private static void processSingleFile(Path filePath, Path targetFolderPath) {
        String compressedFileName = filePath.toAbsolutePath().normalize().getFileName().toString() + ".huff";
        Path destinationFile = targetFolderPath.resolve(compressedFileName).toAbsolutePath().normalize();
        try {
            if(Files.size(filePath) > Integer.MAX_VALUE) {
                throw new RuntimeException("File size should be less than 2GB");
            }
            Compressor compressor = new Compressor();
            compressor.compress(filePath, destinationFile);
        } catch (Exception e) {
            System.err.println("Error processing file: " + destinationFile.toString()+ "\n" + e.getMessage());
        }
    }

}
