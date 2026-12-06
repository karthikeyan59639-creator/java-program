import java.util.Scanner;

class BinaryTree {

    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    Node root;
    private int index;
    private String expr;

    void buildFromString(String input) {
        if (input == null) {
            root = null;
            return;
        }
        this.expr = input.replaceAll("\\s+", "");
        this.index = 0;
        if (expr.isEmpty()) {
            root = null;
            return;
        }
        root = parseNode();
    }

    private Node parseNode() {
        if (index >= expr.length()) {
            return null;
        }

        while (index < expr.length() && (expr.charAt(index) == ',' || expr.charAt(index) == ')')) {
            index++;
        }
        if (index >= expr.length()) {
            return null;
        }

        int start = index;
        if (expr.charAt(index) == '-') {
            index++;
        }
        while (index < expr.length() && Character.isDigit(expr.charAt(index))) {
            index++;
        }

        if (start == index || (start + 1 == index && expr.charAt(start) == '-')) {
            return null;
        }

        int val = Integer.parseInt(expr.substring(start, index));
        if (val == -1) {
            return null;
        }

        Node node = new Node(val);

        if (index < expr.length() && expr.charAt(index) == '(') {
            index++; // consume '('

            // Left child
            if (index < expr.length() && expr.charAt(index) != ',' && expr.charAt(index) != ')') {
                node.left = parseNode();
            }

            // Right child (handles both comma-separated ",7)" and direct ")3(6,7)")
            if (index < expr.length() && expr.charAt(index) == ',') {
                index++; // consume ','
                if (index < expr.length() && expr.charAt(index) != ')') {
                    node.right = parseNode();
                }
            } else if (index < expr.length() && expr.charAt(index) != ')') {
                node.right = parseNode();
            }

            if (index < expr.length() && expr.charAt(index) == ')') {
                index++; // consume ')'
            }
        }

        return node;
    }

    void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    void displayPreorder() {
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        preorder(root);
        System.out.println();
    }
}

public class BinaryTreeTraversal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();

        System.out.println("==============================");
        System.out.println("       BINARY TREE");
        System.out.println("==============================");
        System.out.println("Name       : A. Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("==============================");

        System.out.print("Enter Tree: ");
        String input = sc.nextLine();

        tree.buildFromString(input);

        System.out.println("\nBinary Tree Created Successfully!");

        System.out.println("\nPreorder Traversal (DFS: Root -> Left -> Right):");
        tree.displayPreorder();

        System.out.println("\nTraversal Completed!");

        sc.close();
    }
}