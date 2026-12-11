class Node {
    int data, height;
    Node left, right;

    Node(int data) {
        this.data = data;
        height = 1;
    }
}

class Main {

    int height(Node n) {
        return n == null ? 0 : n.height;
    }

    int balance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;

        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    Node insert(Node root, int data) {
        if (root == null)
            return new Node(data);

        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);
        else
            return root;

        root.height = 1 + Math.max(height(root.left), height(root.right));

        int bal = balance(root);

        if (bal > 1 && data < root.left.data)
            return rightRotate(root);      

        if (bal < -1 && data > root.right.data)
            return leftRotate(root);       

        if (bal > 1 && data > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);      
        }

        if (bal < -1 && data < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);        
        }

        return root;
    }

    public static void main(String[] args) {
        Main at = new Main();
        Node root = null;

        root = at.insert(root, 30);
        root = at.insert(root, 20);
        root = at.insert(root, 10);
        System.out.println(root.data);
    }
}