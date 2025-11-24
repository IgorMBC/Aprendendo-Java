import java.util.Scanner;

public class InputScanner {
    private final Scanner input;

    public InputScanner() {
        input = new Scanner(System.in);
    }

    public void inputCloser() {
        input.close();
    }

    public String name(String name) {
        System.out.println(name);
        return input.nextLine();
    }

    public int age(String age) {
        System.out.println(age);
        int idade = input.nextInt();
        input.nextLine();
        return idade;
    }

    public double height(String height) {
        System.out.println(height);
        double altura = input.nextDouble();
        input.nextLine();
        return altura;
    }
}
