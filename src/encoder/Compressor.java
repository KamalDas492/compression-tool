package encoder;

import tree.HuffmanTree;
import tree.HuffmanTreeBuilder;
import util.BitWriter;
import util.FileHandler;
import util.FrequencyTable;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

public class Compressor {
    public void compress(Path srcFilePath, Path destFilePath) throws FileNotFoundException {
        try {
            int[] frequencies;
            try(InputStream inputStream = FileHandler.openInputStream(srcFilePath)) {
                FrequencyTable frequencyTable = new FrequencyTable();
                frequencyTable.buildFrequencyTableFromStream(inputStream);
                frequencies = frequencyTable.getFrequencyTable();
            }
            HuffmanTreeBuilder huffmanTreeBuilder = new HuffmanTreeBuilder();
            HuffmanTree huffmanTree = huffmanTreeBuilder.buildTree(frequencies);
            try(BitWriter writer = new BitWriter(FileHandler.openOutputStream(destFilePath));
                InputStream inputStream = FileHandler.openInputStream(srcFilePath)) {
                writer.writeHeader(frequencies);
                byte[] buffer = new byte[4096];
                int bytesRead;
                while((bytesRead = inputStream.read(buffer)) != -1) {
                    for(int i = 0; i < bytesRead; i++) {
                        int unsignedByte = buffer[i] & 0xFF;
                        String bitCode = huffmanTree.getBitCode(unsignedByte);
                        writer.writeBits(bitCode);
                    }
                }
            }


        } catch (Exception e) {
            System.err.println("Error while compression of: " + srcFilePath.toString() + "\n" +  e.getMessage());
        }

    }

    private HuffmanTree getHuffmanTree(Path srcFilePath) {
        try(InputStream inputStream = FileHandler.openInputStream(srcFilePath)) {
            FrequencyTable frequencyTable = new FrequencyTable();
            frequencyTable.buildFrequencyTableFromStream(inputStream);
            int[] frequencies = frequencyTable.getFrequencyTable();
            HuffmanTreeBuilder huffmanTreeBuilder = new HuffmanTreeBuilder();
            return huffmanTreeBuilder.buildTree(frequencies);
        } catch (IOException e) {
            System.err.println("Error getting Huffman tree from file: "+ srcFilePath.toString() + "\n" +  e.getMessage());
        }
        return null;
    }
}
