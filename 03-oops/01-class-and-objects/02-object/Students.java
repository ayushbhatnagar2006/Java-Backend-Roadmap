class Students {

    String name;
    int age;

    void study() {
        System.out.println(name + " is studying");
    }

    public static void main(String[] args) {

        Students s1 = new Students(); // object

        s1.name = "Rahul";
        s1.age = 20;

        System.out.println(s1.name);
        System.out.println(s1.age);

        s1.study();
    }
}

// Student-	Class / reference type
// s1-	Reference variable
// new-	Creates an object
// Student()-	Calls the constructor
// The object is created in heap memory, and s1 holds its reference.
