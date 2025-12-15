package cl.duoc.salmonttapp.ui;

/**
 * REPRESENTA UNA VENTANA CON SUS COMPONENTES Y ES RESPONSABLE DE CONTROLARLA Y PRESENTAR LA INFORMACIÓN QUE CONTIENE
 */

import cl.duoc.salmonttapp.data.GestorEntidades;
import cl.duoc.salmonttapp.model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private JTextField txtNombre, txtDireccion, txtdatoExtra;
    private JComboBox<String> tipoEntidad;
    private JTextArea textArea;
    private JButton botonIngresar;

    private GestorEntidades gestorEntidades;

    public VentanaPrincipal() {

        gestorEntidades = new GestorEntidades();
        setTitle("SALMONTTAPP");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        inicializarComponentes();
    }

    private void inicializarComponentes(){
        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(20, 20, 80, 25);
        add(lblNombre);

        JLabel lblDireccion = new JLabel("Dirección");
        lblDireccion.setBounds(20, 60, 80, 25);
        add(lblDireccion);

        JLabel lbltipoEntidad = new JLabel("Tipo de Entidad");
        lbltipoEntidad.setBounds(290, 20, 100, 25);
        add(lbltipoEntidad);

        JLabel lblNota = new JLabel("Observación");
        lblNota.setBounds(290, 60, 80, 25);
        add(lblNota);

        JLabel lblleyendaNota = new JLabel("Leyenda Observación: Si selecciona un Empleado ingre el rut, para " +
                "Centro Cultivo la");
        lblleyendaNota.setBounds(20, 80, 500, 25);
        add(lblleyendaNota);

        JLabel lblleyendaNotaII = new JLabel("especie de salmon, Planta Proceso las toneladas de producción," +
                " Equipo de");
        lblleyendaNotaII.setBounds(20, 100, 500, 25);
        add(lblleyendaNotaII);

        JLabel lblleyendaNotaIII = new JLabel("Transporte el tiempo de entrega de mercaderia y Proveedor " +
                "un numero de contacto.");
        lblleyendaNotaIII.setBounds(20, 120, 500, 25);
        add(lblleyendaNotaIII);

        txtNombre = new JTextField();
        txtNombre.setBounds(80, 20, 120, 25);
        add(txtNombre);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(80, 60, 120, 25);
        add(txtDireccion);

        String[]tipo = {"Empleado", "Centro Cultivo", "Planta Proceso", "Equipo de Transporte", "Proveedor"};
        tipoEntidad = new JComboBox<>(tipo);
        tipoEntidad.setBounds(390, 20, 160, 25);
        add(tipoEntidad);

        txtdatoExtra = new JTextField();
        txtdatoExtra.setBounds(390, 60, 160, 25);
        add(txtdatoExtra);

        botonIngresar= new JButton("Ingresar a la Unidad de Entidades");
        botonIngresar.setBounds(175,150,300,30);
        add(botonIngresar);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setBounds(20,200,600,230);
        add(scroll);

        botonIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarEntidad();
            }
        });
    }

    private void guardarEntidad(){
        try{
            String nombre = txtNombre.getText();
            String direccion = txtDireccion.getText();
            String tipo = (String) tipoEntidad.getSelectedItem();
            String datoExtra = txtdatoExtra.getText();

            Registrable nuevaEntidad;

            if(tipo.equals("Empleado")){
                nuevaEntidad = new Empleado(nombre, direccion, datoExtra);
            } else if (tipo.equals("Centro Cultivo")){
                nuevaEntidad = new CentroCultivo(nombre, direccion, datoExtra);
            } else if (tipo.equals("Planta Proceso")){
                nuevaEntidad = new PlantaProceso(nombre, direccion, datoExtra);
            } else if (tipo.equals("Equipo de Transporte")) {
                nuevaEntidad = new EquipoTransporte(nombre, direccion, datoExtra);
            } else {
                nuevaEntidad = new Proveedor(nombre, direccion, datoExtra);
            }

                gestorEntidades.agregarEntidad(nuevaEntidad);

            limpiarVentana();

            txtNombre.setText("");
            txtDireccion.setText("");
            txtdatoExtra.setText("");

            JOptionPane.showMessageDialog(this, "Entidad registrada exitosamente");

        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "El dato ingresado es incorrecto", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarVentana(){
        String listado = gestorEntidades.listarEntidades();
        int cantidadEmpleados = gestorEntidades.contarEmpleado();

        textArea.setText("==========ENTIDADES REGISTRADAS==========");
        textArea.append("  --> Total de empleados registrados: " + cantidadEmpleados + "\n\n");
        textArea.append(listado);
    }
}