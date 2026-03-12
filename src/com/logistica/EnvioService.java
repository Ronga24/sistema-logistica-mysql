package com.logistica;

import java.util.List;

public class EnvioService {
    // Dependemos de la abstracción, no de la implementación.
    private final CalculadorCosto calculador;
    private final EnvioRepository repository;

    public EnvioService(CalculadorCosto calculador, EnvioRepository repository) {
        this.calculador = calculador;
        this.repository = repository;
    }

    public void procesarEnvio(PedidoEnvio pedido) {
        double costoFinal = calculador.calcular(pedido);

        repository.guardar(pedido, costoFinal);
        
        System.out.println("--- PROCESANDO ENVIO ---");
        System.out.println("Descripción: " + pedido.getDescripcion());
        System.out.println("Costo calculado: $" + costoFinal);
        System.out.println("Estado: Listo en la base de datos.");
    }

    public void mostrarHistorial() {
    List<PedidoEnvio> todos = repository.obtenerTodos();
    if (todos.isEmpty()) {
        System.out.println("No hay envíos registrados.");
    } else {
        System.out.println("--- HISTORIAL DE ENVIOS ---");
        for (PedidoEnvio p : todos) {
            System.out.println("Paquete: " + p.getDescripcion() + " | Peso: " + p.getPesoKG() + "kg " + " | Distancia: " + p.getDistanciaKM());
        }
        }
    }

    public void eliminarPedido(int id) {
    repository.eliminarPorId(id);
}
}
