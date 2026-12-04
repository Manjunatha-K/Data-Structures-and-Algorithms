package com.learn.DataStructureAndAlgorithms.BinaryTrees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class IterativeInOrderTraversal {

    private static List<Integer> printIterativeInOrderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        TreeNode node = root;
        while(true){
          if(node != null){
              st.push(node);
              node = node.left;
          }else{
              if(st.isEmpty())
                  break;
              node = st.pop();
              result.add(node.data);
              node = node.right;
          }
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

        List<Integer> result = printIterativeInOrderTraversal(root);
        result.forEach(System.out::println);
    }

}
