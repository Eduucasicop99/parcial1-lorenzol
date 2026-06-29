package resolLopez;

import java.time.LocalDate;

public class GamaBaja extends Celular {
    private static final double porcentajeExt = 8.0;

    public GamaBaja(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, 24, porcentajeExt, fechaLanzamiento);
    }
}
