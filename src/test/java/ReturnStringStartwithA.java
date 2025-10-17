import java.util.ArrayList;
import java.util.List;

public class ReturnStringStartwithA {
    public static void main(String[] args) {
        List<String> list= new ArrayList<>();
        list.add("Apple");
        list.add("Pear");
        list.add("Car");
        list.add("Alarm");
        list.add("Angle");
        for (String i:list){
            if(i.startsWith("A")){
                System.out.println(i.toLowerCase());

            }


        }
    }
}
