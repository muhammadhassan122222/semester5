import java.util.Scanner;

public class demo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        bll b = new bll();
        ell e = new ell();
        pq q = new pq(); // FIXED
        
        while(true){

        System.out.println("enter choice 0 for exit");
        System.out.println("enter choice 1 for bus information");
        System.out.println("enter choice 2 for emp");
        System.out.println("enter choice 3 for passenger");
        System.out.print("enter ur choice: ");
        int choice = sc.nextInt();
        if(choice==0 ){
            break;
        }

        switch (choice) {

            case 1: // BUS MENU
            // =======================veriable for undo==========
                   int a=-1;

                while (true) {
                    System.out.println("------------------------");
                    System.out.println("0 EXIT");
                    System.out.println("1 INSERT BUS");
                    System.out.println("2 DISPLAY");
                    System.out.println("3 DELETE");
                    System.out.println("4 undo");



                    int c = sc.nextInt();
                    if (c == 0) break;

                    

                    switch (c) {
                        case 1:
                            System.out.println("Enter bus plate no:");
                            int plateno = sc.nextInt();
                            System.out.println("Enter bus location:");
                            String loc = sc.next();
                            b.insert(plateno, loc);
                            a=1;
                            break;

                        case 2:
                            b.display();
                            System.out.println();
                            break;

                        case 3:
                            System.out.println("Enter plate no to delete:");
                            int p = sc.nextInt();
                            System.out.println("Enter location to delete:");
                            String l = sc.next();
                            if( b.delete(p, l)){
                                System.out.println("======================bus data deleted=================");
                            }else{
                                System.out.println("==========data is not found so not deleted================");
                            }
                            a=3;
                            break;

                        case 4:
                            // ============for undo========
                            if(a==1){
                            System.out.println("Enter plate no to delete:");
                            int pn = sc.nextInt();
                            System.out.println("Enter location to delete:");
                            String lo = sc.next();
                            b.delete(pn, lo);
                            a=-1;

                            }
                            
                            if(a==3){
                            System.out.println("Enter bus plate no:");
                            int pn = sc.nextInt();
                            System.out.println("Enter bus location:");
                            String lo= sc.next();
                            b.insert(pn, lo);
                            a=-1;
                            
                            break;


                            }


                    }
                }
                break;

            case 2: // EMP 
            // ============variable for undo of emp=======
                 int d=-1;
                while (true) {
                    System.out.println("------------------------");
                    System.out.println("0 EXIT");
                    System.out.println("1 INSERT EMP");
                    System.out.println("2 DISPLAY");
                    System.out.println("3 DELETE");
                    System.out.println("3 undo");

                    int c = sc.nextInt();
                    if (c == 0) break;

                    switch (c) {
                        case 1:
                            System.out.println("Enter CNIC:");
                            int cnic = sc.nextInt();
                            System.out.println("Enter salary:");
                            int salary = sc.nextInt();
                            e.insert(cnic, salary);
                            d=1;
                            break;

                        case 2:
                            e.display();
                            System.out.println();
                            break;

                        case 3:
                            System.out.println("Enter CNIC:");
                            int dc = sc.nextInt();
                            System.out.println("Enter salary:");
                            int ds = sc.nextInt();
                            if(e.delete(dc, ds)){
                                System.out.println("============================emp info deleeted=========");

                            }else{
                                System.out.println("==============emp data not found or empty so not deleted");
                            }
                            
                            d=3;
                            break;
                        case 4:
                            // ========undo for emp===========
                            if(d==1){
                                 System.out.println("Enter CNIC:");
                                int cnicc = sc.nextInt();
                                System.out.println("Enter salary:");
                                int dss = sc.nextInt();
                                e.delete(cnicc, dss);
                                d=-1;

                            }if(d==3){
                                System.out.println("Enter CNIC:");
                            int cnicc = sc.nextInt();
                            System.out.println("Enter salary:");
                            int salaryy= sc.nextInt();
                            e.insert(cnicc, salaryy);
                            d=-1;


                            }
                            break;
                        }
                }
                break;

            case 3: // PASSENGER PRIORITY QUEUE
            // ===================variable for undo===========
            int aa=-1;
                while (true) {
                    System.out.println("---------------------------");
                    System.out.println("0 EXIT");
                    System.out.println("1 INSERT PASSENGER");
                    System.out.println("2 DELETE HIGHEST PRIORITY");
                    System.out.println("3 DISPLAY QUEUE");

                    int ch = sc.nextInt();
                    if (ch == 0) break;

                    switch (ch) {
                        case 1:
                            System.out.print("Enter cnic: ");
                            int cnic = sc.nextInt();

                            System.out.print("Enter location: ");
                            String location = sc.next();

                            System.out.print("Enter priority (lower number = higher): ");
                            int pr = sc.nextInt();
                            if (b.get(location)) {   
                             q.insert(cnic, location, pr);
                            } else {
                            System.out.println(" No bus found with this location! Passenger not added.");
                            }

                            aa=1;

                           
                            break;

                        case 2:
                            q.delete();
                            aa=2;
                            break;

                        case 3:
                            q.display();
                            System.out.println();
                            break;
                        case 4:
                            if(aa==1){
                                 q.delete();a=-1;}
                            if(aa==2){
                                    System.out.print("Enter cnic: ");
                            int cnicc = sc.nextInt();

                            System.out.print("Enter location: ");
                            String locationn = sc.next();

                            System.out.print("Enter priority (lower number = higher): ");
                            int prr = sc.nextInt();
                            if (b.get(locationn)) {   
                             q.insert(cnicc, locationn, prr);
                            } else {
                            System.out.println(" No bus found with this location! Passenger not added.");
                            }
                            a=-1;}break;

                    }
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }}
    }}


