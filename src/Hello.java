public class Hello {
    public static void main(String[] args) {
        InputScanner input = new InputScanner();

        String name = input.name("Digite seu nome: ");
        int age = input.age("Digite sua idade: ");
        double height = input.height("Digite sua altura: ");

        System.out.println("Nome: " + name);
        System.out.println("Idade: " + age);
        System.out.println("Altura: " + height);

        input.inputCloser();
    }
}