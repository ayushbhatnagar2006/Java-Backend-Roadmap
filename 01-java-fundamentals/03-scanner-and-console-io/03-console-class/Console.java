import java.io.Console;
class console {
    public static void main(String[] args) {

        Console c = System.console();

        if(c != null) {
            String name = c.readLine("Enter name: ");
            System.out.println("Hello " + name);
        }
    }
}
