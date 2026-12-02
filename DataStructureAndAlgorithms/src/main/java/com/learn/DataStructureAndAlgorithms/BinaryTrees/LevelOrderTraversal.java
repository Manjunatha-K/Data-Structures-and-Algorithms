
package com.learn.DataStructureAndAlgorithms.BinaryTrees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {

    private static List<List<Integer>> printLevelOrderTraversal(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if (root == null)
            return result;
        q.offer(root);
        while (!q.isEmpty()) {

            List<Integer> sublist = new ArrayList<>();
            int size = q.size();
            for (int i = 0; i < size; i++) {

                TreeNode node = q.poll();
                sublist.add(node.data);
                if (node.left != null)
                    q.offer(node.left);
                if (node.right != null)
                    q.offer(node.right);
            }
            result.add(sublist);
        }
        return result;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);

        List<List<Integer>> result = printLevelOrderTraversal(root);
        result.forEach(System.out::println);
    }
}
