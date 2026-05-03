import java.util.Iterator;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Node> {

    public class Node {
        K key;
        V value;
        Node left, right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }
    }

    private Node root;
    private int size = 0;

    public int size() {
        return size;
    }


    public void put(K key, V value) {
        if (root == null) {
            root = new Node(key, value);
            size++;
            return;
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            parent = current;
            int cmp = key.compareTo(current.key);

            if (cmp < 0)
                current = current.left;
            else if (cmp > 0)
                current = current.right;
            else {
                current.value = value; // update
                return;
            }
        }

        int cmp = key.compareTo(parent.key);
        if (cmp < 0)
            parent.left = new Node(key, value);
        else
            parent.right = new Node(key, value);

        size++;
    }


    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0)
                current = current.left;
            else if (cmp > 0)
                current = current.right;
            else
                return current.value;
        }

        return null;
    }


    public void delete(K key) {
        Node parent = null;
        Node current = root;


        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (key.compareTo(current.key) < 0)
                current = current.left;
            else
                current = current.right;
        }

        if (current == null) return;

        size--;


        if (current.left == null && current.right == null) {
            if (current == root)
                root = null;
            else if (parent.left == current)
                parent.left = null;
            else
                parent.right = null;
        }


        else if (current.left == null || current.right == null) {
            Node child = (current.left != null) ? current.left : current.right;

            if (current == root)
                root = child;
            else if (parent.left == current)
                parent.left = child;
            else
                parent.right = child;
        }


        else {
            Node successorParent = current;
            Node successor = current.right;


            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }


            current.key = successor.key;
            current.value = successor.value;

            // удаляем successor
            if (successorParent.left == successor)
                successorParent.left = successor.right;
            else
                successorParent.right = successor.right;
        }
    }


    public Iterator<Node> iterator() {
        return new Iterator<Node>() {

            Stack<Node> stack = new Stack<>();
            Node current = root;

            {

                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }
            }

            public boolean hasNext() {
                return !stack.isEmpty();
            }

            public Node next() {
                Node node = stack.pop();

                Node temp = node.right;
                while (temp != null) {
                    stack.push(temp);
                    temp = temp.left;
                }

                return node;
            }
        };
    }
}
