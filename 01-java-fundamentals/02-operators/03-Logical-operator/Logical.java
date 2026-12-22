public class Logical {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
    
        System.out.println(a < b && b > 15);
        System.out.println(a > b || b == 20);
        System.out.println(!(a == 10));
        System.out.println(a > 5 && b < 15);
        System.out.println(a == 10 || b < 10);
        
    }
}
// short-circuit evaluation.

// With &&, if the first condition is false, Java doesn't evaluate the second condition.
// With ||, if the first condition is true, Java doesn't evaluate the second condition.