public class pq {

    passenger front;   
    passenger rear;  
    int size;
    pheap p=new pheap();

    
    public void insert(int cnic, String location, int priority) {

        passenger newNode = new passenger(cnic, location, priority);
        size++;
        

        // Case 1 → Queue empty
        if (front == null) {
            front = rear = newNode;
            p.insert(newNode);
            return;
        }

        // Case 2 → Insert at FRONT (highest priority)
        if (priority < front.priority) {
            newNode.next = front;
            front = newNode;
            p.insert(newNode);
            return;
        }

        // Case 3 → Insert at REAR (lowest priority)
        if (priority >= rear.priority) {
            rear.next = newNode;
            rear = newNode;
            p.insert(newNode);
            return;
        }

        // Case 4 → Insert in middle
        passenger temp = front;
        while (temp.next != null && temp.next.priority <= priority) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        p.insert(newNode);
    }

    // DELETE highest priority element (front)
    public void delete() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        front = front.next;

        // If queue becomes empty
        if (front == null) {
            rear = null;
        }
    }

    // DISPLAY queue
    public void display() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        passenger temp = front;

        while (temp != null) {
            System.out.println("CNIC: " + temp.cnic +
                    " Location: " + temp.location +
                    " Priority: " + temp.priority);
            temp = temp.next;
        }
    }
}
