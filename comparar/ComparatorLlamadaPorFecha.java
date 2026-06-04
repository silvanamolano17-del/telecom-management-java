package comparar;

import com.java.clases.Llamada;

import java.util.Comparator;


public class ComparatorLlamadaPorFecha implements Comparator<Llamada> {
    @Override
    public int compare(Llamada l1, Llamada l2) {
        return l1.getFecha().compareTo(l2.getFecha());
    }
}
