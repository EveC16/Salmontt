package cl.duoc.salmonttapp.model;

/**
 * REPRESENTA UN EMPLEADO Y EXTIENDE DE LA CLASE SUPER ENTIDAD, HEREDA SUS ATRIBUTOS "NOMBRE Y DIRECCIÓN"
 * TIENE COMO UNICO ATRIBUTO PROPIO "RUT"
 * IMPLEMENTA EL METODO MOSTRAR RESUMEN DE LA INTERFACE REGISTRABLE
 */

public class Empleado extends Entidad {

    protected String rut;

    public Empleado(String nombre, String direccion, String rut) {
        super(nombre, direccion);
        this.rut=rut;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("El Empleado esta mostrando un resumen con los datos: nombre, dirección y rut");
    }

    @Override
    public String toString() {
        return super.toString() + ", rut: " + rut;
    }
}
