package All_JavaCore_PointsExamples;

import java.util.*;

public class AllLoops {
    public static void main(String[] args) {

        System.out.println("**** For Loop: Numbers 1-10 ****");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        System.out.println(" **** While Loop: Odd Numbers 1-20 ****");
        int a = 1;
        while (a <= 20) {
            if (a % 2 != 0) {
                System.out.print(a + " ");
            }
            a++;
        }
        System.out.println("\n");

        System.out.println(" *** Do-While Loop: Even Numbers 1-20  ***");
        int d = 1;
        do {
            if (d % 2 == 0) {
                System.out.print(d + " ");
            }
            d++;
        } while (d <= 20);
        System.out.println("\n");

        System.out.println("**** For-Each Loop: Collection Elements ****");
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList(
            "Apple", "Banana", "Mango", "Orange"
        ));
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
    }
}
