package decoder;

import tree.HuffmanLeafNode;
import tree.HuffmanNode;
import tree.HuffmanTree;
import tree.HuffmanTreeBuilder;
import util.BitReader;
import util.FileHandler;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;

public class Decompressor {
    public void decompress(Path srcFilePath, Path destFilePath) {
        try{
            try(BitReader reader = new BitReader(FileHandler.openInputStream(srcFilePath)); OutputStream out = FileHandler.openOutputStream(destFilePath)) {
                int[] frequencies = reader.readHeader();
                int totalChar = reader.getTotalChars();
                int charsDecoded = 0;
                HuffmanTreeBuilder huffmanTreeBuilder = new HuffmanTreeBuilder();
                HuffmanTree huffmanTree = huffmanTreeBuilder.buildTree(frequencies);
                HuffmanNode root = huffmanTree.getRoot();

                while(charsDecoded < totalChar) {
                    HuffmanNode currNode = root;
                    while(!currNode.isLeaf()) {
                        int bit = reader.readBit();
                        if(bit == 0) {
                            currNode = currNode.getLeftNode();
                        } else {
                            currNode = currNode.getRightNode();
                        }
                    }

                    if(currNode instanceof HuffmanLeafNode leafNode) {
                        out.write(leafNode.getUnsignedByte());
                        charsDecoded++;
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
