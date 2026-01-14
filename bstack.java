public class bstack {

    bus top;  

    
    public void push(int p, String l) {
        bus b = new bus(p, l);
        b.next = top;   
        top = b;        
    }

    
    // public bus pop() {
    //     if (top == null) {
    //         System.out.println("Stack is empty");
    //         return null;
    //     }
    //     bus temp = top;
    //     top = top.next;   
    //     return temp;      
    // }

    
    public void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        bus temp = top;
        while (temp != null) {
            System.out.print("Plate: " + temp.platenumber + " | Location: " + temp.location+"  "+"==>>");
            temp = temp.next;
        }
    }
}
