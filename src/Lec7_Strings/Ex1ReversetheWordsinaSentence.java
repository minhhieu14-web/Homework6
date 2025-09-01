package Lec7_Strings;
import java.util.Scanner;
public class Ex1ReversetheWordsinaSentence {
    public static void main(String[] args) {
        String text = "Java is fun";
        String[] past = text.split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i=past.length-1; i>=0; i--){
            sb.append(past[i]);
            if(i>0){
                sb.append(" ");
            }
        }
        System.out.println(sb.toString());
    }
}
