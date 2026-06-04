package tienda;

import com.java.clases.*;

import archivos.ManejoArchivos;
import util.Utils;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Empresa implements IEmpresa, Serializable {
	 private static final long serialVersionUID = 1L;
    private String nombreEmpresa;
    private List<Cliente> clientes;
    private List<Cuenta> cuentas;

    public Empresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.clientes = new ArrayList<>();
        this.cuentas = new ArrayList<>();
    }

    @Override
    public void agregarCliente(Cliente cliente) throws IllegalArgumentException {
        if (buscarClientePorCedula(cliente.getCedula()) != null) {
            throw new IllegalArgumentException("Ya existe un cliente con cédula " + cliente.getCedula());
        }
        clientes.add(cliente);
    }

    @Override
    public Cliente buscarClientePorCedula(String cedula) {
        for (Cliente c : clientes) {
            if (c.getCedula().equals(cedula)) {
                return c;
            }
        }
        return null;
    }

    public CuentaPrepago agregarCuentaPrepago(String cedulaCliente, String numeroTelefono) throws Exception {
        Cliente cliente = buscarClientePorCedula(cedulaCliente);
        if (cliente == null) {
            throw new Exception("Cliente no encontrado con cédula: " + cedulaCliente);
        }
        int idNuevo = Utils.generarConsecutivoCuenta();
        CuentaPrepago cuenta = new CuentaPrepago(idNuevo, numeroTelefono, cliente, 5);
        cuentas.add(cuenta);
        return cuenta;
    }

    @Override
    public CuentaPostpago agregarCuentaPostpago(String cedulaCliente, String numeroTelefono) throws Exception {
        Cliente cliente = buscarClientePorCedula(cedulaCliente);
        if (cliente == null) {
            throw new Exception("Cliente no encontrado con cédula: " + cedulaCliente);
        }
        int idNuevo = Utils.generarConsecutivoCuenta();
        CuentaPostpago cuenta = new CuentaPostpago(idNuevo, numeroTelefono, cliente, 20000.0);
        cuentas.add(cuenta);
        return cuenta;
    }

    @Override
    public Cuenta buscarCuentaPorId(int idCuenta) {
        for (Cuenta c : cuentas) {
            if (c.getIdCuenta() == idCuenta) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void registrarLlamadaNacional(int idCuenta, LocalDate fecha, String telefonoDestinatario, int duracion) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null) {
            throw new Exception("Cuenta no encontrada con ID: " + idCuenta);
        }
        LlamadaNacional llamada = new LlamadaNacional(fecha, duracion, telefonoDestinatario);
        llamada.calcularValor();

        if (cuenta instanceof CuentaPrepago) {
           
            ((CuentaPrepago) cuenta).registrarLlamadaPrepago(llamada);
        } else if (cuenta instanceof CuentaPostpago) {
          
            llamada.setValor(0.0);
            ((CuentaPostpago) cuenta).registrarLlamadaPostpago(llamada);
        } else {
            throw new Exception("Tipo de cuenta no reconocido");
        }
    }

    @Override
    public void registrarLlamadaInternacional(int idCuenta, LocalDate fecha, String paisDestino, String indicativo, String telefonoDestino, int duracion) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null) {
            throw new Exception("Cuenta no encontrada con ID: " + idCuenta);
        }
        LlamadaInternacional llamada = new LlamadaInternacional(fecha, duracion, paisDestino, indicativo, telefonoDestino);
        llamada.calcularValor();

        if (cuenta instanceof CuentaPrepago) {
            ((CuentaPrepago) cuenta).registrarLlamadaPrepago(llamada);
        } else if (cuenta instanceof CuentaPostpago) {
            ((CuentaPostpago) cuenta).registrarLlamadaPostpago(llamada);
        } else {
            throw new Exception("Tipo de cuenta no reconocido");
        }
    }

    @Override
    public void registrarRecarga(int idCuenta, LocalDate fecha, double valor) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null) {
            throw new Exception("Cuenta no encontrada con ID: " + idCuenta);
        }
        if (!(cuenta instanceof CuentaPrepago)) {
            throw new Exception("Solo cuentas prepago pueden realizar recargas");
        }
        Recarga recarga = new Recarga(fecha, (long) valor);
        ((CuentaPrepago) cuenta).agregarRecarga(recarga);
    }

    @Override
    public double reportePagoPostpago(int idCuenta, int anio, int mes) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null || !(cuenta instanceof CuentaPostpago)) {
            throw new Exception("Cuenta postpago no encontrada con ID: " + idCuenta);
        }
        return cuenta.obtenerPagoCuenta(anio, mes);
    }

    @Override
    public double reportePagoPrepago(int idCuenta, int anio, int mes) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null || !(cuenta instanceof CuentaPrepago)) {
            throw new Exception("Cuenta prepago no encontrada con ID: " + idCuenta);
        }
        return cuenta.obtenerPagoCuenta(anio, mes);
    }

    public List<Llamada> obtenerLlamadasCuentaMes(int idCuenta, int anio, int mes) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null) {
            throw new Exception("Cuenta no encontrada con ID: " + idCuenta);
        }
        List<Llamada> resultado = new ArrayList<>();
        for (Llamada l : cuenta.getLlamadas()) {
            if (l.getFecha().getYear() == anio && l.getFecha().getMonthValue() == mes) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Recarga> obtenerRecargasCuentaMes(int idCuenta, int anio, int mes) throws Exception {
        Cuenta cuenta = buscarCuentaPorId(idCuenta);
        if (cuenta == null || !(cuenta instanceof CuentaPrepago)) {
            throw new Exception("Cuenta prepago no encontrada con ID: " + idCuenta);
        }
        List<Recarga> resultado = new ArrayList<>();
        for (Recarga r : ((CuentaPrepago) cuenta).getRecargas()) {
            if (r.getFecha().getYear() == anio && r.getFecha().getMonthValue() == mes) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    @Override
    public List<Cuenta> getTodasLasCuentas() {
        return cuentas;
    }

    @Override
    public List<Cliente> getTodosLosClientes() {
        return clientes;
    }

    @Override
    public void salvarSistema(String rutaArchivo) throws Exception {
        ManejoArchivos.salvarSistema(this, rutaArchivo);
    }

    @Override
    public void cargarSistema(String rutaArchivo) throws Exception {
        Empresa cargada = ManejoArchivos.cargarSistema(rutaArchivo);
       
        this.nombreEmpresa = cargada.nombreEmpresa;
        this.clientes = cargada.clientes;
        this.cuentas = cargada.cuentas;
        
        if (!cuentas.isEmpty()) {
            long maxId = cuentas.stream().mapToLong(Cuenta::getIdCuenta).max().orElse(0);
            if (Utils.CONSECUTIVO <= maxId) {
                Utils.CONSECUTIVO = (int) (maxId + 1);
            }
        }
    }

	@Override
	public List<Llamada> obtenerLlamadasCuentaMes(long l, int anio, int mes) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Recarga> obtenerRecargasCuentaMes(long l, int anio, int mes) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CuentaPrepago agregarCuentaPrepago(String cedulaCliente, String numeroTelefono) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
}
