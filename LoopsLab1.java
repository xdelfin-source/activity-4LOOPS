
import java.util.Scanner;
import java.util.InputMismatchException;

public class LoopsLab {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nPlease enter your choice: ");
            System.out.println("1. Multiplication Table");
            System.out.println("2. Sum of Natural Numbers");
            System.out.println("3. Factorial calculator");
            System.out.println("4. Even and Odd Numbers");
            System.out.println("5. Reverse Digits of a Number");
            System.out.println("6. exit");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
// activity 1

                    System.out.println("\nMultiplication Table");
                    System.out.println("Please enter a number to get its multiplication table: ");
                    int a = scanner.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(a + "x" + i + "=" + (a * i));
                    }
                    break;

                case 2:
                    //activity 20
                    System.out.println("\nSum of Natural Numbers");
                    System.out.println("Enter an integer N to find the sum from 1 to N: ");
                    int b = scanner.nextInt();
                    int sum = 0;
                    int i = 1;
                    while (i <= b) {
                        sum += i;
                        i++;
                    }
                    System.out.println("sum = " + sum);
                    break;

                case 3:
// activity 3
                    System.out.println("\nFactorial calculator");
                    System.out.println("Enter an integer N to compute its factorial (N!): ");

                    int c = scanner.nextInt();
                    long factorial = 1;
                    int j = 1;

                    if (c < 0) {
                        System.out.println("factorial is not defined for negative numbers. ");
                    } else if (c == 0) {
                        System.out.println("factorial = 1");
                    } else {
                        do {
                            factorial *= j;
                            j++;
                        } while (j <= c);
                        System.out.println("factorial =" + factorial);
                    }
                    break;

                //activity 4
                case 4:
                    System.out.println("\nEven and Odd Numbers");
                    System.out.println("Enter a number N to print even and odd numbers from 1 to N: ");

                    int d = scanner.nextInt();
                    System.out.println("Even numbers");
                    for (int k  = 1; k <= d; k++){
                        if (k % 2 == 0){
                            System.out.println(k +" ");
                    }
                    }
                    System.out.println( );
                    
                    System.out.println("Odd numbers: ");
                    for (int k = 1; k<= d; k++ ){
                        if (k%2 != 0){
                            System.out.println(k +"");
                        }
                    }
                    System.out.println("");
                    break;
   //activity 5                 
                case 5:
                    System.out.println(" Reverse Digits of a Number");
                    System.out.println("Enter an integer to reverse its digits: ");
                    int e =scanner.nextInt();
                    int reverseNumber = 0;
                    
                    while (e != 0){
                        int digit = e % 10; 
                        reverseNumber = reverseNumber * 10 + digit;
                        e/=10;
                    }
                    System.out.println("Reversed: "+ reverseNumber);
                    break;
                case 6:
                    System.out.println("Exiting...");
             break;
                default :
                    System.out.println("Invalid choice. please enter number between 1-6. ");
             break;
             
            }
        } while (choice != 6);
        
        scanner.close();
    }
}


