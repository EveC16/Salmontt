package cl.duoc.salmonttapp.model;

/**
 * REPRESENTA UN EQUIPO DE TRANSPORTE Y EXTIENDE DE LA CLASE SUPER ENTIDAD, HEREDA SUS ATRIBUTOS "NOMBRE Y DIRECCIÓN"
 * TIENE COMO UNICO ATRIBUTO PROPIO "TIEMPO ENTREGA"
 * IMPLEMENTA EL METODO MOSTRAR RESUMEN DE LA INTERFACE REGISTRABLE
 */

public class EquipoTransporte extends Entidad {

    protected String tiempoEntrega; // TIEMPO DE ENTREGA DE LA MERCADERIA

    public EquipoTransporte(String nombre, String direccion, String tiempoEntrega) {
        super(nombre, direccion);
        this.tiempoEntrega = tiempoEntrega;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("El Equipo de Transporte esta mostrando un resumen con los datos: nombre, dirección y " +
                "tiempo maximo de entrega de la carga");
    }

    @Override
    public String toString() {
        return super.toString() + ", la carga llega a su destino maximo en: " + tiempoEntrega;
    }
}
