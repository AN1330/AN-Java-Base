class DoublyLinkedList {
    class node{
        int data;
        node next;
        node prey;
        node(int data) {
            this.data = data;
            this.next = null;
            this.prey = null;
        }
    } node head; node tail;
    public void insertAtBeginning(int data) {
        node newnode = new node(data);
        if(head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head.prey = newnode;
        head = newnode;
    }
    public void insertAtEnd(int data) {
        node newnode = new node(data);
        if(tail == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        newnode.prey = tail;
        tail = newnode;
    }
    public void printH2T() {
        node temphead = head;
        while(temphead != null) {
            System.out.print(temphead.data + " ");
            temphead = temphead.next;
        }
    }
    public void printT2H () {
        node temptail = tail;
        while (temptail != null) {
            System.out.print(temptail.data + " ");
            temptail = temptail.prey;
        }   
    }
    public void deleteFromBeginning() {
        if(head == null) {
            return;
        }
        head = head.next;
        if(head != null) {
            head.prey = null;
        } else {
            tail = null; 
        }
    }
    public void deleteFromEnd() {
        if(tail == null) {
            return;
        }
        tail = tail.prey;
        if(tail != null) {
            tail.next = null;
        } else {
            head = null; 
        }
    }

}