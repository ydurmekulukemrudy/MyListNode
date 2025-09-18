public class MyCircularLinkedList <T>{
    private MyListNode<T> head;

    public MyCircularLinkedList() {
        head = null;
    }

    public void addToFront(T data) {
        //if the list is null (edge case)
        if(head == null) {
            head = new MyListNode<>(data);
            head.setPrevious(head);
            head.setNext(head);
            return;
        }

        //if the list is not null
        //1 create nodeToAdd
        MyListNode<T> nodeToAdd = new MyListNode<>(data);
        //2 nodeToAdd has a previous of the end and a next of the head
        nodeToAdd.setNext(head);
        nodeToAdd.setPrevious(head.getPrevious());
        //3 the end has a next of the nodetoadd
        head.getPrevious().setNext(nodeToAdd);
        //4 the head has a previous of the nodeToAdd
        head.setPrevious(nodeToAdd);
        //5 the nodeToAdd is now the head
        head = nodeToAdd;
    }

    @Override
    public String toString() {
        String output = "";
        MyListNode<T> current = head;

        //edge case - head is null
        if(head == null) {
            return "null";
        }

        output += current.getData();
        current = current.getNext();

        while(current != head) {
            output += " <-> " + current.getData();
            current = current.getNext();
        }

        return output + " <->";
    }

    public void addToEnd(T data) {
        //if the list is null (edge case)
        if(head == null) {
            head = new MyListNode<>(data);
            head.setPrevious(head);
            head.setNext(head);
            return;
        }

        //1 create nodeToAdd
        MyListNode<T> nodeToAdd = new MyListNode<>(data);
        //2 nodeToAdd has a previous of the end and a next of the head
        nodeToAdd.setNext(head);
        nodeToAdd.setPrevious(head.getPrevious());
        //3 the end has a next of the nodetoadd
        head.getPrevious().setNext(nodeToAdd);
        //4 the head has a previous of the nodeToAdd
        head.setPrevious(nodeToAdd);
    }
    
    public void removeFromFront() {
        if(head==null) {
            return;
        }
        else if(head.getNext() == null && head.getPrevious() == null) {
            head = null;
        }

        else {
            MyListNode<T> newFront = head.getNext();
            newFront.setPrevious(head.getPrevious());

            head.setNext(null);
            head.setPrevious(null);

            head = newFront;

            newFront.getPrevious().setNext(newFront);
        }
    }

}
