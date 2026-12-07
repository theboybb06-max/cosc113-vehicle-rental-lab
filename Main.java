import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TransportationSystem system = new TransportationSystem();
        system.run(input);
        input.close();
    }
}
