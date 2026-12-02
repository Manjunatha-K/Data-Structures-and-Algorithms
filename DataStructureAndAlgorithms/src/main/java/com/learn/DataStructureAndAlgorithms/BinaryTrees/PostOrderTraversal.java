package com.learn.DataStructureAndAlgorithms.BinaryTrees;

public class PostOrderTraversal {
    private static void printPostOrderTraversal(TreeNode root) {
        if (root == null)
            return;

        printPostOrderTraversal(root.left);
        printPostOrderTraversal(root.right);
        System.out.println(root.data);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);
        printPostOrderTraversal(root);
    }
}
