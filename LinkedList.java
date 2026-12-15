
class Main {
    static Node head;

    public static void main(String[] args) {

        // Creating Linked List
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
        System.out.println("After Inserting:");
        print();

        // Add at End
        addAtLast("Reddy");
        System.out.println("After Adding at Last:");
        print();

        // Delete at First
        deleteAtFirst();
        System.out.println("After Deleting First:");
        print();

        // Delete at Last
        deleteAtLast();
        System.out.println("After Deleting Last:");
        print();

        // Delete at Index
        deleteAtIndex(2);
        System.out.println("After Deleting at Index 2:");
        print();

        // Reverse Linked List
        reverse();
        System.out.println("After Reversing:");
        print();

        // Cycle Creation
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = head;

        // Cycle Detection
        System.out.println("Is Cycle: " + isCycle());

        // Cycle Length
        System.out.println("Cycle Length: " + cycleLength());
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

    // Reverse Linked List
    static void reverse() {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextNode = curr.next;

            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        head = prev;
    }

    // Detect Cycle
    static boolean isCycle() {
        Node slow = head;
        Node fast = head;

        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast)
                return true;
        }

        return false;
    }

    // Find Cycle Length
    static int cycleLength() {
        Node slow = head;
        Node fast = head;

        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                int count = 1;
                slow = slow.next;

                while (slow != fast) {
                    count++;
                    slow = slow.next;
                }

                return count;
            }
        }

        return 0;
    }
}

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    }
}
