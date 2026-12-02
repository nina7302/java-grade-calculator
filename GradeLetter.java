import java.util.Scanner;

//Nina Dora CSCI 1 GradeLetter Assignment 3

public class GradeLetter
{
   public static void main(String[] args)
   {
      int testScore;
      String input;

      Scanner keyboard = new Scanner(System.in);

      System.out.print("Enter your score: ");
      testScore = keyboard.nextInt();

      
      if (testScore < 60)
         System.out.println("A score of " + testScore + " is equal to a grade of F.\nYou can do better.");
      else if (testScore < 70)
          System.out.println("A score of " + testScore + " is equal to a grade of D.\nAt least you are done.");
      else if (testScore < 80)
          System.out.println("A score of " + testScore + " is equal to a grade of C.\nYou did average.");
      else if (testScore < 90)
          System.out.println("A score of " + testScore + " is equal to a grade of B.\nYou did good!");
      else
          System.out.println("A score of " + testScore + " is equal to a grade of A.\nYou did excellent!");
   }
}
