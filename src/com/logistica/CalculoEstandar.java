package com.logistica;
public class CalculoEstandar implements CalculadorCosto{
    private final double PRECIO_POR_KM = 50.0;
    private final double PRECIO_POR_KG =20.0;

    @Override
    public double calcular(PedidoEnvio pedido){
        double total = (pedido.getDistanciaKM() * PRECIO_POR_KM) +(pedido.getPesoKG() * PRECIO_POR_KG);
        return total;
    } 
}