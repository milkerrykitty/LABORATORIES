package lapa9;

public class lapa9_2
{
    static class Node {
        int value, height = 1;
        Node left, right;

        Node(int value) {
            this.value = value;
        }
    }
    Node root;

    int height(Node node) {
        return node == null ? 0 : node.height;
    }

    int balance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    void updateHeight(Node node) {
        node.height = 1 + Math.max(height(node.left), height(node.right));
    }

    Node rotateRight(Node top) {
        Node newTop = top.left;
        top.left = newTop.right;
        newTop.right = top;
        updateHeight(top);
        updateHeight(newTop);
        return newTop;
    }

    Node rotateLeft(Node top) {
        Node newTop = top.right;
        top.right = newTop.left;
        newTop.left = top;
        updateHeight(top);
        updateHeight(newTop);
        return newTop;
    }

    Node rebalance(Node node) {
        updateHeight(node);

        if (balance(node) > 1) {
            if (balance(node.left) < 0)
                node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        if (balance(node) < -1) {
            if (balance(node.right) > 0)
                node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    public void insert(int value) {
        root = insert(root, value);
    }

    Node insert(Node node, int value) {
        if (node == null) return new Node(value);

        if (value < node.value) node.left = insert(node.left, value);
        else if (value > node.value) node.right = insert(node.right, value);
        else return node;

        return rebalance(node);
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    Node delete(Node node, int value) {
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

        return rebalance(node);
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
