
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] notas = new double[5];

        System.out.println("Ingrese 5 notas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        double definitiva = suma / notas.length;

        double mayor = notas[0];
        for (double n : notas) {
            if (n > mayor) mayor = n;
        }

        double menor = notas[0];
        for (double n : notas) {
            if (n < menor) menor = n;
        }

        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double temp = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = temp;
                }
            }
        }

        int encimaPromedio = 0;
        for (double n : notas) {
            if (n > definitiva) encimaPromedio++;
        }

        System.out.println("\n==== RESUMEN DE NOTAS ====");
        System.out.println("Nota definitiva: " + definitiva);
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);

        System.out.print("Notas ordenadas: ");
        for (double n : notas) {
            System.out.print(n + " ");
        }

        System.out.println("\nNotas por encima del promedio: " + encimaPromedio);

        sc.close();
    }
}
