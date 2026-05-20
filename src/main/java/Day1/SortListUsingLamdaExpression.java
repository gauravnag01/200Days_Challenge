package Day1;

import java.util.ArrayList;
import java.util.List;

public class SortListUsingLamdaExpression {
    void main()
    {
        List<Integer> list=new ArrayList<>();
        list.add(13);
        list.add(24);
        list.add(93);
        list.add(45);
        list.add(65);
        list.add(36);
        list.add(72);
        list.add(18);
        list.add(98);
        list.add(10);
        list.stream().sorted((a,b)->a-b).forEach(System.out::println);
    }
}
