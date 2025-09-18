public class Test {
    public static void main(String[] args) {
        MyCircularLinkedList<Integer> myList = new MyCircularLinkedList<>();

        myList.addToFront(33);
        myList.addToFront(67);
        myList.addToFront(41);
        myList.addToFront(16);
        myList.addToEnd(768908765);
        myList.addToEnd(8008135);
        myList.removeFromEnd();
        System.out.println(myList);
        System.out.println(myList.contains(67));
    }
}
