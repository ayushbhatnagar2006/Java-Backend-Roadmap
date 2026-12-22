public class Post {
    public static void main(String[] args) {
        int a = 10;

        int b = a++;  //First use the current value, then increase it.

        System.out.println(a);
        System.out.println(b);
    }
}

// 1. a starts at 10.
// 2. Old value 10 is assigned to b.
// 3. Then a becomes 11.