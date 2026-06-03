//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // ---CONFIGURACIÓN INICIAL ---
        Scanner teclado = new Scanner(System.in);
        double saldo = 50000; //Saldo inicial
        int pinCorrecto = 1234; //Contraseña por defecto
        boolean accesoConcedido =false;
        int opcion = 0;
        String historial = "No se han realizado movimientos. ";

        System.out.println("=== BIENVENIDO AL SISTEMA DE CAJERO AUTOMÁTICO  ===");

        //Mejora: Sistema de validación de contraseña
        System.out.println("Por favor, ingrese su clave PIN de acceso");
        int pinIngresado = teclado.nextInt();

        if (pinIngresado == pinCorrecto) {
            accesoConcedido = true;
            System.out.println("¡Acceso concedido!\n");
        } else {
            System.out.println("Contraseña incorrecta. Acceso denegado.");
        }

        // --- MENÚ PRINCIPAL (Solo si la contraseña fue correcta) ---
        if (accesoConcedido) {
            do {
                System.out.println("--------- MENÚ DE OPCIONES ---------");
                System.out.println("1. Consultar saldo");
                System.out.println("2. Depositar dinero");
                System.out.println("3. Retirar dinero");
                System.out.println("4. Ver historial de movimientos (Mejora)");
                System.out.println("5. Salir");
                System.out.println("Seleccione una opción: ");
                opcion = teclado.nextInt();

                switch (opcion) {
                    case 1:
                        // Consultar saldo
                        System.out.println("\nSu saldo actual es: $" + saldo + "\n");
                        break;

                    case 2:
                        // Depositar dinero
                        System.out.println("\nIngrese la cantidad a depositar: $");
                        double deposito = teclado.nextDouble();
                        if (deposito > 0) {
                            saldo += deposito; // Modificar el saldo
                            historial = "Depósito realizado por: $" + deposito;
                            System.out.println("¡Depósito exitoso! Nuevo saldo: $" + saldo + "\n");
                        } else {
                            System.out.println("Monto inválido. \n");
                        }
                        break;

                    case 3:
                        // Retirar dinero con validación de saldo
                        System.out.println("\nIngrese la cantidad a retirar: $");
                        double retiro = teclado.nextDouble();

                        if (retiro > saldo) {
                            // Validar que no se pueda retirar más de lo disponible
                            System.out.println("Error: Saldo insuficiente. Su saldo es de: $" + saldo + "\n");
                        } else if (retiro <= 0) {
                            System.out.println("Monto inválido.\n");
                        } else {
                            saldo -= retiro; // Modificar el saldo
                            historial = "Retiro realizado por: $" + retiro;
                            System.out.println("¡Retiro exitoso! Retire su dinero. Nuevo saldo: $" + saldo + "\n");

                        }
                        break;

                    case 4:
                        // Mostrar la mejora del historial
                        System.out.println("\nÚltimo movimiento: " + historial + "\n");
                        break;

                    case 5:
                        // Salir
                        System.out.println("\nGracias por utilizar nuestro cajero automático. ¡Hasta pronto!");
                        break;

                    default:
                        System.out.println("\nOpción no válida. Intente nuevamente. \n");
                        break;
                }
            } while (opcion != 5);
        }

        teclado.close();


    }
}