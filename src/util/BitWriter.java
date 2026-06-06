package util;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class BitWriter implements AutoCloseable{
    private final DataOutputStream out;
    private int currByte = 0;
    private int numBits = 0;

    public BitWriter(OutputStream out) {
        this.out = new DataOutputStream(out);
    }

    public void writeHeader(int[] frquencies) throws IOException {
        int uniqueNum = 0;
        int totalChar = 0;
        for(int freq: frquencies) {
            if(freq > 0) uniqueNum++;
            totalChar += freq;
        }

        out.writeInt(uniqueNum);
        out.writeInt(totalChar);
        for(int i = 0; i < frquencies.length; i++) {
            if(frquencies[i] > 0) {
                out.writeByte(i);
                out.writeInt(frquencies[i]);
            }
        }
    }

    public void writeBits(String bitString) throws IOException {
        for(int i = 0; i < bitString.length(); i++) {
            char bitChar = bitString.charAt(i);
            currByte <<= 1;
            if(bitChar == '1') {
                currByte |= 1;
            }
            numBits++;
            if(numBits == 8) {
                out.write(currByte);
                currByte = 0;
                numBits = 0;
            }
        }
    }

    public void flush() throws IOException{
        if(numBits > 0) {
            currByte <<= (8 - numBits);
            out.write(currByte);
            currByte = 0;
            numBits = 0;
        }
        out.flush();
    }

    @Override
    public void close() throws Exception {
        flush();
        out.close();
    }
}
