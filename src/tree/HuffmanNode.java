package tree;

public abstract class HuffmanNode implements Comparable<HuffmanNode>{
    private final int frequency;

    public HuffmanNode(int frequency) {
        this.frequency = frequency;
    }

    public int getFrequency() {
        return frequency;
    }

    public abstract boolean isLeaf();
    public abstract HuffmanNode getLeftNode();
    public abstract HuffmanNode getRightNode();

    @Override
    public int compareTo(HuffmanNode o) {
        return Integer.compare(this.frequency, o.frequency);
    }
}
