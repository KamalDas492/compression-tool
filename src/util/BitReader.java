package util;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class BitReader implements AutoCloseable{
    private final DataInputStream in;
    private int currByte;
    private int numBits;
    private int totalChars;

    public BitReader(InputStream inputStream) {
        this.in = new DataInputStream(inputStream);
    }
    public int getTotalChars() {
        return totalChars;
    }

    public int[] readHeader() throws IOException {
        int[] frequencies = new int[256];
        int uniqueNumbers = in.readInt();
        this.totalChars = in.readInt();
        for(int i = 0; i < uniqueNumbers; i++) {
            int byteVal = in.readUnsignedByte();
            int freq = in.readInt();
            frequencies[byteVal]= freq;
        }

        return frequencies;
    }

    public int readBit() throws IOException {
        if(numBits == 0) {
            currByte = in.read();
            if(currByte == -1) {
                return -1;
            }
            numBits = 8;
        }

        numBits--;
        return (currByte >>> numBits) & 1;
    }

    @Override
    public void close() throws Exception {
        in.close();
    }
}
