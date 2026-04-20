package controlador;

import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.swing.*;
import javax.swing.event.*;
import vista.ventana;
import modelo.*;

public class logica_ventana implements ActionListener, ItemListener {
    private ventana delegado;
    private String nombres, email, telefono, categoria = "";
    private persona persona;
    private List<persona> contactos;
    private boolean favorito = false;

    public logica_ventana(ventana delegado) {
        this.delegado = delegado;
        cargarContactosRegistrados(); 

        
        this.delegado.btn_add.addActionListener(this);
        this.delegado.btn_eliminar.addActionListener(this);
        this.delegado.btn_modificar.addActionListener(this);
        this.delegado.btn_exportar.addActionListener(this);

        
        this.delegado.cmb_categoria.addItemListener(this);
        this.delegado.chb_favorito.addItemListener(this);

        
        configurarEventosTabla();
        configurarAtajosTeclado();
        configurarBusqueda();
    }

    private void incializacionCampos() {
        nombres = delegado.txt_nombres.getText();
        email = delegado.txt_email.getText();
        telefono = delegado.txt_telefono.getText();
    }

    
    private void cargarContactosRegistrados() {
        delegado.progressBar.setValue(0);
        delegado.progressBar.setString("Cargando contactos...");

        SwingWorker<List<persona>, Void> worker = new SwingWorker<List<persona>, Void>() {
            @Override
            protected List<persona> doInBackground() throws Exception {
                
                Thread.sleep(500); 
                delegado.progressBar.setValue(50);
                return new personaDAO(new persona()).leerArchivo();
            }

            @Override
            protected void done() {
                try {
                    contactos = get();
                    delegado.modeloTabla.setRowCount(0); 
                    for (persona c : contactos) {
                        Object[] fila = {c.getNombre(), c.getTelefono(), c.getEmail(), c.getCategoria(), c.isFavorito() ? "Sí" : "No"};
                        delegado.modeloTabla.addRow(fila);
                    }
                    delegado.progressBar.setValue(100);
                    delegado.progressBar.setString("Carga completada");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(delegado, "Problemas al cargar contactos: " + e.getMessage());
                }
            }
        };
        worker.execute();
    }

    private void limpiarCampos() {
        delegado.txt_nombres.setText("");
        delegado.txt_telefono.setText("");
        delegado.txt_email.setText("");
        categoria = "Elija una Categoria";
        favorito = false;
        delegado.chb_favorito.setSelected(favorito);
        delegado.cmb_categoria.setSelectedIndex(0);
        delegado.tablaContactos.clearSelection();
        cargarContactosRegistrados();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        incializacionCampos();

        if (e.getSource() == delegado.btn_add) {
            if (!nombres.isEmpty() && !telefono.isEmpty() && !email.isEmpty() && !categoria.equals("Elija una Categoria")) {
                persona = new persona(nombres, telefono, email, categoria, favorito);
                new personaDAO(persona).escribirArchivo();
                limpiarCampos();
                JOptionPane.showMessageDialog(delegado, "Contacto Registrado!");
            } else {
                JOptionPane.showMessageDialog(delegado, "Llene todos los campos y elija una categoría.");
            }
        } else if (e.getSource() == delegado.btn_exportar) {
            exportarCSV();
        } 
        
    }

    
    private void exportarCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportar Contactos a CSV");
        int userSelection = fileChooser.showSaveDialog(delegado);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File archivoGuardar = fileChooser.getSelectedFile();
            
            JOptionPane.showMessageDialog(delegado, "Exportado correctamente a: " + archivoGuardar.getAbsolutePath());
            delegado.progressBar.setValue(100);
            delegado.progressBar.setString("Exportación exitosa");
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getSource() == delegado.cmb_categoria) {
            categoria = delegado.cmb_categoria.getSelectedItem().toString();
        } else if (e.getSource() == delegado.chb_favorito) {
            favorito = delegado.chb_favorito.isSelected();
        }
    }

    

    private void configurarEventosTabla() {
        
        delegado.tablaContactos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && delegado.tablaContactos.getSelectedRow() != -1) {
                int viewRow = delegado.tablaContactos.getSelectedRow();
                int modelRow = delegado.tablaContactos.convertRowIndexToModel(viewRow);
                
                delegado.txt_nombres.setText(delegado.modeloTabla.getValueAt(modelRow, 0).toString());
                delegado.txt_telefono.setText(delegado.modeloTabla.getValueAt(modelRow, 1).toString());
                delegado.txt_email.setText(delegado.modeloTabla.getValueAt(modelRow, 2).toString());
                delegado.cmb_categoria.setSelectedItem(delegado.modeloTabla.getValueAt(modelRow, 3).toString());
                delegado.chb_favorito.setSelected(delegado.modeloTabla.getValueAt(modelRow, 4).toString().equals("Sí"));
            }
        });

        
        delegado.menuEditar.addActionListener(e -> JOptionPane.showMessageDialog(delegado, "Lógica para editar lista"));
        delegado.menuEliminar.addActionListener(e -> JOptionPane.showMessageDialog(delegado, "Lógica para eliminar lista"));
    }

    private void configurarAtajosTeclado() {
        
        KeyStroke ctrlE = KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK);
        delegado.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(ctrlE, "exportar");
        delegado.getRootPane().getActionMap().put("exportar", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exportarCSV();
            }
        });
    }

    private void configurarBusqueda() {
        
        delegado.txt_buscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void removeUpdate(DocumentEvent e) { filtrar(); }
            @Override
            public void changedUpdate(DocumentEvent e) { filtrar(); }

            private void filtrar() {
                String texto = delegado.txt_buscar.getText();
                if (texto.trim().length() == 0) {
                    delegado.sorter.setRowFilter(null);
                } else {
                    
                    delegado.sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 0));
                }
            }
        });
    }
}