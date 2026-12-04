
package com.learn.DataStructureAndAlgorithms.BinaryTrees;

import java.util.*;

public class IterativePostOrderTraversal {

    private static List<Integer> postOrderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        if (root == null)
            return result;

        Stack<TreeNode> st1 = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();

        st1.push(root);

        while (!st1.isEmpty()) {

            TreeNode node = st1.pop();
            st2.push(node);

            if (node.left != null) {
                st1.push(node.left);
            }

            if (node.right != null) {
                st1.push(node.right);
            }
        }

        while (!st2.isEmpty()) {
            result.add(st2.pop().data);
        }

        return result;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        List<Integer> result = postOrderTraversal(root);

        System.out.println("Postorder: " + result);
    }
}
