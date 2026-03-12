package com.logistica;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CalculadorCosto calculador = new CalculoEstandar();
        EnvioRepository repo = new MySqlEnvioDAO();
        EnvioService service = new EnvioService(calculador, repo);

        try (Scanner teclado = new Scanner(System.in)) {
            System.out.println("¿Qué operación desea hacer?\n 1-Cargar pedido\n 2-Ver paquetes\n 3-Eliminar paquete\n Ingrese opción:");
            
            if (teclado.hasNextInt()) {
                int opcion = teclado.nextInt();
                teclado.nextLine(); 

                switch (opcion) {
                    case 1 -> crear_paquete(teclado, service);
                    case 2 -> service.mostrarHistorial();
                    case 3 -> eliminar_paquete(teclado, service);
                    default -> System.out.println("Opción no válida.");
                }
            }
        } 
    }

    public static void crear_paquete(Scanner teclado, EnvioService service) {
        System.out.println("Ingrese descripción del producto:");
        String descrip = teclado.nextLine();

        System.out.println("Ingrese peso del producto (KG):");
        double peso = teclado.nextDouble();

        System.out.println("Ingrese distancia (KM):");
        double distancia = teclado.nextDouble();
        teclado.nextLine(); 

        PedidoEnvio mipaquete = new PedidoEnvio(peso, distancia, descrip);
        service.procesarEnvio(mipaquete);
    }

    // Corregido: Agregamos la llave de cierre para que no rompa el código siguiente
    public static void mostrarpaquetes(){
    }

    public static void eliminar_paquete(Scanner teclado, EnvioService service) {
        System.out.print("Ingrese el ID del paquete que desea eliminar: ");
        if (teclado.hasNextInt()) {
            int id = teclado.nextInt();
            teclado.nextLine(); 
            service.eliminarPedido(id); // Llamamos al método del servicio
        } else {
            System.out.println("Error: Debe ingresar un número válido.");
            teclado.nextLine(); 
        }
    }
}