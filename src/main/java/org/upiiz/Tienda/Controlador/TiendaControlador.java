package org.upiiz.Tienda.Controlador;

import org.upiiz.Tienda.Vista.TiendaVista;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class TiendaControlador {private TiendaVista vista;
    private final String BASE_URL = "https://practica-ii-aipg.onrender.com/tiendas";

    public TiendaControlador(TiendaVista vista) {
        this.vista = vista;

        this.vista.btnGuardar.addActionListener(e -> guardarTienda()); // POST
        this.vista.btnMostrar.addActionListener(e -> listarTiendas()); // GET
        this.vista.btnActualizar.addActionListener(e -> actualizarTienda()); // PUT
        this.vista.btnEliminar.addActionListener(e -> eliminarTienda()); // DELETE
    }

    // GET
    private void listarTiendas() {
        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            if (conn.getResponseCode() == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();

                // Limpiar tabla
                vista.modeloTabla.setRowCount(0);

                String json = content.toString().replace("[", "").replace("]", "").replace("},{", "}|{");
                if (!json.isEmpty()) {
                    String[] objetos = json.split("\\|");
                    for (String obj : objetos) {
                        String id = extraerValor(obj, "id");
                        String nombre = extraerValor(obj, "nombre");
                        String direccion = extraerValor(obj, "direccion");
                        String telefono = extraerValor(obj, "telefono");
                        String ciudad = extraerValor(obj, "ciudad");
                        vista.modeloTabla.addRow(new Object[]{id, nombre, direccion, telefono, ciudad});
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al conectar: " + e.getMessage());
        }
    }

    // POST
    private void guardarTienda() {
        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);


            String jsonInputString = String.format(
                    "{\"nombre\": \"%s\", \"direccion\": \"%s\", \"telefono\": \"%s\", \"ciudad\": \"%s\"}",
                    vista.txtNombre.getText(), vista.txtDireccion.getText(),
                    vista.txtTelefono.getText(), vista.txtCiudad.getText()
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() == 201) {
                JOptionPane.showMessageDialog(vista, "Tienda registrada!");
                limpiarCampos();
                listarTiendas();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // PUT
    private void actualizarTienda() {
        String id = vista.txtId.getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el ID de la tienda a actualizar");
            return;
        }

        try {
            URL url = new URL(BASE_URL + "/" + id);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonUpdate = String.format(
                    "{\"nombre\": \"%s\", \"direccion\": \"%s\", \"telefono\": \"%s\", \"ciudad\": \"%s\"}",
                    vista.txtNombre.getText(), vista.txtDireccion.getText(),
                    vista.txtTelefono.getText(), vista.txtCiudad.getText()
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonUpdate.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            if (conn.getResponseCode() == 200) {
                JOptionPane.showMessageDialog(vista, "Tienda " + id + " actualizada");
                listarTiendas();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELET
    private void eliminarTienda() {
        String id = vista.txtId.getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingresa el ID para eliminar");
            return;
        }

        try {
            URL url = new URL(BASE_URL + "/" + id);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");

            if (conn.getResponseCode() == 200) {
                JOptionPane.showMessageDialog(vista, "Tienda eliminada correctamente ");
                listarTiendas();
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo eliminar la tienda (ID no encontrado)");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Métodos auxiliares
    private void limpiarCampos() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtDireccion.setText("");
        vista.txtTelefono.setText("");
        vista.txtCiudad.setText("");
    }

    private String extraerValor(String json, String clave) {
        try {
            String temp = json.split("\"" + clave + "\":")[1].split(",")[0].replace("\"", "").replace("}", "");
            return temp.trim();
        } catch (Exception e) {
            return "";
        }
    }
}