
package com.learn.DataStructureAndAlgorithms.BinaryTrees;

import java.util.ArrayList;
import java.util.List;

public class PreOrderTraversal {

    public static void preOrder(TreeNode root, List<Integer> result) {

        if (root == null) {
            return;
        }

        result.add(root.data);

        preOrder(root.left, result);

        preOrder(root.right, result);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        List<Integer> result = new ArrayList<>();

        preOrder(root, result);

        System.out.println("Preorder Traversal: " + result);
    }
}
