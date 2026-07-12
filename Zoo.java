import java.util.Scanner;

public class Zoo {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print(" please enter the name:");
    String name =  input.nextLine();

    System.out.print(" please enter the color:");
    String color =  input.nextLine();

    System.out.print(" please enter the age:");
    int age =  input.nextInt();
    input. nextLine();

    System.out.print(" please enter the favFood:");
    String favfood =  input.nextLine();

    Animal animal = new Animal(name, color, age, favfood);
    animal.printDetails();
    input.close();
  } // main
} // class


