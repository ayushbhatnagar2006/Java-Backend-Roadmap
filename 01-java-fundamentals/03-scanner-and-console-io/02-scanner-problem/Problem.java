import java.util.Scanner;
public class Problem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = sc.nextInt(); // after enter age it leaves the \n(new line) in input buffer.
        sc.nextLine(); // if we do not write this line then the name is empty becuase name takes \n. 

        System.out.println("Enter your name:");
        String name = sc.nextLine();
    
        System.out.println(age);
        System.out.println(name);
        sc.close();
        
    }
}
