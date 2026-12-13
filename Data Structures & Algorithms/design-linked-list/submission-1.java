class Node{
    int val;
    Node next;
    // Node tail;
    public Node(int val){
        this.val = val;
    }
}

class MyLinkedList {
    Node head;
    int size;
    public MyLinkedList() {
        this.head = null;
        this.size=0;
    }
    
    public int get(int index) { 
        Node current = this.head;
        if(index >= this.size) return -1;
        else{
            for(int i = 0; i < index; i++){
                current=current.next;

            }
        }
        return current.val;
    }
    
    public void addAtHead(int val) {
        Node newHead = new Node(val);
        newHead.next = this.head;
        this.head = newHead;
        this.size++;
    }
    
    public void addAtTail(int val) {
        Node newTail= new Node(val);
        Node current = this.head;
        if(this.head == null){
            this.head = newTail;
        }else{
            while(current.next!=null){
                current=current.next;
            }
            current.next = newTail;
        }
        this.size++;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > this.size) return;
        
        if(index == 0) {
            Node newHead = new Node(val);
            newHead.next = this.head;
            this.head = newHead;
        } else {
            Node current = this.head;
            for(int i = 0; i < index - 1; i++) {  // Stop BEFORE target
                current = current.next;
            }
            Node newNode = new Node(val);
            newNode.next = current.next;
            current.next = newNode;
        }
        this.size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= this.size) return;
        
        if(index == 0) {
            this.head = this.head.next;
        } else {
            Node current = this.head;
            for(int i = 0; i < index - 1; i++) {  // Stop BEFORE target
                current = current.next;
            }
            current.next = current.next.next;
        }
        this.size--;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */