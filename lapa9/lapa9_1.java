package lapa9;

public class lapa9_1
{
    static class Node {
        int x;
        Node left, right;

        Node(int x) {
            this.x = x;
        }
    }
    Node root;

    public void insert(int x) {
        root = insert(root, x);
    }

    private Node insert(Node n, int x) {
        if (n == null) return new Node(x);
        if (x < n.x) n.left = insert(n.left, x);
        if (x > n.x) n.right = insert(n.right, x);
        return n;
    }

    public void delete(int x) {
        root = delete(root, x);
    }

    private Node delete(Node n, int x) {
        if (n == null) return null;

        if (x < n.x) n.left = delete(n.left, x);
        else if (x > n.x) n.right = delete(n.right, x);
        else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;

            Node min = n.right;
            while (min.left != null) min = min.left;

            n.x = min.x;
            n.right = delete(n.right, min.x);
        }
        return n;
    }

    public boolean has(int x) {
        Node n = root;
        while (n != null) {
            if (n.x == x) return true;
            n = x < n.x ? n.left : n.right;
        }
        return false;
    }

    public String next(int x) {
        Node n = root;
        Integer resultat = null;

        while (n != null) {
            if (n.x > x) {
                resultat = n.x;
                n = n.left;
            } else n = n.right;
        }
        return resultat == null ? "none" : resultat.toString();
    }

    public String prev(int x) {
        Node n = root;
        Integer resultat = null;

        while (n != null) {
            if (n.x < x) {
                resultat = n.x;
                n = n.right;
            } else n = n.left;
        }
        return resultat == null ? "none" : resultat.toString();
    }
}
