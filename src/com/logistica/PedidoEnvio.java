package com.logistica;

// Esta clase solo busca Representar que es lo que estamos enviando
public class PedidoEnvio {
    private final double PesoKG;
    private final double DistanciaKM;
    private final String descripcion;

    public PedidoEnvio(double PesoKG, double DistanciaKM, String descripcion){
        this.PesoKG = PesoKG;
        this.DistanciaKM = DistanciaKM;
        this.descripcion = descripcion;
    }

    public double getPesoKG(){
        return PesoKG;
    }
    public double getDistanciaKM(){
        return DistanciaKM;
    }
    public String getDescripcion(){ 
        return descripcion;
    }
}
