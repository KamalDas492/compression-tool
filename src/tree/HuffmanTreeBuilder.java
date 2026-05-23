package tree;

import java.util.PriorityQueue;

public class HuffmanTreeBuilder {
    public HuffmanTree buildTree(int[] frequencies) {
        PriorityQueue<HuffmanNode> minHeap = new PriorityQueue<>();
        for(int i = 0; i < frequencies.length; i++) {
            if(frequencies[i] > 0) {
                minHeap.offer(new HuffmanLeafNode(frequencies[i], i));
            }
        }

        if(minHeap.isEmpty()) {
            return new HuffmanTree(null);
        }

        while(minHeap.size() > 1) {
            HuffmanNode leftChild = minHeap.poll();
            HuffmanNode rightChild = minHeap.poll();
            HuffmanNode internalNode = new HuffmanInternalNode(leftChild, rightChild);
            minHeap.offer(internalNode);
        }

        return new HuffmanTree(minHeap.peek());
    }
}
