package resolLopez;
import java.time.LocalDate;


import java.time.LocalDate;

public class Celular implements PrecioFinal {
    private String nombre;
    private double precioBase;
    private int garantia; 
    private double porcExt; 
    private LocalDate fechaLanzamiento;

    public Celular(String nombre, double precioBase, int garantia, double porcExt, LocalDate fechaLanzamiento) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.garantia = garantia;
        this.porcExt = porcExt;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getGarantia() { return garantia; }
    public double getPorcExt() { return porcExt; }
    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }

    @Override
    public double calcularPrecioFinal(String metodo, int cuotas, boolean garantiaExtendida) throws CuotasInvalidasException {
        double subtotal = precioBase;

        
        if (garantiaExtendida) {
            subtotal += precioBase * (porcExt / 100);
        }

        
        if (metodo.equalsIgnoreCase("efectivo")) {
            subtotal -= subtotal * 0.30; // 30% descuento
        } else if (metodo.equalsIgnoreCase("cuotas")) {
            if (cuotas < 1 || cuotas > 12) {
                throw new CuotasInvalidasException("Cantidad de cuotas inválida: " + cuotas);
            }
            subtotal += subtotal * (0.10 * cuotas); // 10% por cuota
        }

        return subtotal;
    }

    @Override
    public String toString() {
        return nombre + "  Precio Base: " + precioBase + "  Garantía: " + garantia + " meses  Lanzamiento: " + fechaLanzamiento;
    }
}


