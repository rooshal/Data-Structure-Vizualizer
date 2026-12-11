import java.util.Scanner;

// PS No. 100 - Data Structure Visualizer
// All five data structures are implemented in this single Java file.
public class Data{
    private static final Scanner sc = new Scanner(System.in);
    private static final int CAPACITY = 5;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========== DATA STRUCTURE VISUALIZER ==========");
            System.out.println("1. Linked List");
            System.out.println("2. Stack");
            System.out.println("3. Queue");
            System.out.println("4. Binary Search Tree (BST)");
            System.out.println("5. AVL Tree");
            System.out.println("0. Exit");
            int choice = readInt("Choose a data structure: ");

            switch (choice) {
                case 1: linkedListMenu(); break;
                case 2: stackMenu(); break;
                case 3: queueMenu(); break;
                case 4: bstMenu(); break;
                case 5: avlMenu(); break;
                case 0:
                    System.out.println("Thank you for using Data Structure Visualizer!");
                    return;
                default:
                    System.out.println("Invalid choice. Please choose from 0 to 5.");
            }
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) return sc.nextInt();
            System.out.println("Invalid input. Please enter an integer.");
            sc.next();
        }
    }

    private static class ListNode {
        int data;
        ListNode next;
        ListNode(int data) { this.data = data; }
    }

    private static class LinkedList {
        ListNode head;

        void insertAtHead(int value) {
            ListNode node = new ListNode(value);
            node.next = head;
            head = node;
            System.out.println("Inserted " + value + " at the head.");
        }

        void deleteValue(int value) {
            if (head == null) {
                System.out.println("List is empty. Nothing to delete.");
                return;
            }
            if (head.data == value) {
                head = head.next;
                System.out.println("Deleted " + value + ".");
                return;
            }
            ListNode current = head;
            while (current.next != null && current.next.data != value) {
                current = current.next;
            }
            if (current.next == null) {
                System.out.println(value + " not found.");
            } else {
                current.next = current.next.next;
                System.out.println("Deleted " + value + ".");
            }
        }

        boolean search(int value) {
            ListNode current = head;
            while (current != null) {
                if (current.data == value) return true;
                current = current.next;
            }
            return false;
        }

        void display() {
            System.out.print("List: ");
            if (head == null) {
                System.out.println("NULL");
                return;
            }
            ListNode current = head;
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("NULL");
        }
    }

    private static void linkedListMenu() {
        LinkedList list = new LinkedList();
        while (true) {
            System.out.println("\n--- LINKED LIST ---");
            System.out.println("1. Insert at head  2. Delete value  3. Search  4. Display  0. Back");
            int choice = readInt("Choice: ");
            if (choice == 0) return;
            switch (choice) {
                case 1: list.insertAtHead(readInt("Enter value: ")); list.display(); break;
                case 2: list.deleteValue(readInt("Enter value to delete: ")); list.display(); break;
                case 3:
                    int value = readInt("Enter value to search: ");
                    System.out.println(list.search(value) ? "Value found." : "Value not found.");
                    break;
                case 4: list.display(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- STACK ----------------
    private static class Stack {
        int[] items = new int[CAPACITY];
        int top = -1;

        void push(int value) {
            if (top == CAPACITY - 1) {
                System.out.println("Stack Overflow. Stack is full.");
                return;
            }
            items[++top] = value;
            System.out.println("Pushed " + value + ".");
            display();
        }

        void pop() {
            if (top == -1) {
                System.out.println("Stack Underflow. Stack is empty.");
                return;
            }
            System.out.println("Popped: " + items[top--]);
            display();
        }

        void peek() {
            if (top == -1) System.out.println("Stack is empty.");
            else System.out.println("Top element: " + items[top]);
        }

        void display() {
            System.out.println("Stack (top to bottom):");
            if (top == -1) {
                System.out.println("| empty |");
                return;
            }
            for (int i = top; i >= 0; i--) {
                System.out.println("|  " + items[i] + (i == top ? "  | <- Top" : "  |"));
            }
        }
    }

    private static void stackMenu() {
        Stack stack = new Stack();
        while (true) {
            System.out.println("\n--- STACK (Capacity 5) ---");
            System.out.println("1. Push  2. Pop  3. Peek  4. Display  0. Back");
            int choice = readInt("Choice: ");
            if (choice == 0) return;
            switch (choice) {
                case 1: stack.push(readInt("Enter value: ")); break;
                case 2: stack.pop(); break;
                case 3: stack.peek(); break;
                case 4: stack.display(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- QUEUE ----------------
    private static class Queue {
        int[] items = new int[CAPACITY];
        int front = 0, rear = -1, size = 0;

        void enqueue(int value) {
            if (size == CAPACITY) {
                System.out.println("Queue Overflow. Queue is full.");
                return;
            }
            rear = (rear + 1) % CAPACITY;
            items[rear] = value;
            size++;
            System.out.println("Enqueued " + value + ".");
            display();
        }

        void dequeue() {
            if (size == 0) {
                System.out.println("Queue Underflow. Queue is empty.");
                return;
            }
            System.out.println("Dequeued: " + items[front]);
            front = (front + 1) % CAPACITY;
            size--;
            display();
        }

        void peek() {
            if (size == 0) System.out.println("Queue is empty.");
            else System.out.println("Front element: " + items[front]);
        }

        void display() {
            System.out.print("Queue (front to rear): ");
            if (size == 0) {
                System.out.println("[ empty ]");
                return;
            }
            for (int i = 0; i < size; i++) {
                System.out.print(items[(front + i) % CAPACITY]);
                if (i < size - 1) System.out.print(" <- ");
            }
            System.out.println();
        }
    }

    private static void queueMenu() {
        Queue queue = new Queue();
        while (true) {
            System.out.println("\n--- QUEUE (Capacity 5) ---");
            System.out.println("1. Enqueue  2. Dequeue  3. Peek  4. Display  0. Back");
            int choice = readInt("Choice: ");
            if (choice == 0) return;
            switch (choice) {
                case 1: queue.enqueue(readInt("Enter value: ")); break;
                case 2: queue.dequeue(); break;
                case 3: queue.peek(); break;
                case 4: queue.display(); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- BINARY SEARCH TREE ----------------
    private static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int data) { this.data = data; }
    }

    private static class BST {
        TreeNode root;

        TreeNode insert(TreeNode node, int value) {
            if (node == null) return new TreeNode(value);
            if (value < node.data) node.left = insert(node.left, value);
            else if (value > node.data) node.right = insert(node.right, value);
            else System.out.println("Duplicate value " + value + " is not allowed.");
            return node;
        }

        TreeNode delete(TreeNode node, int value) {
            if (node == null) return null;
            if (value < node.data) node.left = delete(node.left, value);
            else if (value > node.data) node.right = delete(node.right, value);
            else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                TreeNode successor = minimum(node.right);
                node.data = successor.data;
                node.right = delete(node.right, successor.data);
            }
            return node;
        }

        TreeNode minimum(TreeNode node) {
            while (node.left != null) node = node.left;
            return node;
        }

        boolean search(TreeNode node, int value) {
            if (node == null) return false;
            if (node.data == value) return true;
            return value < node.data ? search(node.left, value) : search(node.right, value);
        }

        void inorder(TreeNode node) {
            if (node != null) { inorder(node.left); System.out.print(node.data + " "); inorder(node.right); }
        }
        void preorder(TreeNode node) {
            if (node != null) { System.out.print(node.data + " "); preorder(node.left); preorder(node.right); }
        }
        void postorder(TreeNode node) {
            if (node != null) { postorder(node.left); postorder(node.right); System.out.print(node.data + " "); }
        }
        int height(TreeNode node) {
            if (node == null) return 0;
            return 1 + Math.max(height(node.left), height(node.right));
        }
    }

    private static void bstMenu() {
        BST tree = new BST();
        while (true) {
            System.out.println("\n--- BINARY SEARCH TREE ---");
            System.out.println("1. Insert  2. Delete  3. Search  4. Traversals and height  0. Back");
            int choice = readInt("Choice: ");
            if (choice == 0) return;
            switch (choice) {
                case 1:
                    int add = readInt("Enter value: ");
                    boolean existed = tree.search(tree.root, add);
                    tree.root = tree.insert(tree.root, add);
                    if (!existed) System.out.println("Inserted " + add + ".");
                    showBST(tree);
                    break;
                case 2:
                    int remove = readInt("Enter value to delete: ");
                    if (!tree.search(tree.root, remove)) System.out.println("Value not found.");
                    else { tree.root = tree.delete(tree.root, remove); System.out.println("Deleted " + remove + "."); }
                    showBST(tree);
                    break;
                case 3:
                    int find = readInt("Enter value to search: ");
                    System.out.println(tree.search(tree.root, find) ? "Value found." : "Value not found.");
                    break;
                case 4: showBST(tree); break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void showBST(BST tree) {
        System.out.print("Inorder: "); tree.inorder(tree.root);
        System.out.print("\nPreorder: "); tree.preorder(tree.root);
        System.out.print("\nPostorder: "); tree.postorder(tree.root);
        System.out.println("\nHeight: " + tree.height(tree.root));
    }

    // ---------------- AVL TREE ----------------
    private static class AVLNode {
        int data, height = 1;
        AVLNode left, right;
        AVLNode(int data) { this.data = data; }
    }

    private static class AVL {
        AVLNode root;

        int height(AVLNode node) { return node == null ? 0 : node.height; }
        int balance(AVLNode node) {
            return node == null ? 0 : height(node.left) - height(node.right);
        }
        void updateHeight(AVLNode node) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }

        AVLNode rightRotate(AVLNode y) {
            AVLNode x = y.left;
            AVLNode middle = x.right;
            x.right = y;
            y.left = middle;
            updateHeight(y);
            updateHeight(x);
            return x;
        }

        AVLNode leftRotate(AVLNode x) {
            AVLNode y = x.right;
            AVLNode middle = y.left;
            y.left = x;
            x.right = middle;
            updateHeight(x);
            updateHeight(y);
            return y;
        }

        AVLNode insert(AVLNode node, int value) {
            if (node == null) return new AVLNode(value);
            if (value < node.data) node.left = insert(node.left, value);
            else if (value > node.data) node.right = insert(node.right, value);
            else {
                System.out.println("Duplicate value " + value + " is not allowed.");
                return node;
            }

            updateHeight(node);
            int b = balance(node);

            // Left Left case
            if (b > 1 && value < node.left.data) return rightRotate(node);
            // Right Right case
            if (b < -1 && value > node.right.data) return leftRotate(node);
            // Left Right case
            if (b > 1 && value > node.left.data) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            // Right Left case
            if (b < -1 && value < node.right.data) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
            return node;
        }

        AVLNode minimum(AVLNode node) {
            while (node.left != null) node = node.left;
            return node;
        }

        AVLNode delete(AVLNode node, int value) {
            if (node == null) return null;
            if (value < node.data) node.left = delete(node.left, value);
            else if (value > node.data) node.right = delete(node.right, value);
            else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                AVLNode successor = minimum(node.right);
                node.data = successor.data;
                node.right = delete(node.right, successor.data);
            }

            updateHeight(node);
            int b = balance(node);
            if (b > 1 && balance(node.left) >= 0) return rightRotate(node); // LL
            if (b > 1 && balance(node.left) < 0) { // LR
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            if (b < -1 && balance(node.right) <= 0) return leftRotate(node); // RR
            if (b < -1 && balance(node.right) > 0) { // RL
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
            return node;
        }

        boolean search(AVLNode node, int value) {
            if (node == null) return false;
            if (node.data == value) return true;
            return value < node.data ? search(node.left, value) : search(node.right, value);
        }

        void inorder(AVLNode node) {
            if (node != null) { inorder(node.left); System.out.print(node.data + " "); inorder(node.right); }
        }

        void display(AVLNode node, String prefix, boolean isLeft) {
            if (node == null) return;
            System.out.println(prefix + (isLeft ? "|-- " : "\\-- ") + node.data);
            display(node.left, prefix + (isLeft ? "|   " : "    "), true);
            display(node.right, prefix + (isLeft ? "|   " : "    "), false);
        }
    }

    private static void avlMenu() {
        AVL tree = new AVL();
        while (true) {
            System.out.println("\n--- AVL TREE ---");
            System.out.println("1. Insert  2. Delete  3. Search  4. Display tree  5. Inorder and height  0. Back");
            int choice = readInt("Choice: ");
            if (choice == 0) return;
            switch (choice) {
                case 1:
                    int value = readInt("Enter value: ");
                    boolean existed = tree.search(tree.root, value);
                    tree.root = tree.insert(tree.root, value);
                    if (!existed) System.out.println("Inserted " + value + ".");
                    System.out.println("Tree after operation:");
                    tree.display(tree.root, "", false);
                    System.out.println("Height: " + tree.height(tree.root));
                    break;
                case 2:
                    int remove = readInt("Enter value to delete: ");
                    if (!tree.search(tree.root, remove)) {
                        System.out.println("Value not found.");
                    } else {
                        tree.root = tree.delete(tree.root, remove);
                        System.out.println("Deleted " + remove + " and rebalanced the tree.");
                        if (tree.root == null) System.out.println("Tree is empty.");
                        else tree.display(tree.root, "", false);
                        System.out.println("Height: " + tree.height(tree.root));
                    }
                    break;
                case 3:
                    int find = readInt("Enter value to search: ");
                    System.out.println(tree.search(tree.root, find) ? "Value found." : "Value not found.");
                    break;
                case 4:
                    if (tree.root == null) System.out.println("Tree is empty.");
                    else tree.display(tree.root, "", false);
                    break;
                case 5:
                    System.out.print("Inorder: "); tree.inorder(tree.root);
                    System.out.println("\\nHeight: " + tree.height(tree.root));
                    break;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}

