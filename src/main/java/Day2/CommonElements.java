package Day2;

import java.util.Arrays;
import java.util.Scanner;

public class CommonElements {
    public static Object[] createArray(int size, Scanner sc) {
        Object[] arr = new Object[size];
        for(int i=0;i<size;i++){
            IO.println("Enter Element at Index "+(i+1)+": ");
            arr[i] = sc.next();
        }
        return arr;
    }
    public static void findCommonElements(Object[] arr, Object[] arr1, Object[] arr2){
        Object[] commonElements=Arrays.stream(arr1)
                .filter(element -> Arrays.asList(arr2).contains(element))
                .distinct()
                .toArray(Object[]::new);
        System.out.println("Common elements are:");
        Arrays.stream(commonElements)
                .forEach(System.out::println);
    }
    static void main(){
        Scanner sc = new Scanner(System.in);
        IO.println("Enter first Array Size");
        int size1 = sc.nextInt();
        Object[] arr1 = createArray(size1, sc);
        IO.println("Enter second Array Size");
        int size2 = sc.nextInt();
        Object[] arr2 = createArray(size2, sc);
        findCommonElements(arr1, arr2, arr1);
        sc.close();

    }
}
