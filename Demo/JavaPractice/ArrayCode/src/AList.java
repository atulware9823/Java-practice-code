import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class AList {
    public static void main(String[] args) {

        List<Integer> lList = new LinkedList<>();
        lList.add(1);

        List<Integer> myList = new ArrayList<Integer>();
        myList.add(23);
        myList.add(16);
        myList.add(15);
        myList.add(13);
        myList.add(2);

        myList.contains(15);

        for(int num: myList){
            System.out.println(num);
        }
    }
}
