class Bc {
    public static void main(String[] args) {
        for(int i = 1; i <= 5; i++) {
            if(i==2){
                continue; // Skips the current iteration and moves to the next iteration.
            }
            if(i == 3) {
                break; // break the loop.
            }
            System.out.print(i + " ");
        }
    }
}
