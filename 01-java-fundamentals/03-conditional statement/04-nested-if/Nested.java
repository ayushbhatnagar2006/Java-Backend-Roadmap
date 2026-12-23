class Nested {
    public static void main(String[] args) {
        int pin = 1234;
        int enteredPin = 1234;
        int balance = 5000;
        int withdraw = 2000;
        
        if (enteredPin == pin) {
        
            if (balance >= withdraw) {
                System.out.println("Withdrawal successful");
            } else {
                System.out.println("Insufficient balance");
            }
        
        } else {
            System.out.println("Incorrect PIN");
        }   
        
    }
}
