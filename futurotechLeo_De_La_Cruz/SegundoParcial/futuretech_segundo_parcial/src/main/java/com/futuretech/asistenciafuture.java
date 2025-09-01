package com.futuretech;


public class asistenciafuture {
      private String nombre;
    private String tipoMarcacion;
    private String fechaHora;

public asistenciafuture(String nombre, String tipoMarcacion, String fechaHora) {
   this.nombre = nombre;
    this.tipoMarcacion = tipoMarcacion;
    this.fechaHora = fechaHora;
} 
    public String getNombre() { return nombre; }
    public String getTipoMarcacion() { return tipoMarcacion; }
    public String getFechaHora() { return fechaHora; }
}

