package Presentacion;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class Producto implements Comparable<Producto>,Serializable {
    long codigo;            // Código único del producto
    String nombre;          // Nombre del producto
    String categoria;       // Categoría (ej: "Lácteos", "Bebidas")
    float precio;          // Precio por unidad
    int stock;              // Cantidad en inventario
    LocalDate fechaIngreso; // Fecha de ingreso al inventario
    boolean activo;         // Estado del producto (activo/inactivo)

    // Constructor principal
    public Producto(long codigo, String nombre, String categoria, float precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.fechaIngreso = LocalDate.now();
        this.activo = true;
    }
    
    public Producto(long codigo, String nombre, String categoria, float precio, int stock, 
            LocalDate Fecha, boolean activo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.fechaIngreso = Fecha;
        this.activo = activo;
    }

    // Constructor vacío
    public Producto() {}

    // Getters y setters
    
    
    public long getCodigo() { 
        return codigo; 
    }
    
    public void setCodigo(long codigo) { 
        this.codigo = codigo; 
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getCategoria() { 
        return categoria.toLowerCase(); 
    }
    
    public void setCategoria(String categoria) { 
        this.categoria = categoria; 
    }

    public float getPrecio() { 
        return precio; 
    }
    
    public void setPrecio(float precio) { 
        this.precio = precio; 
    }

    public int getStock() { 
        return stock; 
    }
    
    public void setStock(int stock) { 
        this.stock = stock; 
    }

    public LocalDate getFechaIngreso() { 
        return fechaIngreso; 
    }
    
    public void setFechaIngreso(LocalDate fechaIngreso) { 
        this.fechaIngreso = fechaIngreso; 
    }

    public boolean isActivo() { 
        return activo; 
    }
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }

    public void aumentarStock(int cantidad) {
        this.stock += cantidad;
    }

    public boolean reducirStock(int cantidad) {
        if (cantidad <= stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public float valorInventario() {
        return this.precio * this.stock;
    }
    
    public String getFecha() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
            "d'-'MMMM'-'yyyy", new Locale("es", "ES")
        );
        return this.fechaIngreso.format(formatter);
    }
    
    
    @Override
    public int compareTo(Producto otro) {
        return Long.compare(this.codigo, otro.codigo);
    }

    @Override
    public String toString() {
        return String.format("|%-14d| %-25s| %-20s| %-10.2f| %-8d| %-20s| %-10.2f| %-8s|",
                         codigo, nombre, categoria, precio, stock, 
                         getFecha(),valorInventario(), (activo ? "Sí" : "No"));
    }
    
    public String informacion(){
        return String.format("""
                             Codigo: %d
                             Nombre: %s
                             Categoria: %s
                             Precio: %10.2f bs
                             Stock: %d
                             Fecha de ingreso: %s
                             Estado: %s
                             Valor inventario: %10.2f bs 
                             """, 
                codigo, nombre, categoria, precio, 
                stock, getFecha(), (activo ? "Sí" : "No"), valorInventario());
    }
    
}
