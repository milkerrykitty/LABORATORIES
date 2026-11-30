package lapa9;

public class lapa9_1
{
    static class Node {
        int value;
        Node left, right;

        Node(int value) {
            this.value = value;
        }
    }
    Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.value) node.left = insert(node.left, value);
        if (value > node.value) node.right = insert(node.right, value);
        return node;
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    private Node delete(Node node, int value) {
        if (node == null) return null;

        if (value < node.value) node.left = delete(node.left, value);
        else if (value > node.value) node.right = delete(node.right, value);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            Node smallest = node.right;
            while (smallest.left != null) smallest = smallest.left;

            node.value = smallest.value;
            node.right = delete(node.right, smallest.value);
        }
        return node;
    }

    public boolean has(int value) {
        Node node = root;
        while (node != null) {
            if (node.value == value) return true;
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    public String next(int value) {
        Node node = root;
        Integer found = null;

        while (node != null) {
            if (node.value > value) {
                found = node.value;
                node = node.left;
            } else node = node.right;
        }
        return found == null ? "none" : found.toString();
    }

    public String prev(int value) {
        Node node = root;
        Integer found = null;

        while (node != null) {
            if (node.value < value) {
                found = node.value;
                node = node.right;
            } else node = node.left;
        }
        return found == null ? "none" : found.toString();
    }
}
