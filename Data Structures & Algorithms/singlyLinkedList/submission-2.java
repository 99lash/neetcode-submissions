class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.length = 0;
    }

    public int get(int index) {
        if (index > this.length - 1)
            return -1;
        
        Node curr = this.head;

        while (curr != null) {
            
            System.out.println(this.getValues());
            if (index-- == 0) {
                return curr.data;
            }
            curr = curr.next;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newHead = new Node(val);

        if (this.head == null) {
            this.head = newHead;
            this.tail = newHead;
        } else {
            newHead.next = this.head;
            this.head = newHead;
        }
        this.length++;
    }

    public void insertTail(int val) {
        Node newTail = new Node(val);

        if (this.tail == null) {
            this.head = newTail;
            this.tail = newTail;
        } else {
            this.tail.next = newTail;
            this.tail = this.tail.next;
        }
        this.length++;
    }

    public boolean remove(int index) {
        if (index > this.length - 1)
            return false;
        
        Node curr = this.head;
        Node prev = curr;
        while (curr != null) {
            // System.out.print(curr.data);
            if (index-- == 0) {
                System.out.println();
                System.out.println(this.getValues());
                // System.out.println("P: " + prev.data);    
                // System.out.println("C: " + curr.data);    
                // System.out.println("CN: " + curr.next.data);
                prev.next = curr.next;
                
                if (this.head == curr) {
                    this.head = prev.next;
                } else if (curr == this.tail) {
                    this.tail = prev;
                }
                this.length--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }

        return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<>();
        Node curr = head;

        while (curr != null) {
            values.add(curr.data);            
            curr = curr.next;
        }
        return values;
    }
}
