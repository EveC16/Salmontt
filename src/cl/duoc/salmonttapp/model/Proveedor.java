package cl.duoc.salmonttapp.model;

/**
 * REPRESENTA UN PROVEEDOR Y EXTIENDE DE LA CLASE SUPER ENTIDAD, HEREDA SUS ATRIBUTOS "NOMBRE Y DIRECCIÓN"
 * TIENE COMO ATRIBUTO PROPIO "NUMERO CONTACTO"
 * IMPLEMENTA EL METODO MOSTRAR RESUMEN DE LA INTERFACE REGISTRABLE
 */

public class Proveedor extends Entidad{

    protected String numeroContacto;

    public Proveedor(String nombre, String direccion, String numeroContacto) {
        super(nombre, direccion);
        this.numeroContacto = numeroContacto; // NUMERO TELEFONICO
    }

    @Override
    public void mostrarResumen() {
        System.out.println("El Proveedor esta mostrando un resumen con los datos: nombre, dirección y numero de contacto");
    }

    @Override
    public String toString() {
        return super.toString() + ", telefono de contacto: " + numeroContacto;
    }
}
