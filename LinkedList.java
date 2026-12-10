
class LinkedList {
    public static void main(String[] args) {

        Node node1 = new Node("A");
        Node node2 = new Node("B");
        Node node3 = new Node("C");

        node1.next = node2;
        node2.next = node3;

        Node head = node1;

        System.out.println("Original List:");
        print(head);

        System.out.println("\nLength: " + length(head));

        System.out.println("Search C: " + search(head, "C"));

        update(head, 1, "Lachu");
        System.out.println("\nAfter Updating:");
        print(head);

        addAtEnd(head, "Reddy");
        System.out.println("\nAfter Adding at End:");
        print(head);

        head = addAtFirst(head, "Kummetha");
        System.out.println("\nAfter Adding at First:");
        print(head);
    }

    static void print(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.value);

            temp = temp.next;

            if (temp != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    static int length(Node head) {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    static int search(Node head, String key) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.value.equals(key)) {
                return index;
            }

            temp = temp.next;
            index++;
        }

        return -1;
    }

    static void update(Node head, int index, String newValue) {
        int count = 0;

        while (head != null) {
            if (count == index) {
                head.value = newValue;
                return;
            }

            head = head.next;
            count++;
        }
    }

    static void addAtEnd(Node head, String value) {
        if (head == null) {
            return;
        }

        while (head.next != null) {
            head = head.next;
        }

        head.next = new Node(value);
    }

    static Node addAtFirst(Node head, String value) {
        Node first = new Node(value);

        first.next = head;

        return first;
    }
}

class Node {
    String value;
    Node next;

    Node(String value) {
        this.value = value;
    }
}
