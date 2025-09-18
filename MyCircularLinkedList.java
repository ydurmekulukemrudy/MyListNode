import java.lang.reflect.Array;
import java.util.ArrayList;

import javax.xml.crypto.Data;

public class MyCircularLinkedList <T>{
    //private listnode variable
    private MyListNode<T> head;
    private int size = 0;

    //constructor
    public MyCircularLinkedList() {
        head = null;
    }

    //adds to front
    public void addToFront(T data) {
        //increase the size
        size++;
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

    //to string; prints head <-> et cetera
    @Override
    public String toString()  throws NullPointerException {
        String output = "";
        MyListNode<T> current = head;

        //edge case - head is null
        if(head == null) {
            throw new NullPointerException("this is null error error");
        }

        output += current.getData();
        current = current.getNext();

        while(current != head) {
            output += " <-> " + current.getData();
            current = current.getNext();
        }

        return output + " <->";
    }

    //adds a link to the end
    public void addToEnd(T data) {
        //add to size
        size++;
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
    
    //removes the head
    public void removeFromFront() {
        if(head==null) {
            return;
        }
        //if the head is the only thing
        else if(head.getNext() == null && head.getPrevious() == null) {
            head = null;
            //decrease size
            size--;
        }

        //creates a new variable for the second object then makes it the head while disconnecting the old head and connecting the new head to the old links
        else {
            MyListNode<T> newFront = head.getNext();
            newFront.setPrevious(head.getPrevious());

            head.setNext(null);
            head.setPrevious(null);

            head = newFront;

            newFront.getPrevious().setNext(newFront);
            //decrease size
            size--;
        }
        
    }

    public void removeFromEnd() {
        if(head==null) {
            return;
        }
        //if the head is the only thing
        else if(head.getNext() == null && head.getPrevious() == null) {
            head = null;
            //decrease size
            size--;
        }
        else {
            MyListNode<T> end = head.getPrevious();
            head.setPrevious(end.getPrevious());
            end.getPrevious().setNext(head);
            end.setPrevious(null);
            end.setNext(null);
            //decrease size
            size--;
        }
    }

    //checks if the linked list has a piece of data
    public boolean contains(T data) {
        T array[] = toArray();

        for(int i = 0; i < array.length; i++ ) {
            if(array[i] == data) {
                return true;
            }
        }
        return false;
    }

    //returns the size of the list
    public int size() {
        return size;
    }

    //turns the linkedlist into a 1d array
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        ArrayList<T> linkedArray = new ArrayList<>();
        
        MyListNode<T> nodeToAdd = head;

        for(int i = 0; i < size; i++) {
            linkedArray.add(nodeToAdd.getData());
            nodeToAdd = nodeToAdd.getNext();
        }

        return (T[]) linkedArray.toArray(new Object[size]);
    }
}
