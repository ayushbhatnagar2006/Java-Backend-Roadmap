class Do {
    public static void main(String[] args) {
        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while(i <= 5);
    }
}

// do while executes the body at least once even if the condition is false.