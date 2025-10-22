import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
       
       Ticket O1 = new Ticket(1, "HIGH", "Falla critica");
       Ticket O2 = new Ticket(2, "NORMAL", "Consulta general");
       Ticket O3 = new Ticket(3, "HIGH", "Corte del servicio");
       Ticket O4 = new Ticket(4, "NORMAL", "Solicitud de info");
       Ticket O5 = new Ticket(5, "NORMAL", "Duda de facturacion");
       Ticket O6 = new Ticket(6, "HIGH", "Urgente de cliente VIP");
       
       List<Ticket> ListaOriginal = new ArrayList<>();
       ListaOriginal.add(O1);
       ListaOriginal.add(O2);
       ListaOriginal.add(O3);
       ListaOriginal.add(O4);
       ListaOriginal.add(O5);
       ListaOriginal.add(O6);
       
       Utils u = new Utils(ListaOriginal);
       
       System.out.println("--------Lista Original--------");
       for(Ticket O: u.tickets){
          System.out.println(O);
       }
       
       
       u.classifyRec(u.tickets, 0, u.highQ, u.normalQ);
       
       System.out.println("\nAtendiendo HIGH");
       u.attendQueueRec(u.highQ, u.served);
       
       System.out.println("\nAtendiendo NORMAL");
       u.attendQueueRec(u.normalQ, u.served);
       
       System.out.println("\n--------Historial ------------");
       while(!u.served.isEmpty()){
           System.out.println(u.served.pop());  
       }
    }
}