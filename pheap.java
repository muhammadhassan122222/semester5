import java.util.*;
public class pheap {

    passenger[] heap = new passenger[10];
    int size = 0;

    public int parent(int i) {
        return (i - 1) / 2;
    }

    public int left(int i) {
        return 2 * i + 1;
    }

    public int right(int i) {
        return 2 * i + 2;
    }

    public void insert(passenger newnode) {

        if (size == heap.length) {
            System.out.println("Heap Full!");
            return;
        }

        // Insert at end
        heap[size] = newnode;
        int i = size;
        size++;

        // Heapify UP
        // shorter no means higher priority so it should b up
        while (i > 0 && heap[i].priority <heap[parent(i)].priority) {

            passenger temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;

            i = parent(i);
        }

        // DISPLAY
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1 if you want to display heap max tree");

        int c = sc.nextInt();
        if (c == 1) {

            for (int a = 0; a < size; a++) {
                System.out.print(
                        heap[a].cnic + "||" +
                        heap[a].location + "||" +
                        heap[a].priority + "==>> ");
            }

            System.out.println();
        }
    }
    // ===================================deletion==================
    public void delete(){
        heap[0]=heap[size-1];
        size--;
        heapifydown(0);
    }
    public void heapifydown(int index){
        int shortest=index;

        if(index<size&&heap[index].priority>heap[left(index)].priority){
            shortest=left(index);

        }
        if(index>0&&heap[index].priority>heap[right(index)].priority){
            shortest=right(index);
        }
        if(shortest!=index){
            swap(shortest,index);
            heapifydown(shortest);
        }
    }
    public void swap(int shortest,int index){
        passenger p=heap[index];
        heap[index]=heap[shortest];
        heap[shortest]=p;
    }
}
