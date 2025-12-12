/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2.parcial;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Admin
 */
public class Pedido {
    
    // ATRIBUTOS
    private LocalDate fechaPedido;
    private LocalTime horaPedido;
    
    // CONSTRUCTOR
    public Pedido() {
        this.fechaPedido = LocalDate.now();
        this.horaPedido = LocalTime.now();
    }
    
    // GETTERS
    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public LocalTime getHoraPedido() {
        return horaPedido;
    }
    
    // SETTERS
    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public void setHoraPedido(LocalTime horaPedido) {
        this.horaPedido = horaPedido;
    }
    
     // Método para obtener la fecha formateada
    public String getFechaPedidoFormateada() {
        DateTimeFormatter formatoDeseado = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return fechaPedido.format(formatoDeseado);
    }
    
}
