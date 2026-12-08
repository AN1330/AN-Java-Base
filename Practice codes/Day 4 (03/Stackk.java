class Queue {
    class node{
        int data;
        node next;
        node(int data) {
            this.data = data;
            this.next = null;
        }

    }node front;
    node rear;
    public void enqueue(int data) {
        node newnode = new node(data);
        if(rear == null) {
            front = rear = newnode;
            return;
        }
        rear.next = newnode;
        rear = newnode;
    }
    public void dequeue() {
        if(front == null) {
            System.out.println("Queue is empty");
            rear = null;
            return;
        }
        front = front.next;
    }
    public boolean isEmpty() {
        return front == null;
    }
public void printQ () {
        node temp = front;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}