package comparar;

import com.java.clases.Recarga;

import java.util.Comparator;


public class ComparatorRecargaPorFecha implements Comparator<Recarga> {
    @Override
    public int compare(Recarga r1, Recarga r2) {
        return r1.getFecha().compareTo(r2.getFecha());
    }
}
