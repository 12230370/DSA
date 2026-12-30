import java.util.Scanner;

public class Tree {
    public static class Node {
        Node left;
        Node right;
        int data;

        public Node(int val) {
            this.data = val;
            left = null;
            right = null;
        }
    }

    public static Node create() {
        Node root = null;
        System.out.println("Enter The Data:");
        Scanner sc = new Scanner(System.in);
        int data = sc.nextInt();
        if (data == 0) {
            return null;
        } else {
            root = new Node(data);
        }
        System.out.println("Enter left child of" + root.data);
        root.left = create();
        System.out.println("Enter Right Child of" + root.data);
        root.right = create();
        return root;
    }

    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.println("" + root.data);
        inorder(root.right);
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.println("" + root.data);
        preorder(root.left);
        preorder(root.right);
    }

    public static void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.println("" + root.data);
    }

    public static void main(String args[]) {
        Node root = create();
        inorder(root);
        System.out.println();
        preorder(root);
        System.out.println();
        postorder(root);
    }
}