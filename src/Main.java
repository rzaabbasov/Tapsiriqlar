import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> login=new LinkedList<>(List.of( "google.com","github.com","oracle.com","baeldung.com","stackoverflow.com"));
        List<String>  history=new ArrayList<>();
        for (String dovr:login){
            history.add(dovr);
            if (history.size()>4){
                history.remove(0);
            }
        }
        System.out.println(" 5-ci sayt əlavə olunanda  ["+login.get(0)+"] silinir!");
        history.remove(history.size()-1);
        System.out.println("Geri getdikdən sonra siyahı: "+history);
        System.out.println("aktiv sayıt ["+history.get(history.size()-1)+"]");
    }
}