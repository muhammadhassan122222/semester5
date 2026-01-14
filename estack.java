public class estack {

    emp top;   // top of stack

    // PUSH (Insert at top)
    public void push(int cnic, int salary) {
        emp e = new emp(cnic, salary);
        e.next = top;   // new node points to old top
        top = e;        // update top
    }

    // POP (Remove from top)
    public emp pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return null;
        }
        emp temp = top;
        top = top.next;   // move top down
        return temp;      // return removed employee
    }

    // DISPLAY (Top to bottom)
    public void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        emp temp = top;
        while (temp != null) {
            System.out.print("CNIC: " + temp.cnic + " | Salary: " + temp.salary+" "+"==>>"+" ");
            temp = temp.next;
        }
    }
}
