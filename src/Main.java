import Dominio.Clientes;
import Dominio.Facturas;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Clientes cliente = new Clientes();

        cliente.setNombre("Manolo");
        cliente.setApellidos();
        cliente.setDireccion();
        cliente.setNIF();
        cliente.setLocalidade();
        cliente.setProvincia();
        cliente.setTelefono();
        cliente.setEmail();

        Facturas facturas = new Facturas();

        facturas.setId();
        facturas.setIdCliente();
        facturas.setNumFactura();
        facturas.setFecha();
        facturas.setConcepto();
        facturas.setImporte();

    }
}