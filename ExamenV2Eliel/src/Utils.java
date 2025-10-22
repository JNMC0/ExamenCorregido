import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class Utils {
    public List<Ticket> tickets = new ArrayList<>();       // lista original
    public Queue<Ticket> highQ = new ArrayDeque<>();        // cola para HIGH
    public Queue<Ticket> normalQ = new ArrayDeque<>();     // cola para NORMAL
    public Deque<Ticket> served = new ArrayDeque<>();      // historial de tickets atendidos 

    Utils(List<Ticket> list){
        this.tickets = list;
    }

    public void classifyRec(List<Ticket> list, int idx, Queue<Ticket> highQ, Queue<Ticket> normalQ){
        if (idx == list.size()) {
            return;
        }
        Ticket O = list.get(idx);
        if(O.getLevel().equals("HIGH")){
            highQ.offer(O);
        } else {
            normalQ.offer(O);
        }
        classifyRec(list, idx + 1, highQ, normalQ);
    }

    public void attendQueueRec(Queue<Ticket> q, Deque<Ticket> served){
        if(q.isEmpty()){
            return;
        }
        
        Ticket atencion = q.poll();
        System.out.println(" Atendiendo: " + atencion);
        served.push(atencion);  
        
        attendQueueRec(q, served);
    }
}