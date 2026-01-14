import java.util.*;
public class ell {
    emp head;
    estack ee=new estack();

    // ======================= INSERT ===========================
    public void insert(int cnic, int salary) {
        emp e = new emp(cnic, salary);

        if (head == null) {
            head = e;
            return;
        }

        emp temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = e;
    }

    // ======================= DISPLAY ==========================
    public void display() {
        emp temp = head;
        while (temp != null) {
            System.out.print("CNIC: " + temp.cnic + " Salary: " + temp.salary +"  "+ " ==>> "+" ");
            temp = temp.next;
        }
    }

    // ======================= DELETE ===========================
    public boolean delete(int c, int s) {
        if (head == null) {
            return false;
        }

        // delete head
        if (head.cnic == c && head.salary == s) {
            head = head.next;
            eestack(c,s);
            return true;
        }

        emp pre = null;
        emp temp = head;

        // search
        while (temp != null && (temp.cnic != c || temp.salary != s)) {
            pre = temp;
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Employee not found");
            return false;
        }

        pre.next = temp.next;
        eestack(c,s);
        return true;
    }
    
    public void eestack(int c, int s){
        
        ee.push(c,s);
        // =====================no delete function==========================
        System.out.println("1 display::");
        Scanner sc=new Scanner(System.in);
        int cc=sc.nextInt();
        if(cc==1){
              ee.display();
        }
      
    }
}
