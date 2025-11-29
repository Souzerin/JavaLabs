import java.util.*;

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class BinaryTree {
    TreeNode root;

    public BinaryTree() {
        root = null;
    }

    

    public void preOrder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    public void inOrder(TreeNode node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }

    public void postOrder(TreeNode node) {
        if (node == null) return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + " ");
    }

    public void levelOrder() {
        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }

    public int height(TreeNode node) {
        if (node == null) return 0;
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }

    

    public void buildFullBinaryTree() {
        root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
    }

    public boolean isFull(TreeNode node) {
        if (node == null) return true;

        if (node.left == null && node.right == null) return true;

        if (node.left != null && node.right != null) {
            return isFull(node.left) && isFull(node.right);
        }

        return false;
    }

    

    public TreeNode insertBST(TreeNode node, int data) {
        if (node == null) {
            return new TreeNode(data);
        }

        if (data < node.data) {
            node.left = insertBST(node.left, data);
        } else if (data > node.data) {
            node.right = insertBST(node.right, data);
        }

        return node;
    }

    public void buildBST(int[] values) {
        for (int value : values) {
            root = insertBST(root, value);
        }
    }

    

    public TreeNode sortedArrayToBST(int[] arr, int start, int end) {
        if (start > end) return null;

        int mid = (start + end) / 2;
        TreeNode node = new TreeNode(arr[mid]);

        node.left = sortedArrayToBST(arr, start, mid - 1);
        node.right = sortedArrayToBST(arr, mid + 1, end);

        return node;
    }

    public void buildBalancedTree(int[] sortedArray) {
        root = sortedArrayToBST(sortedArray, 0, sortedArray.length - 1);
    }

    

    public void insertlevord(int data) {
        TreeNode newNode = new TreeNode(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.add(current.right);
            }
        }
    }

    public void delete(int key) {
        if (root == null) return;

        TreeNode nodeToDelete = null;
        TreeNode deepestNode = null;
        TreeNode parentOfDeepest = null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.data == key) {
                nodeToDelete = current;
            }

            if (current.left != null) {
                queue.add(current.left);
                parentOfDeepest = current;
                deepestNode = current.left;
            }

            if (current.right != null) {
                queue.add(current.right);
                parentOfDeepest = current;
                deepestNode = current.right;
            }
        }

        if (nodeToDelete == null) return;

        nodeToDelete.data = deepestNode.data;

        if (parentOfDeepest.left == deepestNode) {
            parentOfDeepest.left = null;
        } else {
            parentOfDeepest.right = null;
        }
    }
}