class Builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello"); // initialization.

        // Methods:
        System.out.println(sb.append(" World"));
        System.out.println(sb.insert(3, "bad"));
        System.out.println(sb.delete(3, 5));
        System.out.println(sb.deleteCharAt(1));
        System.out.println(sb.reverse());
        System.out.println(sb.replace(1, 3, "hello"));
        System.out.println(sb.charAt(2));
        System.out.println(sb.length());
        
        
        sb.setCharAt(1,'b');
        System.out.println(sb);
    }
}

// Stringbuilder is mutable