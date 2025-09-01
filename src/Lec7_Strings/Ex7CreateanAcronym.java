package Lec7_Strings;
import java.util.Scanner;
public class Ex7CreateanAcronym {
    public static String createAcronym(String phrase) {
        String[] words= phrase.split("\\s+");
        
        StringBuilder acronym= new StringBuilder();
        
        for(String word : words){
            if(!word.isEmpty()){
                acronym.append(Character.toUpperCase(word.charAt(0)));
            }            
        }
        return acronym.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a phrase: ");
        String phrase = sc.nextLine();
        String result = createAcronym(phrase);
        System.out.println("Acronym: "+result);
    }
}
