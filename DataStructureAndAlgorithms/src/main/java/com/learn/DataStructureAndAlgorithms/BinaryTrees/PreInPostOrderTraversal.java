
package com.learn.DataStructureAndAlgorithms.BinaryTrees;


import java.util.*;

public class PreInPostOrderTraversal {

    private static void preInPostTraversal(TreeNode root) {

        List<Integer> preOrder = new ArrayList<>();
        List<Integer> inOrder = new ArrayList<>();
        List<Integer> postOrder = new ArrayList<>();

        Stack<Pair<TreeNode, Integer>> st = new Stack<>();

        if (root == null)
            return;

        st.push(new Pair(root, 1));

        while (!st.isEmpty()) {

            Pair<TreeNode, Integer> it = st.pop();

            if (it.second == 1) {

                preOrder.add(it.first.data);
                it.second++;
                st.push(it);

                if (it.first.left != null) {
                    st.push(new Pair<>(it.first.left, 1));
                }
            }

            // State 2: Inorder
            else if (it.second == 2) {

                inOrder.add(it.first.data);
                it.second++;
                st.push(it);

                if (it.first.right != null) {
                    st.push(new Pair<>(it.first.right, 1));
                }
            }

            else {
                postOrder.add(it.first.data);
            }
        }

        System.out.println("Preorder: " + preOrder);
        System.out.println("Inorder: " + inOrder);
        System.out.println("Postorder: " + postOrder);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        preInPostTraversal(root);
    }
}
