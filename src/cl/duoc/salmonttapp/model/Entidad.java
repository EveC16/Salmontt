package cl.duoc.salmonttapp.model;

/**
 *  REPRESENTA UNA ENTIDAD CON ATRIBUTOS COMUNES "NOMBRE" Y "DIRECCIÓN"
 *  TIENE UNA RELACION DE HERENCIA CON LAS CLASES "CENTRO CULTIVO" "EMPLEADO" "EQUIPO TRANSPORTE"
 *  "PLANTA PROCESO" Y "PROVEEDOR"
 *  INMENTA UNA INTERFAZ REGISTRABLE
 */

public abstract class Entidad implements Registrable{

    protected String nombre;
    protected String direccion;

    public Entidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getdireccion() {
        return direccion;
    }

    @Override
    public String toString() {
        return "Entidad: " + nombre + ", direccion: " + direccion;
    }
}
