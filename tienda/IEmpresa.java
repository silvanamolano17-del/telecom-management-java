package tienda;

import com.java.clases.*;


import java.time.LocalDate;
import java.util.List;


public interface IEmpresa {
   
    void agregarCliente(Cliente cliente) throws IllegalArgumentException;
    Cliente buscarClientePorCedula(String cedula);

    
    CuentaPrepago agregarCuentaPrepago(String cedulaCliente, String numeroTelefono) throws Exception;
    CuentaPostpago agregarCuentaPostpago(String cedulaCliente, String numeroTelefono) throws Exception;
    Cuenta buscarCuentaPorId(int idCuenta);

   
    void registrarLlamadaNacional(int idCuenta, LocalDate fecha, String telefonoDestinatario, int duracion) throws Exception;
    void registrarLlamadaInternacional(int idCuenta, LocalDate fecha, String paisDestino, String indicativo, String telefonoDestino, int duracion) throws Exception;

  
    void registrarRecarga(int idCuenta, LocalDate fecha, double valor) throws Exception;

    
    double reportePagoPostpago(int idCuenta, int anio, int mes) throws Exception;
    double reportePagoPrepago(int idCuenta, int anio, int mes) throws Exception;

    List<Llamada> obtenerLlamadasCuentaMes(long l, int anio, int mes) throws Exception;
    List<Recarga> obtenerRecargasCuentaMes(long l, int anio, int mes) throws Exception;

   
    List<Cuenta> getTodasLasCuentas();
    List<Cliente> getTodosLosClientes();

   
    void salvarSistema(String rutaArchivo) throws Exception;
    void cargarSistema(String rutaArchivo) throws Exception;
}
