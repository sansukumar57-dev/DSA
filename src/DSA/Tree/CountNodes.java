package DSA.Tree;

class CountNodes {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = leftHeight(root);
        int right = rightHeight(root);

        // Perfect binary tree
        if (left == right) {
            return (1 << left) - 1;
        }

        // Count recursively
        return 1 + countNodes(root.left)
                 + countNodes(root.right);
    }

    private int leftHeight(TreeNode root) {
        int height = 0;

        while (root != null) {
            height++;
            root = root.left;
        }

        return height;
    }

    private int rightHeight(TreeNode root) {
        int height = 0;

        while (root != null) {
            height++;
            root = root.right;
        }

        return height;
    }
}