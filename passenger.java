public  class passenger {
    int cnic;
    String location;
    int priority;
    passenger next;
    public passenger(int cnic,String location,int priority){
        this.cnic=cnic;
        this.location=location;
        this.priority=priority;
        this.next=null;

    }
    
}
