package resolLopez;

import java.time.LocalDate;

public class GamaAlta extends Celular {
    private static final double porcentajeExt = 20.0;

    public GamaAlta(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, 24, porcentajeExt, fechaLanzamiento);
    }
}


