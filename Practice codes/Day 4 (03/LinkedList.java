class Linked {
    class node{
        int data;
        node next;
        node(int data) {
            this.data = data;
            this.next = null;
        }
    }node top;
    public void push (int data) {
        node newnode = new node(data);
        newnode.next = top;
        top = newnode; 
    }
    public void pop() {
        if(top == null) {
            return;
        }
        top = top.next;
    }
    public void printStack() {
        node temp = top;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
