public class mathopperator {
    public static void main(String[] args) {

        // 1. Arithmetic Operators
        int a = 20, b = 10;
        System.out.println("Arithmetic Operators");
        System.out.println(" Value of a is 20 and b is 10");
        System.out.println("a + b = " + (a + b));  // Addition
        System.out.println("a - b = " + (a - b));  // Subtraction
        System.out.println("a * b = " + (a * b));  // Multiplication
        System.out.println("a / b = " + (a / b));  // Division
        System.out.println("a % b = " + (a % b));  // Modulus

        // 2. Unary Operators (Pre-increment and Post-increment)
        int x = 5;
        System.out.println("Unary Operators:");
        System.out.println("Value of x is 5");
        System.out.println("Original value of x = " + x);
        System.out.println("Post-increment x++ = " + (x++));
        System.out.println("After post-increment x = " + x);
        System.out.println("Pre-increment ++x = " + (++x));
        
         // 3. Assignment Operators
        int c = 20;
        System.out.println("Value of c is 20");
        System.out.println("Assignment Operators:");
        c += 5;
        System.out.println("c += 5 → " + c);
        c -= 3;
        System.out.println("c -= 3 → " + c);
        c *= 2;
        System.out.println("c *= 2 → " + c);
        c /= 4;
        System.out.println("c /= 4 → " + c);

        // 4. Relational Operators
        int d = 13, e = 14;
        System.out.println("Relational Operators:");
        System.out.println("Value of d is 13 and e is 14");
        System.out.println("d > e : " + (d > e));
        System.out.println("d < e : " + (d < e));
        System.out.println("d == e : " + (d == e));
        System.out.println("d != e : " + (d != e));
        System.out.println("d >= e : " + (d >= e));
        System.out.println("d <= e : " + (d <= e));
        
        // 5. Logical Operators
        int o= 20;
        System.out.println ("Logical Operators:");
        System.out.println("The age is 20");
        boolean haslisence = true;
        boolean candrive= (o >= 18 && haslisence);
        System.out.println ("Can Drive:" + candrive );
        boolean needstest= (o < 18 || haslisence);
        System.out.println ("Needs test:" + needstest);

        // 6. Ternary Operator
        int age = 22;
        String result = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Ternary Operator:");
        System.out.println("The age is 22");
        System.out.println("Age status: " + result);
    }
}
