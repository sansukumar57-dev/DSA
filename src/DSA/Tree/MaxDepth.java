package DSA.Tree;

class MaxDepth {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;

        Stack<TreeNode> stack = new Stack<>();
        Stack<Integer> depth = new Stack<>();

        stack.push(root);
        depth.push(1);

        int maxDepth = 0;

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            int level = depth.pop();

            maxDepth = Math.max(maxDepth, level);

            if (node.left != null) {
                stack.push(node.left);
                depth.push(level + 1);
            }

            if (node.right != null) {
                stack.push(node.right);
                depth.push(level + 1);
            }
        }

        return maxDepth;
    }
}