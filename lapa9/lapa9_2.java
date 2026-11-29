package lapa9;

public class lapa9_2
{
    static class Node {
        int x, height = 1;
        Node left, right;

        Node(int x) {
            this.x = x;
        }
    }
    Node root;
    int height(Node n) {
        return n == null ? 0 : n.height;
    }
    int balance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }
    void update(Node n) {
        n.height = 1 + Math.max(height(n.left), height(n.right));
    }
    Node rotateRight(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;
        update(y);
        update(x);
        return x;
    }
    Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }
    Node fix(Node n) {
        update(n);
        if (balance(n) > 1) {
            if (balance(n.left) < 0)
                n.left = rotateLeft(n.left);
            return rotateRight(n);
        }

        if (balance(n) < -1) {
            if (balance(n.right) > 0)
                n.right = rotateRight(n.right);
            return rotateLeft(n);
        }
        return n;
    }
    public void insert(int x) {
        root = insert(root, x);
    }
    Node insert(Node n, int x) {
        if (n == null) return new Node(x);

        if (x < n.x) n.left = insert(n.left, x);
        else if (x > n.x) n.right = insert(n.right, x);
        else return n;

        return fix(n);
    }
    public void delete(int x) {
        root = delete(root, x);
    }
    Node delete(Node n, int x) {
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

        return fix(n);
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
