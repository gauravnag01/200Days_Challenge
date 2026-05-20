package Day2;

import java.util.Arrays;

public class ArrayToStrings {
    void main(){
        String[] arr={"My","name","is","Gaurav Nag"};
        String str=Arrays.toString(arr);
        IO.println(str.replaceAll(",",""));
    }
}
