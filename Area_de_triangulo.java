import java.util.Scanner;

public class Area_de_triangulo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double base, altura, area;

        System.out.print("Base del triángulo: ");
        base = sc.nextDouble();

        System.out.print("Altura del triángulo: ");
        altura = sc.nextDouble();

        area = (base * altura) / 2;

        System.out.println("El área es: " + area);

        sc.close();
    }
}