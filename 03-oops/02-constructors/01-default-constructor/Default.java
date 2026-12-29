class Default {
    String name;
    int age;
    
    // If you don't write any constructor in your class, Java automatically provides a no-argument constructor.
    public static void main(String[] args) {
        Default d= new Default();
    
        System.out.println(d.name); // null.
        System.out.println(d.age); // 0.
    }
}
