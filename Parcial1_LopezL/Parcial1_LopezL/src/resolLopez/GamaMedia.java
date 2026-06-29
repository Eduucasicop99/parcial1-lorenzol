package resolLopez;
import java.time.LocalDate;

public class GamaMedia extends Celular {
    private static final double porcentajeExt = 12.0;

    public GamaMedia(String nombre, double precioBase, LocalDate fechaLanzamiento) {
        super(nombre, precioBase, 24, porcentajeExt, fechaLanzamiento);
    }
}

