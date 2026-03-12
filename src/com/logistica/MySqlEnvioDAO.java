package com.logistica;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlEnvioDAO implements EnvioRepository {
    private final String URL = System.getenv("DB_URL");
    private final String USER = System.getenv("DB_USER"); 
    private final String PASS = System.getenv("DB_PASS");

    @Override
    public void guardar(PedidoEnvio pedido, double costo) {
        String sql = "INSERT INTO envios (descripcion, peso, distancia, costo_final) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, pedido.getDescripcion());
            pstmt.setDouble(2, pedido.getPesoKG());
            pstmt.setDouble(3, pedido.getDistanciaKM());
            pstmt.setDouble(4, costo);
            
            pstmt.executeUpdate();
            System.out.println("LOG: Guardado en MySQL con éxito.");
            
        } catch (SQLException e) {
            System.err.println("Error de MySQL: " + e.getMessage());
        }
    }

    @Override
    public List<PedidoEnvio> obtenerTodos() {
        List<PedidoEnvio> lista = new ArrayList<>();
        String sql = "SELECT descripcion, peso, distancia FROM envios";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String desc = rs.getString("descripcion");
                double peso = rs.getDouble("peso");
                double dist = rs.getDouble("distancia");

                PedidoEnvio p = new PedidoEnvio(peso, dist, desc);
                lista.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Error al recuperar datos: " + e.getMessage());
        }
        
        return lista;
    } 

    @Override
    public void eliminarPorId(int id) { 
        String sql = "DELETE FROM envios WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Pedido con ID: " + id + " eliminado con éxito.");
            } else {
                System.out.println("No se encontró ningún paquete con ID " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error de MySQL al eliminar: " + e.getMessage());
        }
    }
}