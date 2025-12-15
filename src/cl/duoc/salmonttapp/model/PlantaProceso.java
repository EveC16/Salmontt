package cl.duoc.salmonttapp.model;

/**
 * REPRESENTA UNA PLANTA PROCESO Y EXTIENDE DE LA CLASE SUPER ENTIDAD, HEREDA SUS ATRIBUTOS "NOMBRE Y DIRECCIÓN"
 * TIENE COMO UNICO ATRIBUTO PROPIO "TONELADAS PRODUCCIÓN"
 * IMPLEMENTA EL METODO MOSTRAR RESUMEN DE LA INTERFACE REGISTRABLE
 */

public class PlantaProceso extends Entidad{

    protected String toneladasProduccion;

    public PlantaProceso(String nombre, String direccion, String toneladasProduccion) {
        super(nombre, direccion);
        this.toneladasProduccion = toneladasProduccion;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("La Planta Proceso esta mostrando un resumen con los datos: nombre, dirección y toneladas de " +
                "producción");
    }

    @Override
    public String toString() {
        return super.toString() + ", toneladas de producción: " + toneladasProduccion;
    }
}
