
/**
 * Write a description of class ChatBot here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class ChatBot
{
   public static void main(String[] args){
       Scanner in = new Scanner(System.in);
       System.out.print("What is your name? ");
       String name = in.nextLine();
       System.out.println("Hi "+name);
       System.out.print("What is your favorite food? ");
       String food = in.nextLine();
       System.out.println("Aw man, I'm allergic to "+food+" :( ");
       System.out.print("What is your favorite movie? ");
       String movie = in.nextLine();
       System.out.println("I'll have to add that one to my list!");
       System.out.print("Who is your favorite celebrity? ");
       String celebrity = in.nextLine();
       System.out.println("I just saw "+celebrity+" last week!");
    }
}