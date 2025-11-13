public class Main {
    public static void main(String[] args) {
        SortedLinkedList list = new SortedLinkedList();

        list.insert(5);
        list.insert(1);
        list.insert(3);
        list.insert(2);
        list.insert(10);
        list.insert(7);

        System.out.println("Lista simplemente ordenada:");
        list.printList();
    }
}
