import java.util.*;
public class _04_Queue_JCF {

    public static void main(String args[]){
        Queue <Integer> q = new LinkedList<>(); 
        // Queue <Integer> q = new ArrayDeque<>(); // Arraydeque Class (read on internet)

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q.peek());

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }

        System.out.print(q.isEmpty());

    

    }
    
}
