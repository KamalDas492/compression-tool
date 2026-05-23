package tree;

public class HuffmanLeafNode extends HuffmanNode{
    private final int unsignedByte;

    public HuffmanLeafNode(int frequency, int dataByte) {
        super(frequency);
        this.unsignedByte = dataByte;
    }

    @Override
    public boolean isLeaf() {
        return true;
    }

    @Override
    public HuffmanNode getLeftNode() {
        return null;
    }

    @Override
    public HuffmanNode getRightNode() {
        return null;
    }

    public int getUnsignedByte() {
        return unsignedByte;
    }
}
