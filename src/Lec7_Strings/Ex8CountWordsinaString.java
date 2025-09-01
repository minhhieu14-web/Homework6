package Lec7_Strings;
import java.util.Scanner;
public class Ex8CountWordsinaString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        input=input.trim();
        int wordCount=0;
        if(!input.isEmpty()){
            String[] words=input.split("\\s+");
            wordCount=words.length;
        }
        System.out.println("The number of words in the string is: "+wordCount);
    }
}
