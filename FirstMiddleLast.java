
/**
 * Write a description of class FirstMiddleLast here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FirstMiddleLast
{
  public static void main(String[] args){
      Scanner in = new Scanner(System.in);
      System.out.println("I'll print out the first, middle, and last characters!");
      System.out.print("Enter a word: ");
      String word = in.nextLine();
      System.out.println("First-Middle-Last: "+word.charAt(0)+"-"+word.charAt(word.length()/2)+"-"+word.charAt(word.length()-1));
    }
}
