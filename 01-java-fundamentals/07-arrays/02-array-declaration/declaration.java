class declaration {
    public static void main(String[] args) {
        // Direct Initialization
        // int[] arr = {10, 20, 30, 40, 50}; 

        // Declare size first
        int[] arr = new int[5];
        for(int i=0; i<5; i++){
            arr[i]= i*10;
        }

    }
}
