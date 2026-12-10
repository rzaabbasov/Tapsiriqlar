import java.util.LinkedList;

public class Musderi {
    public static void main(String[] args){
        LinkedList<String> musderi=new LinkedList<>();
        musderi.addLast("Elcin");
        musderi.addLast("Aynur");
        musderi.addFirst("Resad VIP");
        musderi.addLast("Samir");
        System.out.println("Xidmətə çağırılan: "+musderi.removeFirst());
        System.out.println("Qalan növbə:"+musderi);

    }

}
