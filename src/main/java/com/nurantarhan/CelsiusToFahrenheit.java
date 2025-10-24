import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Santigrat (Celsius) cinsinden sıcaklığı girin: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Fahrenheit cinsinden sıcaklık: " + fahrenheit);

        sc.close();
    }
}
