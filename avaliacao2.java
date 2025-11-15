import java.util.Scanner;

public class avaliacao2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("insira as temperatura em celsius Cº: ");
        double celsius = scan.nextDouble();

        double fahrenheit = (celsius*9/5)+32;
        double kelvin = celsius+273.15;

        System.out.println("temperatura em celsius "+ celsius+" Cº");
        System.out.println("temperatura em fahrenheit "+fahrenheit+" Fº");
        System.out.println("temperatura em kelvin "+kelvin+" Kº");

    }
}
