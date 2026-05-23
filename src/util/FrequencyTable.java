package util;

import java.io.IOException;
import java.io.InputStream;

public class FrequencyTable {
    private final int[] frequencyTable = new int[256];

    public void buildFrequencyTableFromStream(InputStream stream) throws IOException {
        byte[] buffer = new byte[4096];
        int bytesRead;
        while((bytesRead = stream.read(buffer)) != -1) {
            for(int i = 0; i < bytesRead; i++) {
                int unsignedByte = buffer[i] & 0xFF;
                frequencyTable[unsignedByte]++;
            }
        }
    }

    public int[] getFrequencyTable() {
        return frequencyTable;
    }
}
