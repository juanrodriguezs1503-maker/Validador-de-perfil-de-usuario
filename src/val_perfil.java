import java.util.Scanner;

public class val_perfil {
    public static void main(String[] args) {

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n¿Cúal es tu Nombre?: ");
        nombreUsuario = scanner.nextLine();

        System.out.println("\nDime tu edad: ");
        edad = scanner.nextInt();

        System.out.println("\n¿Cuanto Dinero tienes en Cuenta: $");
        saldoCuenta = scanner.nextDouble();

        System.out.println("\n¿Eres premium? True / False: ");
        esPremium = scanner.nextBoolean();

        scanner.nextLine();

        boolean accesoExclusivo = esPremium && (edad >= 18);
        boolean calificaPromocion = (saldoCuenta > 1000) || (edad < 25);
        boolean perfilIncompleto = (saldoCuenta == 0) || (!nombreUsuario.equals("invitado") );
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);


        System.out.println("\n---VALIDACIÓN DE PERFIL---");
        System.out.println("\nUsuario: " + nombreUsuario);
        System.out.println("\nEdad: " + edad);
        System.out.println("\nSaldo de la cuenta: $" + saldoCuenta);
        System.out.println("\nCuenta Premium: " + esPremium);
        System.out.println("----------------------------------------------------");
        System.out.println("\nAcceso Exclusivo: " + accesoExclusivo);
        System.out.println("\nAplica para Promoción: " + calificaPromocion);
        System.out.println("\nPerfil Incompleto: " + perfilIncompleto);
        System.out.println("\nPerfil Activo Total: " + perfilActivoTotal);




    }
}
