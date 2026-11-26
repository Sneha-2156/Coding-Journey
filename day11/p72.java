package day11;
//Binary Tree Preorder Traversal
/**Analysis:
Preorder binary tree traversal is a classic interview problem about trees. The key to
solve this problem is to understand the following:
• What is preorder? (parent node is processed before its children)
• Use Stack from Java Core library
The key is using a stack to store left and right children, and push right child first so
that it is processed after the left child.
**/
class p72 {

    
    public static void preorderTraversal(Node root) {
        if (root == null) {
        return;
    }

        // Visit the root node
        System.out.print(root.data + " ");

        // Traverse left subtree
        preorderTraversal(root.left);

        // Traverse right subtree
        preorderTraversal(root.right);
    }


    static class Node {
        Integer data;
        Node left;
        Node right;

        Node(Integer data) {
            this.data = data;
        }

    }


    public static void main(String[] args) {
        // Create a sample binary tree
        Node node1 = new Node(1);
        node1.left = new Node(2);
        node1.right = new Node(3);

        Node node2 = new Node(4);
        node2.left = new Node(5);
        node2.right = new Node(6);

        Node node3 = new Node(7);
        node3.left = new Node(8);
        node3.right = new Node(9);

        Node root = node1;

        
        System.out.println("PreOrder Traversal of Tree:");
        preorderTraversal(root);
    }
}
