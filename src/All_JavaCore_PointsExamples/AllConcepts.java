package All_JavaCore_PointsExamples;

public class AllConcepts 
{
    public static void main(String[] args) 
    {

        System.out.println("=== OPERATOR PRECEDENCE ===");
        int result = 10 + 20 * 3;   // * runs before +
        System.out.println("10 + 20 * 3 = " + result);

        int leftToRight = 100 / 10 * 2; // left-to-right associativity
        System.out.println("100 / 10 * 2 = " + leftToRight);

        System.out.println("\n=== IF / ELSE / NESTED IF ===");
        int marks = 75;

        if (marks >= 40) {
            if (marks >= 75) {
                System.out.println("Distinction");
            } else {
                System.out.println("Pass");
            }
        } else {
            System.out.println("Fail");
        }
        
        System.out.println("\n ***** TRADITIONAL SWITCH *****");
        int color = 2;

        switch (color) {
            case 1: System.out.println("Yellow"); break;
            case 2: System.out.println("Green"); break;
            case 3: System.out.println("Red"); break;
            default: System.out.println("Invalid Colour");
        }
        
        System.out.println("\n **** MODERN SWITCH (ARROW SYNTAX) ****");
        int studId = 3;
        switch (studId) {
            case 1 -> System.out.println("Monika");
            case 2 -> System.out.println("Tushar");
            case 3 -> System.out.println("Rohan");
            default -> System.out.println("Invalid Student ID");
        }
        
        System.out.println("\n=== SWITCH EXPRESSION WITH YIELD ===");
        int car = 3;
        String carName = switch (car) {
            case 1 -> "Swift";
            case 2 -> "Nano";
            case 3 -> {
                // multiple lines, so we use yield
                System.out.println("Inside yield block...");
                yield "Mercedes";
            }
            default -> "Unknown";
        };

        System.out.println("You can Select Car Name is: " + carName);
        
        
    }
}
        
