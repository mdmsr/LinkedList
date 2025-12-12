public class LinkedList<T> {
    private static class Node<T> {
        public T data;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;

    public LinkedList() {
        this.head = null;
    }

    public void insert(T value) {
        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void insertAt(T value, int index) {
        if (index < 0) {
            System.out.println("اندیس نامعتبر: اندیس نمی تواند منفی باشد.");
            return;
        }

        Node<T> newNode = new Node<>(value);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node<T> current = head;
        Node<T> previous = null;
        int count = 0;

        while (current != null && count < index) {
            previous = current;
            current = current.next;
            count++;
        }

        if (count == index) {
            if (previous != null) {
                previous.next = newNode;
                newNode.next = current;
            }
        } else if (count < index) {
            System.out.println("اندیس نامعتبر: اندیس خارج از محدوده است.");
        }
    }

    public void printList() {
        if (head == null) {
            System.out.println("لیست خالی است.");
            return;
        }

        Node<T> current = head;
        StringBuilder sb = new StringBuilder();
        sb.append("[HEAD] -> ");
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        sb.append(" -> [NULL]");
        System.out.println(sb.toString());
    }

    public int sizeOfList() {
        int count = 0;
        Node<T> current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public boolean deleteByKey(T val) {
        if (head == null) {
            return false;
        }

        if (head.data != null && head.data.equals(val)) {
            head = head.next;
            return true;
        }

        Node<T> current = head;
        Node<T> previous = null;

        while (current != null && (current.data == null || !current.data.equals(val))) {
            previous = current;
            current = current.next;
        }

        if (current != null) {
            previous.next = current.next;
            return true;
        }

        return false;
    }

    public boolean deleteByIndex(int index) {
        if (head == null || index < 0) {
            return false;
        }

        if (index == 0) {
            head = head.next;
            return true;
        }

        Node<T> current = head;
        Node<T> previous = null;
        int count = 0;

        while (current != null && count < index) {
            previous = current;
            current = current.next;
            count++;
        }

        if (current != null) {
            previous.next = current.next;
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.insert("A");
        list.insert("B");
        list.insert("C");
        list.insert("D");
        System.out.print("1. لیست اولیه: ");
        list.printList();
        System.out.println("2. اندازه لیست: " + list.sizeOfList());
        list.insertAt("X", 2);
        System.out.print("3. پس از insertAt('X', 2): ");
        list.printList();
        list.insertAt("Start", 0);
        System.out.print("   پس از insertAt('Start', 0): ");
        list.printList();
        boolean deletedKey = list.deleteByKey("B");
        System.out.print("4. پس از deleteByKey('B') (" + deletedKey + "): ");
        list.printList();
        deletedKey = list.deleteByKey("Not Found");
        System.out.println("   تلاش برای حذف 'Not Found': " + deletedKey);
        boolean deletedIndex = list.deleteByIndex(3);
        System.out.print("5. پس از deleteByIndex(3) (" + deletedIndex + "): ");
        list.printList();
        deletedIndex = list.deleteByIndex(0);
        System.out.print("   پس از deleteByIndex(0): ");
        list.printList();
        deletedIndex = list.deleteByIndex(10);
        System.out.println("   تلاش برای حذف با اندیس نامعتبر: " + deletedIndex);
        System.out.println("   اندازه نهایی لیست: " + list.sizeOfList());
    }
}