package Day1;

import java.util.Scanner;

class InsertStringArray {
    public String[] getArr() {
        return arr;
    }

    public void setArr(String[] arr) {
        this.arr = arr;
    }

    public InsertStringArray(String[] arr) {
        this.arr = arr;
    }

    private String[] arr;
}
public class CountVowels{
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Enter the size of the array : ");
        int size = sc.nextInt();
        sc.nextLine();
        String[] str = new String[size];
        for (int i = 0; i < size; i++) {
            IO.println("Enter the String at " + (i + 1) + " : ");
            str[i] = sc.nextLine();
        }
        long count = 0;
        InsertStringArray isa = new InsertStringArray(str);
        String[] str1 = isa.getArr();
        for (String unit : str1) {
            count += unit.toLowerCase().chars()
                    .filter(c -> {
                        char ch = (char) c;
                        return "aeiou".indexOf(ch) != -1;
                    })
                    .count();
        }
        IO.println(count);
    }
}