public class Main {
    public static void main(String[] args) {

        MyHashTable<MyTestingClass, Integer> table = new MyHashTable<>(11);


        for (int i = 0; i < 10000; i++) {
            table.put(new MyTestingClass(i), i);
        }


        System.out.println("Size: " + table.size());


        table.printBuckets();


        System.out.println("Get key 500: " +
                table.get(new MyTestingClass(500)));


        table.remove(new MyTestingClass(500));
        System.out.println("After remove: " +
                table.get(new MyTestingClass(500)));
        BST<Integer, String> tree = new BST<>();


        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(8, "C");
        tree.put(1, "D");
        tree.put(3, "E");

        System.out.println("Size: " + tree.size());


        System.out.println("Get 3: " + tree.get(3));


        System.out.println("In-order traversal:");
        for (var node : tree) {
            System.out.println(node.getKey() + " -> " + node.getValue());
        }


        tree.delete(2);

        System.out.println("After delete 2:");
        for (var node : tree) {
            System.out.println(node.getKey() + " -> " + node.getValue());


        }

    }
    }