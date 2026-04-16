package org.example;
import java.util.*;
public class palindrome {
    public static void main(String[]args){
        String s= new Scanner(System.in).nextLine();
        String r= new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(r) ? "palindrome" : "Not Palindrome");
    }
}
