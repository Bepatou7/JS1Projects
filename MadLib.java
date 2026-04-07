
/**
 * Write a description of class FirstMiddleLast here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class MadLib
{
  public static void main(String[] args){
      Scanner in = new Scanner(System.in);
      System.out.println("Let's play madlibs!");
      
      System.out.print("Enter an adjective: ");
      String one = in.nextLine();
      
      System.out.print("Enter a noun(person): ");
      String two = in.nextLine();
      
      System.out.print("Enter a verb: ");
      String three = in.nextLine();
      
      System.out.print("Enter an adjective: ");
      String four = in.nextLine();
      
      System.out.print("Enter a type of building: ");
      String five = in.nextLine();
       
      System.out.print("Enter a number: ");
      String six = in.nextLine();
      
      System.out.print("Enter a plural noun: ");
      String seven = in.nextLine();
      
      System.out.print("Enter any  word: ");
      String eight = in.nextLine();
   
      System.out.println("One " + one + " day, a " + two + " walked into a bank looking very suspicious. They began to " + three + " loudly, causing everyone to stare. Suddenly, they pulled out a " + four + " plan to rob the entire " + five +"! There were exactly " + six + " " + seven + " all shouting " + eight + "!!");


    }
}