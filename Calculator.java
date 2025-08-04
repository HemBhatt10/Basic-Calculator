
import java.util.Scanner;

public  class Calculator{
    //  methods
     static double add(double num1,double num2){
            return num1+num2;
        }
        static double substract(double num1,double num2){
            return num1-num2;
        }
        static double multiply(double num1,double num2){
            return num1*num2;
        }
        static double divide(double num1,double num2){
            if (num2!=0) {
                return num1/num2;
            }else{
                System.out.println("Error:Division by Zero!");
                return 0;
            }
            
        }
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int choice;
       double num1,num2,result;

       do { 
        // give option for calculator
           System.out.println("\n Basic Calculator----");
           System.out.println("1.Addition");
           System.out.println("2.Subtraction");
           System.out.println("3.Multiplication");
           System.out.println("4.Division");
           System.out.println("5.Exit");
           System.out.print("Choice an opertion :");
           choice = scanner.nextInt();
           if (choice>=1 && choice <=4) {
            System.out.print("Enter first Number : ");
            num1=scanner.nextDouble();
            System.out.print("Enter second number : ");
            num2 = scanner.nextDouble();

            switch (choice) {
                case 1 -> {
                    result = add(num1, num2);
                    System.out.println("Result : " + result);
                   }
                case 2 -> {
                    result = substract(num1, num2);
                    System.out.println("Result : " + result);
                   }
                case 3 -> {
                    result = multiply(num1, num2);
                    System.out.println("Result : " + result);
                   }
                case 4 -> {
                    result = divide(num1, num2);
                    System.out.println("Result : " + result);
                   }
            }
           }
          
           else if(choice != 5){
            System.out.println("Invalid choice! please try again");
           }
       }
        // for exite calculators
       while (choice != 5);
       System.out.println("Calculator exited.");
       scanner.close();
    }
}