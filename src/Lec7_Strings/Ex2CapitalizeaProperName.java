package Lec7_Strings;
import java.util.Scanner;
public class Ex2CapitalizeaProperName {
    public static void main(String[] args) {
        String s ="ngUYen vAn a";
        String n =s.trim();
        String[] words=n.split("\\s+");
        StringBuilder result=new StringBuilder();
        for(String word:words){
            String normalized=word.substring(0, 1).toUpperCase()+word.substring(1).toLowerCase();
            result.append(normalized).append(" ");            
        }    
        System.out.println(result.toString().trim());
    }
}
