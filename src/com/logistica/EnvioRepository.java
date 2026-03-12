package com.logistica;
import java.util.List;

public interface EnvioRepository {
    void guardar(PedidoEnvio pedido, double costo);
    List<PedidoEnvio> obtenerTodos();
    void eliminarPorId(int id);
}