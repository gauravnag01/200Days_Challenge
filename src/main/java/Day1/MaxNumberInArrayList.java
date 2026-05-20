package Day1;

import java.util.ArrayList;
import java.util.List;

public class MaxNumberInArrayList {
    void main(){
        List<Integer> list=new ArrayList<Integer>();
        int maxVal=0;
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        maxVal=list.stream().max(Integer::compare).get();
        System.out.println(maxVal);
    }
}
