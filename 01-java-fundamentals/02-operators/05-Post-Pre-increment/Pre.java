public class Pre {
    public static void main(String[] args) {
        int a = 10;

        int b = ++a;  //First increase the value, then use it.

        System.out.println(a);
        System.out.println(b);
    }
}

// 1. a starts at 10.
// 2. ++a increases a to 11.
// 3. The updated value 11 is assigned to b.
