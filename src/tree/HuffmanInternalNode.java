package tree;

public class HuffmanInternalNode extends HuffmanNode{
    private final HuffmanNode leftNode;
    private final HuffmanNode rightNode;

    public HuffmanInternalNode(HuffmanNode leftNode, HuffmanNode rightNode) {
        super(leftNode.getFrequency() + rightNode.getFrequency());
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    @Override
    public boolean isLeaf() {
        return false;
    }

    @Override
    public HuffmanNode getLeftNode() {
        return leftNode;
    }

    @Override
    public HuffmanNode getRightNode() {
        return rightNode;
    }
}
