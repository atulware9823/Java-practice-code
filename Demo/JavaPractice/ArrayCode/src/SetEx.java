import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetEx {
    public static void main(String[] args) {
        Set<Integer> mySet = new TreeSet<>();
        mySet.add(12);
        mySet.add(39);
        mySet.add(56);
        mySet.add(24);
        mySet.add(25);
        mySet.add(15);
        mySet.add(12);

        for(int i: mySet){
            System.out.println(i);
        }
    }
}
