import encoder.CompressionPipeline;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
//        Path actualFilesPath = Paths.get("src/resources/actual");
//        Path compressedFilesPath = Paths.get("src/resources/compressed");
//        Path decompressedFilesPath = Paths.get("src/resources/decompressed");
//
//        try(Stream<Path> paths = Files.walk(actualFilesPath)) {
//            paths.filter(Files::isRegularFile)
//                    .forEach(filePath -> {
//                        compressFile(filePath, compressedFilesPath.toAbsolutePath().toString());
//                    });
//        } catch (IOException e) {
//            System.err.println("Could not find or read the folder. Error: " + e.getMessage());
//        }
        if (args.length < 3) {
            System.err.println("Usage: java Main <mode: compress|decompress> <source-path> <target-path>");
            System.exit(1);
        }

        String mode = args[0].toLowerCase();
        Path sourcePath = Paths.get(args[1]);
        Path targetPath = Paths.get(args[2]);

        switch (mode) {
            case "compress":
                System.out.println("Executing Batch Compression Job...");
                CompressionPipeline.runBatch(sourcePath, targetPath);
                break;

            case "decompress":
                System.out.println("Executing Batch Decompression Job...");
                // DecompressionPipeline.runBatch(sourcePath, targetPath);
                break;

            default:
                System.err.println("Unknown mode: " + mode + ". Use 'compress' or 'decompress'.");
                System.exit(1);
        }
    }
}
