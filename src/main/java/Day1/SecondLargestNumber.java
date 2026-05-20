package Day1;

import java.util.Arrays;
import java.util.Scanner;

class GivenNumber{
    private int[] value;
    public int[] getValue() {
        return value;
    }

    public void setValue(int[] value) {
        this.value = value;
    }
    GivenNumber(int[] value) {
        this.value = value;
    }

}
public class SecondLargestNumber{
    void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter the size of the array : ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            IO.println("Enter the element of the array at "+(i+1)+" : ");
            arr[i] = sc.nextInt();
        }
        GivenNumber gn = new GivenNumber(arr);
        int[] num=gn.getValue();
        if(num.length<2){
            IO.println("Minimum 2 numbers are need to compare");
        }
        Arrays.sort(num);
        int secondLargest = num[num.length-2];
        IO.println("The largest number is "+secondLargest);
    }
}