package All_JavaCore_PointsExamples;

import java.util.Scanner;

public class AllOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();


        System.out.println("\n***** ARITHMETIC OPERATORS (+, -, *, /, %) ****");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));


        System.out.println("\n **** UNARY OPERATORS (++ , -- , + , -) ****");
        int x = a;
        System.out.println("Original x = " + x);
        System.out.println("++x = " + (++x)); 
        System.out.println("x++ = " + (x++)); 
        System.out.println("--x = " + (--x)); 
        System.out.println("x-- = " + (x--)); 
        System.out.println("Unary minus (-x) = " + (-x));


        System.out.println("\n **** RELATIONAL OPERATORS (>, <, >=, <=, ==, !=) ****");
        System.out.println("a > b  = " + (a > b));
        System.out.println("a < b  = " + (a < b));
        System.out.println("a >= b = " + (a >= b));
        System.out.println("a <= b = " + (a <= b));
        System.out.println("a == b = " + (a == b));
        System.out.println("a != b = " + (a != b));


        System.out.println("\n **** LOGICAL OPERATORS (&&, ||, !) =====");

        boolean p = (a > 0);
        boolean q = (b > 0);

        System.out.println("p = (a > 0) → " + p);
        System.out.println("q = (b > 0) → " + q);
        System.out.println("p && q = " + (p && q)); // both true?
        System.out.println("p || q = " + (p || q)); // any true?
        System.out.println("!p = " + (!p));         // reverse


        System.out.println("\n ****** ASSIGNMENT OPERATORS (=, +=, -=, *=, /=, %=) *****");
        int c = a;
        System.out.println("c = " + c);

        c += b;   System.out.println("c += b → " + c);
        c -= b;   System.out.println("c -= b → " + c);
        c *= b;   System.out.println("c *= b → " + c);
        if (b != 0) {
            c /= b;   System.out.println("c /= b → " + c);
            c %= b;   System.out.println("c %= b → " + c);
        } else {
            System.out.println("(Cannot Do /= and %= because b = 0)");
        }


        System.out.println("\n***** BITWISE OPERATORS (&, |, ^, ~) ****");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a    = " + (~a));


        System.out.println("\n***** SHIFT OPERATORS (<<, >>, >>>) ****");
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));


        System.out.println("\n****  TERNARY OPERATOR ( ? : ) ****");
        String result = (a > b) ? "a is greater" : "b is greater or equal";
        System.out.println("Result: " + result);

        sc.close();
    }
}
