public class Problem1 {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Approach:
    // We use a recursive method spanning from the given root node downwards. 
    // The depth to traverse is indicated by 'k'. For each step down into a left or right child, 
    // 'k' decreases by 1. When 'k' reaches 0, we've hit the targeted depth.
    // At this depth, we print the node's data. If we hit a null node or k becomes less than 0, 
    // it's a dead-end or invalid state and we just return.
    public static void printNodesAtDistanceK(Node root, int k) {
        if (root == null || k < 0) {
            return;
        }
        if (k == 0) {
            System.out.print(root.data + " ");
            return;
        }
        printNodesAtDistanceK(root.left, k - 1);
        printNodesAtDistanceK(root.right, k - 1);
    }

    public static void main(String[] args) {
        // Constructing a sample binary tree:
        //        1
        //       / \
        //      2   3
        //     / \ /
        //    4  5 8
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(8);
        
        int k = 2;
        System.out.println("Nodes at distance " + k + " from the root:");
        printNodesAtDistanceK(root, k);
        System.out.println();
    }
}
