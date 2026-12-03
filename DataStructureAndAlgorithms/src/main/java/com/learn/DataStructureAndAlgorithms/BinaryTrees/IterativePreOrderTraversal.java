package com.learn.DataStructureAndAlgorithms.BinaryTrees;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativePreOrderTraversal {

    private static List<Integer> printIterativePreOrderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            TreeNode node = st.pop();
            result.add(node.data);
            if(node.right != null)
                st.push(node.right);
            if(node.left != null)
                st.push(node.left);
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

        List<Integer> result = printIterativePreOrderTraversal(root);
        result.forEach(System.out::println);
    }

}
