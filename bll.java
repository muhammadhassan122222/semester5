import java.util.Scanner;

public class bll {
    bus head;
    int size;
    bstack bb=new bstack();
    // ------------------------------------------insert function---------------------------------
    public void insert(int plateno,String location){
        bus b=new bus(plateno,location);
        size++;
        System.out.println(size);
        if(head==null){
            head=b;
            return;
        }
        bus temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=b;}
    // =========================================display function==================================
        public void display(){
            bus temp=head;
            while(temp!=null){
                System.out.print( "No: " + temp.platenumber + " " +"Location: " + temp.location+"  "+" ==>> ");
                temp=temp.next;
            } }
    // ===========================================delete function================================
    public boolean delete(int p, String l) {
    if (head == null) {
        return false;
    }

    // Case 1: Delete head
    if (head.platenumber == p && head.location.equals(l)) {
        head = head.next;
        bbstack(p,l);
        return true;
    }

    bus pre = null;
    bus temp = head;

    // Search for the node
    while (temp != null && (temp.platenumber != p || !temp.location.equals(l))) {
        pre = temp;
        temp = temp.next;
    }

    // Not found
    if (temp == null) {
        System.out.println("Bus not found");
        return false;
    }

    // Delete node
    pre.next = temp.next;
    bbstack(p,l);
    return true;
}
public boolean get(String location) {
    bus temp = head;

    while (temp != null) {        //  checks EVERY node
        if (temp.location.equals(location)) {
            return true;
        }
        temp = temp.next;
    }
    return false;
}
// ==========================function for stack==============
public void bbstack(int p, String l){
  
    bb.push(p,l);
    // =====================no pop function call============
      System.out.println("1 display::");
        Scanner sc=new Scanner(System.in);
        int cc=sc.nextInt();
        if(cc==1){
              bb.display();
        }

}
    
}
