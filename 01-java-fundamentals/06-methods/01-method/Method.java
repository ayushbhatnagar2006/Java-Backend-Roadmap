// Without method

// System.out.println("Hello");
// System.out.println("Hello");
// System.out.println("Hello");


// With method
class Method {
    static void greet() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        greet();
        greet();
        greet();
    }
}

// Instead of writing the same code repeatedly, we can create a method and call it whenever needed.