package ec.edu.fundacion.inventario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

/**
 * Representa el registro de una donación recibida por la Fundación.
 * Los datos se piden por teclado y se validan con try-catch y rangos.
 */
public class RegistroDonacion {

    // Rangos permitidos para validar los datos
    private static final int CANTIDAD_MINIMA = 1;
    private static final int CANTIDAD_MAXIMA = 10000;
    private static final double VALOR_MINIMO = 0.01;
    private static final double VALOR_MAXIMO = 100000.00;

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private String donante;
    private String producto;
    private int cantidad;
    private double valor;      // valor unitario en dólares
    private LocalDate fecha;

    public RegistroDonacion(String donante, String producto, int cantidad,
                            double valor, LocalDate fecha) {
        this.donante = donante;
        this.producto = producto;
        this.cantidad = cantidad;
        this.valor = valor;
        this.fecha = fecha;
    }

    public double calcularTotal() {
        return cantidad * valor;
    }

    public void mostrar() {
        System.out.println();
        System.out.println("===== REGISTRO DE DONACIÓN =====");
        System.out.printf("Donante : %s%n", donante);
        System.out.printf("Producto: %s%n", producto);
        System.out.printf("Cantidad: %d unidades%n", cantidad);
        System.out.printf("Valor   : $%.2f c/u%n", valor);
        System.out.printf("Total   : $%.2f%n", calcularTotal());
        System.out.printf("Fecha   : %s%n", fecha.format(FORMATO_FECHA));
    }

    // ---------- Lectura y validación de datos ----------

    private static String leerTexto(Scanner teclado, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = teclado.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Error: este dato no puede estar vacío.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static int leerCantidad(Scanner teclado) {
        while (true) {
            System.out.print("Cantidad (" + CANTIDAD_MINIMA + " a " + CANTIDAD_MAXIMA + "): ");
            try {
                int cantidad = Integer.parseInt(teclado.nextLine().trim());
                if (cantidad < CANTIDAD_MINIMA || cantidad > CANTIDAD_MAXIMA) {
                    System.out.println("Error: la cantidad debe estar entre "
                            + CANTIDAD_MINIMA + " y " + CANTIDAD_MAXIMA + ".");
                } else {
                    return cantidad;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: la cantidad debe ser un número entero.");
            }
        }
    }

    private static double leerValor(Scanner teclado) {
        while (true) {
            System.out.printf("Valor unitario en $ (%.2f a %.2f): ", VALOR_MINIMO, VALOR_MAXIMO);
            try {
                double valor = Double.parseDouble(teclado.nextLine().trim().replace(',', '.'));
                if (valor < VALOR_MINIMO || valor > VALOR_MAXIMO) {
                    System.out.printf("Error: el valor debe estar entre %.2f y %.2f.%n",
                            VALOR_MINIMO, VALOR_MAXIMO);
                } else {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: el valor debe ser un número (ejemplo: 2.50).");
            }
        }
    }

    private static LocalDate leerFecha(Scanner teclado) {
        while (true) {
            System.out.print("Fecha de la donación (dd/MM/yyyy): ");
            try {
                LocalDate fecha = LocalDate.parse(teclado.nextLine().trim(), FORMATO_FECHA);
                if (fecha.isAfter(LocalDate.now())) {
                    System.out.println("Error: la fecha no puede ser futura.");
                } else {
                    return fecha;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Error: fecha inválida. Use el formato dd/MM/yyyy.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("--- Registro de donaciones de la Fundación ---");
        String donante = leerTexto(teclado, "Nombre del donante: ");
        String producto = leerTexto(teclado, "Producto donado: ");
        int cantidad = leerCantidad(teclado);
        double valor = leerValor(teclado);
        LocalDate fecha = leerFecha(teclado);

        RegistroDonacion donacion = new RegistroDonacion(donante, producto, cantidad, valor, fecha);
        donacion.mostrar();

        teclado.close();
    }
}
