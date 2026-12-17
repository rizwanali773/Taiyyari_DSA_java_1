package Strings;

import java.util.Scanner;

public class StringsBasic {
    public static void main(String[] args) {

        //String as an array of characters
        char[] arr = {'p', 'r', 'i', 'y', 'a'};
        for (int el: arr){
            System.out.print(el+" ");
        }
        System.out.println();
        for (char el: arr){
            System.out.print(el+" ");
        }
        System.out.println();
        for (int el: arr){
            System.out.print((char) el+" ");
        }

        // String declaration
        System.out.println();
        String s = "shruti is a good girl";
        System.out.println(s);

        // Taking string as input
        Scanner sc = new Scanner(System.in);
        String t = sc.nextLine();
        System.out.println(t);
        String u = sc.next();
        System.out.println(u);

    }
}
