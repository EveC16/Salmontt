package cl.duoc.salmonttapp.model;

/**
 * REPRESENTA UN CENTRO CULTIVO Y EXTIENDE DE LA CLASE SUPER ENTIDAD, HEREDA SUS ATRIBUTOS "NOMBRE Y DIRECCIÓN"
 * TIENE COMO UNICO ATRIBUTO PROPIO "ESPECIE"
 * IMPLEMENTA EL METODO MOSTRAR RESUMEN DE LA INTERFACE REGISTRABLE
 */

public class CentroCultivo extends Entidad{

    protected String especie;

    public CentroCultivo(String nombre, String direccion, String especie) {
        super(nombre, direccion);
        this.especie = especie;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("El Centro Cultivo esta mostrando un resumen con los datos: nombre, dirección y especie de salmon");
    }

    @Override
    public String toString() {
        return super.toString() + ", especie de salmon que produce: " + especie;
    }
}
