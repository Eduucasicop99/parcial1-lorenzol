package resolLopez;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Iterator;

public class Ejercicio1 {
    public static void ejecutar() {
        ArrayList<Celular> catalogo = new ArrayList<>();

        
        catalogo.add(new GamaAlta("Iphone Pro 17", 1500000.0, LocalDate.of(2025, 9, 15)));
        catalogo.add(new GamaMedia("Xiaomi Redmi Note 12", 710000.0, LocalDate.of(2023, 9, 15)));
        catalogo.add(new GamaBaja("Motorola g42", 214000.0, LocalDate.of(2021, 9, 15)));

        
        for (Celular cel : catalogo) {
        

            try {
                double precioEfectivo = cel.calcularPrecioFinal("efectivo", 0 ,true);
                System.out.println("pago en efectivo con garantía extendida: " + precioEfectivo);

                double precioCuotas = cel.calcularPrecioFinal("cuotas", 6, false);
                System.out.println("pago en 6 cuotas sin garantía extendida: " + precioCuotas);

               
                double precioError = cel.calcularPrecioFinal("cuotas", 0, false);
                System.out.println("pago en 0 cuotas: " + precioError);
            }catch (CuotasInvalidasException e) {
                System.out.println("error: " + e.getMessage());
            }
        }

      
        Iterator<Celular> it = catalogo.iterator();
        while (it.hasNext()) {
            Celular cel = it.next();
            Period antiguedad = Period.between(cel.getFechaLanzamiento(), LocalDate.now());
            if (antiguedad.getYears() > 2) {
                it.remove();
            }
        }

        
        System.out.println("\ncatálogo depurado (menos de 2 años):");
        for (Celular cel : catalogo) {
            System.out.println(cel);
        }
    }
}




