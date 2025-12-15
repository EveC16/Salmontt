package cl.duoc.salmonttapp.data;

/**
 * RESPONSABLE DE GESIONAR LA COLECCIÓN DE ENTIDADES - AGREGARLAS, LISTARLAS Y CONTARLAS PARA EL CASO DE "EMPLEADO"
 */

import cl.duoc.salmonttapp.model.Empleado;
import cl.duoc.salmonttapp.model.Registrable;

import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> listaEntidades;

    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        this.listaEntidades.add(entidad);
        entidad.mostrarResumen();
    }

    public String listarEntidades() {
        String entidadAgregada = "";
        for (Registrable entidad : listaEntidades) {
            entidadAgregada += entidad.toString() + "\n";
        }
        return entidadAgregada;
    }

    public int contarEmpleado(){
        int contador = 0;
        for (Registrable entidad : listaEntidades) {
            if (entidad instanceof Empleado){
                contador++;
            }
        }
        return contador;
        }
}
