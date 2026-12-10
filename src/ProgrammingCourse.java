import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProgrammingCourse {
    public static void main(String[] args) {
        Set<String> java=new HashSet<>(List.of("Nigar", "Tural", "Orxan", "Səbinə"));
        Set<String> python=new HashSet<String>(List.of("Orxan", "Rəşad", "Səbinə", "Elvin"));
        List<String> ortaq=new ArrayList<>();
        List<String> ferqli=new ArrayList<>();
        for (String r:java ){
            if (python.contains(r)){
                ortaq.add(r);
            }else {
                ferqli.add(r);
            }

        }
        System.out.println("Ortaq tələbələr: "+ortaq);
        System.out.println("Yalnız Java tələbələri: "+ferqli);
    }
}
