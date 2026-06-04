package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class Utils {
    public static int CONSECUTIVO = 1; 
    public static final double TARIFA_NACIONAL = 100.0; 
    public static final double RECARGO_INTERNACIONAL = 0.20; 

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-M-d");

    
    public static LocalDate convertirStringAFecha(String fechaStr) throws DateTimeParseException {
        return LocalDate.parse(fechaStr, FORMATO_FECHA);
    }

   
    public static String convertirFechaAString(LocalDate fecha) {
        return fecha.format(FORMATO_FECHA);
    }

    
    public static int generarConsecutivoCuenta() {
        return CONSECUTIVO++;
    }
}