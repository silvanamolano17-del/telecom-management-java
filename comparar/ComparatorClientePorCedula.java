package comparar;

import com.java.clases.Cliente;

import java.util.Comparator;


public class ComparatorClientePorCedula implements Comparator<Cliente> {
    @Override
    public int compare(Cliente c1, Cliente c2) {
        return c1.getCedula().compareTo(c2.getCedula());
    }
}
