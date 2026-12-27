class Initialize {
    public static void main(String[] args) {
        // 1st. String literal
        String s1 = "Hello";
        
        // 2nd. using new keyword
        String s2 = new String("hello"); 

        // Important
        System.out.println(s1==s2); // == compares whether two references point to the same object.
        System.out.println(s1.equals(s2));  // .equals() compares String contents.
        System.out.println(s1.equalsIgnoreCase(s2)); 
    }
}

// A String is a sequence of characters used to store text.