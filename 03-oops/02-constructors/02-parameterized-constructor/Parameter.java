class Parameter {
    String name;
    int age;

    // If you declare any constructor yourself, Java will not automatically provide the no-argument default constructor.
    Parameter(String n, int a){
        name= n;
        age= a;
    }

    public static void main(String[] args) {
        Parameter p= new Parameter("Ayush", 21);

        System.out.println(p.name);
        System.out.println(p.age);
    }
}
