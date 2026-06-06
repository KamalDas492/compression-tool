package tree;

public class HuffmanTree {
    private HuffmanNode root;
    private final String[] prefixCodes = new String[256];

    public HuffmanTree(HuffmanNode node) {
        this.root = node;
        if(root != null) {
            generatePrefixCodes(this.root, "");
        }
    }

    public HuffmanNode getRoot() {
        return root;
    }

    private void generatePrefixCodes(HuffmanNode currNode, String currPath) {
        if(currNode instanceof HuffmanLeafNode leafNode) {
            int unsignedByte = leafNode.getUnsignedByte();
            prefixCodes[unsignedByte] = currPath;
            return;
        } else {
            generatePrefixCodes(currNode.getLeftNode(), currPath + '0');
            generatePrefixCodes(currNode.getRightNode(), currPath + '1');
        }
    }

    public String getBitCode(int unsignedByte) {
        return prefixCodes[unsignedByte];
    }
}
