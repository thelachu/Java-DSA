
class Main {
    static Node head;

    public static void main(String[] args) {

        // Adding Nodes
        addAtLast("E");
        addAtFirst("D");
        addAtFirst("C");
        addAtFirst("B");
        addAtFirst("A");

        System.out.println("Original List:");
        print();

        // Length
        System.out.println("Length: " + length());

        // Search
        System.out.println("Search C: " + search("C"));

        // Update
        update(2, "Lachu");
        System.out.println("After Updating:");
        print();

        // Insert
        insert(1, "R");
        System.out.println("After Inserting at Index 1:");
        print();

        insert(10, "X");
        print();

        // Delete
        deleteAtFirst();
        System.out.println("After Deleting First:");
        print();

        deleteAtLast();
        System.out.println("After Deleting Last:");
        print();

        deleteAtIndex(2);
        System.out.println("After Deleting at Index 2:");
        print();
    }

    // Print Linked List
    static void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            temp = temp.next;

            if (temp != null)
                System.out.print(" -> ");
        }

        System.out.println();
    }

    // Find Length
    static int length() {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    // Search Element
    static int search(String key) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data.equals(key))
                return index;

            temp = temp.next;
            index++;
        }

        return -1;
    }

    // Update Element
    static void update(int index, String newValue) {
        if (index < 0) {
            System.out.println("NegativeBoundsException");
            return;
        }

        Node temp = head;

        for (int i = 0; i < index; i++) {
            if (temp == null) {
                System.out.println("IndexOutOfBoundsException");
                return;
            }

            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("IndexOutOfBoundsException");
            return;
        }

        temp.data = newValue;
    }

    // Add at First
    static void addAtFirst(String data) {
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }

    // Add at Last
    static void addAtLast(String data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Insert at Index
    static void insert(int index, String data) {
        if (index < 0) {
            System.out.println("NegativeBoundsException");
            return;
        }

        if (index == 0) {
            addAtFirst(data);
            return;
        }

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            if (temp == null) {
                System.out.println("IndexOutOfBoundsException");
                return;
            }

            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("IndexOutOfBoundsException");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete at First
    static void deleteAtFirst() {
        if (head == null)
            return;

        head = head.next;
    }

    // Delete at Last
    static void deleteAtLast() {
        if (head == null)
            return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    // Delete at Index
    static void deleteAtIndex(int index) {
        if (index < 0) {
            System.out.println("NegativeBoundsException");
            return;
        }

        if (index == 0) {
            deleteAtFirst();
            return;
        }

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            if (temp == null || temp.next == null) {
                System.out.println("IndexOutOfBoundsException");
                return;
            }

            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("IndexOutOfBoundsException");
            return;
        }

        temp.next = temp.next.next;
    }
}

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    }
}
