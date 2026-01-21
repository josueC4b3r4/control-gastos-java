import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static final String ARCHIVO = "gastos.txt";

    static ArrayList<Gasto> gastos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static boolean cambiosPendientes = false;

    public static void main(String[] args) {
        cargarGastosDesdeArchivo();

        while (true) {
            mostrarMenu();
            int opcion = leerEnteroSeguro();

            switch (opcion) {
                case 1:
                    agregarGasto();
                    break;
                case 2:
                    mostrarGastos();
                    break;
                case 3:
                    mostrarTotalGastado();
                    break;
                case 4:
                    mostrarGastosPorCategoria();
                    break;
                case 5:
                    eliminarGastoPorNumero();
                    break;
                case 6:
                    borrarTodosLosGastos();
                    break;
                case 7:
                    if (confirmarSalida()) {
                        System.out.println("Saliendo...");
                        return;
                    }
                    break;
                case 8:
                    exportarGastosCSV();
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    static void mostrarMenu() {
        System.out.println("\n--- CONTROL DE GASTOS" + (cambiosPendientes ? " *" : "") + " ---");
        System.out.println("1. Agregar gasto");
        System.out.println("2. Ver gastos");
        System.out.println("3. Ver total gastado");
        System.out.println("4. Ver gastos por categoría");
        System.out.println("5. Eliminar gasto por número");
        System.out.println("6. Borrar todos los gastos");
        System.out.println("7. Salir");
        System.out.println("8. Exportar gastos a CSV");
        System.out.print("Elige una opción: ");
    }

    static int leerEnteroSeguro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor escribe un número: ");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        return valor;
    }

    static double leerDoubleSeguro() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Por favor escribe un monto válido (ej. 120.50): ");
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine(); // limpiar buffer
        return valor;
    }

    static void agregarGasto() {
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();
        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }

        System.out.print("Monto: ");
        double monto = leerDoubleSeguro();
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a 0.");
            return;
        }

        System.out.print("Categoría (ej. Comida/Transporte/Ocio): ");
        String categoria = scanner.nextLine().trim();
        if (categoria.isEmpty()) {
            System.out.println("La categoría no puede estar vacía.");
            return;
        }

        gastos.add(new Gasto(descripcion, monto, categoria));
        cambiosPendientes = true;

        System.out.println("Gasto agregado ✅");
    }

    static void mostrarGastos() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        }

        System.out.println("\nGASTOS:");
        for (int i = 0; i < gastos.size(); i++) {
            System.out.println((i + 1) + ". " + gastos.get(i));
        }
    }

    static void mostrarTotalGastado() {
        double total = 0;
        for (Gasto g : gastos) {
            total += g.getMonto();
        }
        System.out.println("Total gastado: $" + total);
    }

    static void mostrarGastosPorCategoria() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        }

        System.out.print("Escribe la categoría a filtrar: ");
        String categoriaBuscada = scanner.nextLine().trim();

        if (categoriaBuscada.isEmpty()) {
            System.out.println("La categoría no puede estar vacía.");
            return;
        }

        double totalCategoria = 0;
        int contador = 0;

        System.out.println("\nGastos en categoría: " + categoriaBuscada);

        for (Gasto g : gastos) {
            if (g.getCategoria().equalsIgnoreCase(categoriaBuscada)) {
                contador++;
                totalCategoria += g.getMonto();
                System.out.println(contador + ". " + g.getDescripcion() + " - $" + g.getMonto());
            }
        }

        if (contador == 0) {
            System.out.println("No se encontraron gastos en esa categoría.");
        } else {
            System.out.println("Total en " + categoriaBuscada + ": $" + totalCategoria);
        }
    }

    static void eliminarGastoPorNumero() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        }

        mostrarGastos();

        System.out.print("Escribe el número del gasto a eliminar: ");
        int num = leerEnteroSeguro();

        if (num < 1 || num > gastos.size()) {
            System.out.println("Número inválido.");
            return;
        }

        Gasto g = gastos.get(num - 1);

        System.out.print("¿Seguro que quieres eliminar \"" + g + "\"? (s/n): ");
        String r = scanner.nextLine().trim();

        if (r.equalsIgnoreCase("s")) {
            gastos.remove(num - 1);
            cambiosPendientes = true;
            System.out.println("Gasto eliminado ✅");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    static void borrarTodosLosGastos() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos para borrar.");
            return;
        }

        System.out.print("¿Seguro que quieres borrar TODOS los gastos? (s/n): ");
        String r = scanner.nextLine().trim();

        if (r.equalsIgnoreCase("s")) {
            gastos.clear();
            cambiosPendientes = true;
            System.out.println("Gastos borrados 🗑️");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    static void exportarGastosCSV() {
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos para exportar.");
            return;
        }

        Path ruta = Paths.get("gastos.csv");
        List<String> lineas = new ArrayList<>();
        lineas.add("descripcion,monto,categoria");

        for (Gasto g : gastos) {
            String desc = g.getDescripcion().replace(",", " ");
            String cat = g.getCategoria().replace(",", " ");
            lineas.add(desc + "," + g.getMonto() + "," + cat);
        }

        try {
            Files.write(ruta, lineas);
            System.out.println("Archivo gastos.csv exportado correctamente 📄");
        } catch (IOException e) {
            System.out.println("Error al exportar CSV: " + e.getMessage());
        }
    }

    static void cargarGastosDesdeArchivo() {
        Path ruta = Paths.get(ARCHIVO);
        if (!Files.exists(ruta)) return;

        try {
            List<String> lineas = Files.readAllLines(ruta);
            gastos.clear();

            for (String linea : lineas) {
                String l = linea.trim();
                if (l.isEmpty()) continue;

                Gasto g = Gasto.fromFileLine(l);
                if (g != null) {
                    gastos.add(g);
                }
            }

            cambiosPendientes = false;

        } catch (IOException e) {
            System.out.println("Error al cargar gastos: " + e.getMessage());
        }
    }

    static void guardarGastosEnArchivo() {
        Path ruta = Paths.get(ARCHIVO);

        try {
            List<String> lineas = new ArrayList<>();
            for (Gasto g : gastos) {
                lineas.add(g.toFileLine());
            }

            Files.write(ruta, lineas);
            cambiosPendientes = false;

        } catch (IOException e) {
            System.out.println("Error al guardar gastos: " + e.getMessage());
        }
    }

    static boolean confirmarSalida() {
        if (!cambiosPendientes) return true;

        System.out.print("Tienes cambios sin guardar. ¿Guardar antes de salir? (s/n/c): ");
        String r = scanner.nextLine().trim();

        if (r.equalsIgnoreCase("s")) {
            guardarGastosEnArchivo();
            System.out.println("Gastos guardados ✅");
            return true;
        } else if (r.equalsIgnoreCase("n")) {
            System.out.println("Saliendo sin guardar...");
            return true;
        } else if (r.equalsIgnoreCase("c")) {
            System.out.println("Salida cancelada.");
            return false;
        } else {
            System.out.println("Opción inválida. Cancelando salida por seguridad.");
            return false;
        }
    }
}
