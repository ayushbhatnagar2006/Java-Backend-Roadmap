class Student {
    String name;
    int age;
    
    // one class have multiple constructors called constructor overloading.
    Student(){
        name= "unknown";
        age=0;
    }
    Student(String n){
        name= n;
    }
    Student(String n, int a){
        name= n;
        age= a;
    }
    public static void main(String[] args) {
        Student s1= new Student();
        Student s2= new Student("ayush");
        Student s3= new Student("Ayush", 21);

        System.out.println(s1.name);
        System.out.println(s2.name);
        System.out.println(s3.age);

    }
}
