package Tree;

public class PrintInRange {

    public static class Node {

        Node left;
        Node right;
        int val;

        Node(int val) {
            this.val = val;
        }
    }

    public static Node insert(Node root, int val) {

        if (root == null) {
            root = new Node(val);
            return root;
        }

        if (root.val > val) {
            insert(root.left, val);
        } else {
            insert(root.right, val);
        }
        return root;
    }

    public static void printInRangeMethod(Node root, int x, int y) {
        if (root == null) {
            return;
        }
        if (root.val >= x && root.val <= y) {
            printInRangeMethod(root.left, x, y);

            System.out.println(root.val);
            printInRangeMethod(root.right, x, y);
        } else if (root.val >= y) {
            printInRangeMethod(root.left, x, y);
        } else {
            printInRangeMethod(root.right, x, y);
        }
    }

    public static void main(String[] args) {
        int values[] = { 5, 1, 3, 4, 2, 7 };
        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }
    }
}
// 5
// / \
// 1 7
// \
// 3
// / \
// 2 4