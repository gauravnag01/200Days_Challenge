package Day1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemovingDuplicatesUsingSet {
    void main(){
        List<Integer> list= Arrays.asList(10,12,12,16,23,45,34,34);
        Set<Integer> set= new HashSet<>(list);
        System.out.println(set);
    }
}
