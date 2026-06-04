package consola;

import enumerados.Indicativo;
import com.java.clases.*;
import tienda.Empresa;
import tienda.IEmpresa;
import archivos.ManejoArchivos;
import util.Utils;
import enumerados.Indicativo;
import comparar.*;

import java.io.File;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


public class TestConsola {
    private static final Scanner SCANNER = new Scanner(System.in);
    private IEmpresa empresa;

    public TestConsola() {
        this.empresa = new Empresa("JaveMóvil");
    }

    public static void main(String[] args) {
        TestConsola consola = new TestConsola();
        consola.ejecutarMenu();
    }

    private void ejecutarMenu() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1:
                        cargarClientes();
                        break;
                    case 2:
                        agregarCuenta();
                        break;
                    case 3:
                        registrarLlamada();
                        break;
                    case 4:
                        agregarRecarga();
                        break;
                    case 5:
                        reportePostpagoMes();
                        break;
                    case 6:
                        reporteRecargasMes();
                        break;
                    case 7:
                        salvarSistema();
                        
                        break;
                    case 8:
                        cargarSistema();
                        break;
                    case 9:
                        crearClienteDesdeConsola();
                        break;   
                    case 0:
                        System.out.println("Saliendo del sistema. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
            System.out.println();
        } while (opcion != 0);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("===== BIENVENIDO A JAVEMOVIL!=====");
        System.out.println("1. Cargar clientes");
        System.out.println("2. Agregar cuenta de prepago o postpago");
        System.out.println("3. Registrar una llamada");
        System.out.println("4. Agregar una recarga");
        System.out.println("5. Reporte de facturación postpago a fin de mes");
        System.out.println("6. Reporte de recargas a fin de mes");
        System.out.println("7. Guardar sistema (serializado)");
        System.out.println("8. Cargar sistema (serializado)");
        System.out.println("9. Crear cliente");
        System.out.println("0. Salir");
    }

  
    private void cargarClientes() {
        System.out.println("---- Cargar clientes desde archivo 'clientes.txt' ----");
        try {
            ManejoArchivos.cargarClientesDesdeTexto((Empresa) empresa, "clientes.txt");
            System.out.println("Clientes cargados correctamente desde 'clientes.txt'.");
        } catch (Exception e) {
            System.err.println("No se pudo cargar 'clientes.txt': " + e.getMessage());
        }
    }

    private void agregarCuenta() {
        System.out.println("---- Agregar cuenta ----");
        System.out.println("1. Cuenta Prepago");
        System.out.println("2. Cuenta Postpago");
        int tipo = leerEntero("Seleccione tipo de cuenta: ");
        System.out.print("Ingrese cédula del cliente: ");
        String cedula = SCANNER.nextLine().trim();
        System.out.print("Ingrese número de teléfono: ");
        String telefono = SCANNER.nextLine().trim();
        try {
            if (tipo == 1) {
                CuentaPrepago cp = empresa.agregarCuentaPrepago(cedula, telefono);
                System.out.println("Cuenta Prepago creada con ID: " + cp.getIdCuenta());
            } else if (tipo == 2) {
                CuentaPostpago cp = empresa.agregarCuentaPostpago(cedula, telefono);
                System.out.println("Cuenta Postpago creada con ID: " + cp.getIdCuenta());
            } else {
                System.out.println("Tipo de cuenta inválido.");
            }
        } catch (Exception e) {
            System.err.println("Error al crear cuenta: " + e.getMessage());
        }
    }

    private void registrarLlamada() {
        System.out.println("---- Registrar llamada ----");
        int idCuenta = leerEntero("Ingrese ID de la cuenta: ");
        System.out.println("1. Llamada Nacional");
        System.out.println("2. Llamada Internacional");
        int tipo = leerEntero("Seleccione tipo de llamada: ");
        try {
            if (tipo == 1) {
                LocalDate fecha = leerFecha("Ingrese fecha de la llamada (yyyy-M-d): ");
                System.out.print("Ingrese teléfono destinatario (solo número): ");
                String destino = SCANNER.nextLine().trim();
                int duracion = leerEntero("Ingrese duración en minutos: ");
                empresa.registrarLlamadaNacional(idCuenta, fecha, destino, duracion);
                System.out.println("Llamada nacional registrada exitosamente.");
            } else if (tipo == 2) {
                LocalDate fecha = leerFecha("Ingrese fecha de la llamada (yyyy-M-d): ");
                System.out.println("País destino (escriba exactamente como en Indicativo): ");
                for (Indicativo ind : Indicativo.values()) {
                    System.out.print(ind.name() + "(" + ind.getCodigo() + ")  ");
                }
                System.out.println();
                String pais = SCANNER.nextLine().trim();
                Indicativo indic = null;
                try {
                    indic = Indicativo.valueOf(pais);
                } catch (IllegalArgumentException e) {
                    throw new Exception("Indicativo de país inválido.");
                }
                System.out.print("Ingrese número destinatario (sin indicativo): ");
                String numDest = SCANNER.nextLine().trim();
                int duracion = leerEntero("Ingrese duración en minutos: ");
                empresa.registrarLlamadaInternacional(idCuenta, fecha, pais, indic.getCodigo(), numDest, duracion);
                System.out.println("Llamada internacional registrada exitosamente.");
            } else {
                System.out.println("Tipo de llamada inválido.");
            }
        } catch (Exception e) {
            System.err.println("Error al registrar llamada: " + e.getMessage());
        }
    }

    private void agregarRecarga() {
        System.out.println("---- Agregar recarga ----");
        int idCuenta = leerEntero("Ingrese ID de la cuenta (prepago): ");
        try {
            LocalDate fecha = leerFecha("Ingrese fecha de la recarga (yyyy-M-d): ");
            double valor = leerDouble("Ingrese valor de la recarga: ");
            empresa.registrarRecarga(idCuenta, fecha, valor);
            System.out.println("Recarga registrada exitosamente.");
        } catch (Exception e) {
            System.err.println("Error al registrar recarga: " + e.getMessage());
        }
    }

    private void reportePostpagoMes() throws Exception {
        System.out.println("---- Reporte de facturación Postpago a fin de mes ----");
        int anio = leerEntero("Ingrese año (ej. 2025): ");
        int mes = leerEntero("Ingrese mes (1-12): ");
        System.out.print("Ingrese cédula del cliente: ");
        String cedula = SCANNER.nextLine().trim();
        Cliente cliente = ((Empresa) empresa).buscarClientePorCedula(cedula);
        if (cliente == null) {
            System.err.println("Cliente no encontrado.");
            return;
        }
       
        List<Cuenta> cuentasCliente = empresa.getTodasLasCuentas().stream()
                .filter(c -> c.getCliente().getCedula().equals(cedula) && c instanceof CuentaPostpago)
                .collect(Collectors.toList());
        if (cuentasCliente.isEmpty()) {
            System.out.println("El cliente no tiene cuentas postpago.");
            return;
        }
        for (Cuenta c : cuentasCliente) {
            System.out.println("---- Cuenta Postpago ID: " + c.getIdCuenta() + " ----");
            double pagoTotal = c.obtenerPagoCuenta(anio, mes);
            System.out.println("Cargo fijo: " + ((CuentaPostpago) c).getCargoFijo());
            List<Llamada> llamadasMes = empresa.obtenerLlamadasCuentaMes(c.getIdCuenta(), anio, mes);
            llamadasMes.sort(new comparar.ComparatorLlamadaPorFecha());
            System.out.println("Detalle de llamadas realizadas:");
            for (Llamada l : llamadasMes) {
                String destino = l.getTelefonoDestinatario();
                if (l instanceof LlamadaInternacional) {
                    destino = "(" + ((LlamadaInternacional) l).getIndicativo() + ")" + destino.substring(l.getIndicativo().length() + 1);
                }
                System.out.println("Fecha: " + l.getFecha() + " - Destino: " + destino + " - Duración: " + l.getDuracion() + " min - Valor: " + l.getValor());
            }
            System.out.println("Total a pagar por esta cuenta: " + pagoTotal);
            System.out.println();
        }
    }

    private void reporteRecargasMes() throws Exception {
        System.out.println("---- Reporte de Recargas a fin de mes ----");
        int anio = leerEntero("Ingrese año (ej. 2025): ");
        int mes = leerEntero("Ingrese mes (1-12): ");

        
        List<Cliente> clientesConPrepago = empresa.getTodosLosClientes().stream()
                .filter(cli -> empresa.getTodasLasCuentas().stream()
                        .anyMatch(c -> c.getCliente().getCedula().equals(cli.getCedula()) && c instanceof CuentaPrepago))
                .sorted(new comparar.ComparatorClientePorCedula())
                .collect(Collectors.toList());

        if (clientesConPrepago.isEmpty()) {
            System.out.println("No hay clientes con cuentas prepago.");
            return;
        }

        double totalRecargasTodos = 0.0;
        int totalDuracionTodos = 0;

        for (Cliente cli : clientesConPrepago) {
            System.out.println("Cliente: " + cli.getNombre() + " - Cédula: " + cli.getCedula() + " - Dirección: " + cli.getDireccion());
          
            List<Cuenta> cuentasPrepago = empresa.getTodasLasCuentas().stream()
                    .filter(c -> c.getCliente().getCedula().equals(cli.getCedula()) && c instanceof CuentaPrepago)
                    .collect(Collectors.toList());

            double totalRecargasCliente = 0.0;
            int totalDuracionCliente = 0;

            for (Cuenta c : cuentasPrepago) {
                System.out.println("  Cuenta Prepago ID: " + c.getIdCuenta() + " - Número: " + c.getNumeroTelefono());
                
                List<Recarga> recargasMes = empresa.obtenerRecargasCuentaMes(c.getIdCuenta(), anio, mes);
                recargasMes.sort(new comparar.ComparatorRecargaPorFecha());
                double sumaRecargas = 0.0;
                for (Recarga r : recargasMes) {
                    System.out.println("    Recarga - Fecha: " + r.getFecha() + " - Valor: " + r.getValor());
                    sumaRecargas += r.getValor();
                }
                
                List<Llamada> llamadasMes = empresa.obtenerLlamadasCuentaMes(c.getIdCuenta(), anio, mes);
                llamadasMes.sort(new comparar.ComparatorLlamadaPorFecha());
                int duracionC = 0;
                for (Llamada l : llamadasMes) {
                    System.out.println("    Llamada - Fecha: " + l.getFecha() + " - Destino: " + l.getTelefonoDestinatario() + " - Duración: " + l.getDuracion() + " min - Valor: " + l.getValor());
                    duracionC += l.getDuracion();
                }
                System.out.println("    Total recargas esta cuenta: " + sumaRecargas);
                System.out.println("    Total duración llamadas esta cuenta: " + duracionC + " min");
                totalRecargasCliente += sumaRecargas;
                totalDuracionCliente += duracionC;
            }
            System.out.println("  Total recargas cliente: " + totalRecargasCliente);
            System.out.println("  Total duración llamadas cliente: " + totalDuracionCliente + " min");
            System.out.println();

            totalRecargasTodos += totalRecargasCliente;
            totalDuracionTodos += totalDuracionCliente;
        }
        System.out.println("==== Totales Generales Mes " + mes + "/" + anio + " ====");
        System.out.println("Total recargas todos los clientes: " + totalRecargasTodos);
        System.out.println("Total duración llamadas todos los clientes: " + totalDuracionTodos + " min");
    }

    private void salvarSistema() {
        System.out.println("---- Guardar sistema  ----");
        System.out.print("Ingrese nombre del archivo (nombre.dat): ");
        String nombreArchivo = SCANNER.nextLine().trim();
        System.out.println("Archivo se guardará en: " + new File(nombreArchivo).getAbsolutePath());
        try {
            empresa.salvarSistema(nombreArchivo);
            System.out.println("Sistema guardado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al guardar sistema: " + e.getMessage());
        }
    }

    private void cargarSistema() {
        System.out.println("---- Cargar sistema  ----");
        System.out.print("Ingrese nombre del archivo (nombre.dat): ");
        String ruta = SCANNER.nextLine().trim();
        try {
            empresa.cargarSistema(ruta);
            System.out.println("Sistema cargado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al cargar sistema: " + e.getMessage());
        }
    }

    

    private int leerEntero(String mensaje) {
        int valor = -1;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(SCANNER.nextLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.err.println("Por favor ingrese un número entero válido.");
            }
        } while (!valido);
        return valor;
    }

    private double leerDouble(String mensaje) {
        double valor = -1;
        boolean valido = false;
        do {
            try {
                System.out.print(mensaje);
                valor = Double.parseDouble(SCANNER.nextLine().trim());
                valido = true;
            } catch (NumberFormatException e) {
                System.err.println("Por favor ingrese un número válido.");
            }
        } while (!valido);
        return valor;
    }

    private LocalDate leerFecha(String mensaje) throws Exception {
        System.out.print(mensaje);
        String fechaStr = SCANNER.nextLine().trim();
        try {
            return Utils.convertirStringAFecha(fechaStr);
        } catch (Exception e) {
            throw new Exception("Formato de fecha inválido. Use YYYY-MM-DD.");
        }
    }
    private void crearClienteDesdeConsola() {
        System.out.println("---- Crear nuevo cliente ----");
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = SCANNER.nextLine().trim();

        System.out.print("Ingrese cédula: ");
        String cedula = SCANNER.nextLine().trim();

        System.out.print("Ingrese dirección: ");
        String direccion = SCANNER.nextLine().trim();

        Cliente nuevo = new Cliente(nombre, cedula, direccion);

        try {
            empresa.agregarCliente(nuevo); 
            ManejoArchivos.agregarClienteAlArchivo("clientes.txt", nuevo); //
            System.out.println("Cliente agregado correctamente y guardado en clientes.txt");
        } catch (Exception e) {
            System.err.println("Error al agregar cliente: " + e.getMessage());
        }
    }
}