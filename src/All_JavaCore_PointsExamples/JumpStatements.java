package All_JavaCore_PointsExamples;

import java.util.Scanner;

public class JumpStatements {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        breakFunction();
        continueFunction();

        System.out.print("\n \n Enter the number check for positive/negative: ");
        int num = sc.nextInt();
        voidReturnFunction(num);

        System.out.print("\n Enter the number to get its square: ");
        int sq = sc.nextInt();
        int result = returnSquareFunction(sq);
        System.out.println("Square of Number = " + result);

        sc.close();
    }

    // ---------------------- BREAK FUNCTION ----------------------
    public static void breakFunction() {
        System.out.println("\n***** Break Example: Display Numbers Until 5 *****");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Break Statement Run");
                break;   
            }
            System.out.print(i + " ");
        }
    }

    // ---------------------- CONTINUE FUNCTION ----------------------
    public static void continueFunction() {
        System.out.println("\n\n ***** Continue Example: Skip Number 3 Iteration *****");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;  
            }
            System.out.print(i + " ");
        }
    }

    // ---------------------- RETURN IN VOID FUNCTION ----------------------
    public static void voidReturnFunction(int n) {
        System.out.println("\n\n *****  Return Example (Void): Positive / Negative Check *****");

        if (n < 0) {
            System.out.println("Number is Negative.");
            return;  // exit this method
        }

        System.out.println("Number is Positive.");
    }

    // ---------------------- RETURN VALUE FUNCTION ----------------------
    public static int returnSquareFunction(int n) {
        return n * n;   
    }
}
