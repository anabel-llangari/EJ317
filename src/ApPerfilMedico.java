
import java.util.Scanner;

public class ApPerfilMedico {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   SISTEMA DE PERFIL MÉDICO DIGITAL    ");
        System.out.println("========================================");
        System.out.println();

        System.out.print("Primer nombre       : ");
        String primerNombre = scanner.nextLine().trim();

        System.out.print("Apellido            : ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Sexo (M/F)          : ");
        String sexo = scanner.nextLine().trim().toUpperCase();

        System.out.print("Día de nacimiento   : ");
        int dia = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Mes de nacimiento   : ");
        int mes = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Año de nacimiento   : ");
        int anio = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Altura (cm)         : ");
        double altura = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Peso   (kg)         : ");
        double peso = Double.parseDouble(scanner.nextLine().trim());

        scanner.close();

        PerfilMedico perfil = new PerfilMedico(
                primerNombre, apellido, sexo,
                dia, mes, anio,
                altura, peso
        );

        int    edad           = perfil.calcularEdad();
        double bmi            = perfil.calcularBMI();
        String categoriaBMI   = perfil.categoriaBMI();
        int    fcMaxima       = perfil.calcularFrecuenciaCardiacaMaxima();
        double[] rangoFC      = perfil.calcularRangoFrecuenciaCardiaca();

        // --- Presentación de resultados ---
        System.out.println();
        System.out.println("========================================");
        System.out.println("        PERFIL MÉDICO DEL PACIENTE     ");
        System.out.println("========================================");
        System.out.println(perfil);

        System.out.println();
        System.out.println("---- RESULTADOS CALCULADOS -------------");
        System.out.printf("Edad                : %d años%n", edad);
        System.out.printf("BMI                 : %.2f  →  %s%n", bmi, categoriaBMI);
        System.out.printf("Frec. card. máxima  : %d lpm%n", fcMaxima);
        System.out.printf("Rango frec. card.   : %.1f – %.1f lpm%n",
                rangoFC[0], rangoFC[1]);

        System.out.println();
        System.out.println("========================================");
        System.out.println("         TABLA DE VALORES DE BMI       ");
        System.out.println("========================================");
        System.out.println("  Bajo peso  :  menos de 18.5");
        System.out.println("  Normal     :  entre 18.5 y 24.9");
        System.out.println("  Sobrepeso  :  entre 25.0 y 29.9");
        System.out.println("  Obeso      :  30.0 o más");
        System.out.println("========================================");
        System.out.printf("%n  Su BMI de %.2f corresponde a: %s%n", bmi, categoriaBMI);
        System.out.println("========================================");
    }
}