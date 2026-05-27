import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Person>SchoolList = new ArrayList<>();

        SchoolList.add(new Student(": Ali", 19 , 85));
        SchoolList.add(new Teacher(": Zaur müəllim",45 , "Riyaziyyat" ));
        SchoolList.add(new Person("Həsən" ,19  ));


        System.out.println("---School-Sistemi-Melumatlari---");

        for (Person p : SchoolList){
            System.out.println(p.getDetails());
        }

    }
}