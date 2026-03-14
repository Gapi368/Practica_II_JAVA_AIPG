package org.upiiz.Tienda.Vista;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class TiendaVista extends JFrame {
    public JTextField txtId, txtNombre, txtDireccion, txtTelefono, txtCiudad;
    public JButton btnGuardar, btnActualizar, btnEliminar, btnMostrar;
    public JTable tablaTiendas;
    public DefaultTableModel modeloTabla;
    Font poppins, arbutus;

    public TiendaVista() {
        cargarFuentes();
        setTitle("Gestión de Tiendas");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(253, 251, 242));
        setLayout(new BorderLayout(10, 10));

        // Panel de Formulario
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        panelForm.setFont(arbutus);
        panelForm.setBackground(new Color(217, 204, 227));

        TitledBorder tituloPanel = BorderFactory.createTitledBorder("Datos de la Tienda");
        tituloPanel.setTitleFont(arbutus);
        panelForm.setBorder(tituloPanel);



        txtId = new JTextField();
        txtNombre = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();
        txtCiudad = new JTextField();

        txtId.setFont(poppins);
        txtNombre.setFont(poppins);
        txtDireccion.setFont(poppins);
        txtTelefono.setFont(poppins);
        txtCiudad.setFont(poppins);

        panelForm.setFont(poppins);
        panelForm.add(new JLabel("ID:")); panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:")); panelForm.add(txtNombre);
        panelForm.add(new JLabel("Dirección:")); panelForm.add(txtDireccion);
        panelForm.add(new JLabel("Teléfono:")); panelForm.add(txtTelefono);
        panelForm.add(new JLabel("Ciudad:")); panelForm.add(txtCiudad);



        //Botones
        btnGuardar = crearBoton("Guardar");
        btnActualizar = crearBoton("Actualizar");
        btnEliminar = crearBoton("Eliminar");
        btnMostrar = crearBoton("Mostrar Todo");

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(253, 251, 242));
        panelBotones.add(btnGuardar); panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar); panelBotones.add(btnMostrar);

        // Tabla
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Dirección", "Teléfono", "Ciudad"}, 0);
        tablaTiendas = new JTable(modeloTabla);
        tablaTiendas.setFont(poppins);
        tablaTiendas.getTableHeader().setFont(arbutus);
        JScrollPane scrollPane = new JScrollPane(tablaTiendas);

        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarFuentes() {
        try {
            poppins = Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/Poppins-Regular.ttf")).deriveFont(14f);
            arbutus = Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/ArbutusSlab-Regular.ttf")).deriveFont(18f);
        } catch (Exception e) {
            System.out.println("No se pudieron cargar las fuentes");
            poppins = new Font("Sans-Serif", Font.PLAIN, 18);
            arbutus = new Font("Arial", Font.BOLD, 14);

        }
    }


    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(107, 79, 129));
        btn.setForeground(Color.WHITE);
        btn.setFont(arbutus);
        return btn;
    }
}
