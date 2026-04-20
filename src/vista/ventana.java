package vista;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import controlador.logica_ventana;

public class ventana extends JFrame {

    public JPanel contentPane;
    public JTextField txt_nombres, txt_telefono, txt_email, txt_buscar;
    public JCheckBox chb_favorito;
    public JComboBox<String> cmb_categoria;
    public JButton btn_add, btn_modificar, btn_eliminar, btn_exportar;
    
    
    public JTabbedPane tabbedPane;
    public JTable tablaContactos;
    public DefaultTableModel modeloTabla;
    public TableRowSorter<DefaultTableModel> sorter;
    public JProgressBar progressBar;
    public JPopupMenu menuContextual;
    public JMenuItem menuEditar, menuEliminar;

    public static void main(String[] args) { 	
            try {
                ventana frame = new ventana();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public ventana() {
        setTitle("GESTION DE CONTACTOS - UPS");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setBounds(100, 100, 1026, 780); 
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        
        JLabel lbl_etiqueta1 = new JLabel("NOMBRES:");
        lbl_etiqueta1.setBounds(25, 41, 89, 13);
        lbl_etiqueta1.setFont(new Font("Tahoma", Font.BOLD, 15));
        contentPane.add(lbl_etiqueta1);

        txt_nombres = new JTextField();
        txt_nombres.setBounds(124, 28, 427, 31);
        txt_nombres.setFont(new Font("Tahoma", Font.PLAIN, 15));
        contentPane.add(txt_nombres);

        JLabel lbl_etiqueta2 = new JLabel("TELEFONO:");
        lbl_etiqueta2.setBounds(25, 80, 89, 13);
        lbl_etiqueta2.setFont(new Font("Tahoma", Font.BOLD, 15));
        contentPane.add(lbl_etiqueta2);

        txt_telefono = new JTextField();
        txt_telefono.setBounds(124, 69, 427, 31);
        txt_telefono.setFont(new Font("Tahoma", Font.PLAIN, 15));
        contentPane.add(txt_telefono);

        JLabel lbl_etiqueta3 = new JLabel("EMAIL:");
        lbl_etiqueta3.setBounds(25, 122, 89, 13);
        lbl_etiqueta3.setFont(new Font("Tahoma", Font.BOLD, 15));
        contentPane.add(lbl_etiqueta3);

        txt_email = new JTextField();
        txt_email.setBounds(124, 110, 427, 31);
        txt_email.setFont(new Font("Tahoma", Font.PLAIN, 15));
        contentPane.add(txt_email);

        chb_favorito = new JCheckBox("CONTACTO FAVORITO");
        chb_favorito.setBounds(24, 170, 193, 21);
        chb_favorito.setFont(new Font("Tahoma", Font.PLAIN, 15));
        contentPane.add(chb_favorito);

        cmb_categoria = new JComboBox<>();
        cmb_categoria.setBounds(300, 167, 251, 31);
        String[] categorias = {"Elija una Categoria", "Familia", "Amigos", "Trabajo"};
        for (String categoria : categorias) cmb_categoria.addItem(categoria);
        contentPane.add(cmb_categoria);

        
        btn_add = new JButton("AGREGAR");
        btn_add.setBounds(601, 70, 125, 65);
        contentPane.add(btn_add);

        btn_modificar = new JButton("MODIFICAR");
        btn_modificar.setBounds(736, 70, 125, 65);
        contentPane.add(btn_modificar);

        btn_eliminar = new JButton("ELIMINAR");
        btn_eliminar.setBounds(871, 69, 125, 65);
        contentPane.add(btn_eliminar);
        
        btn_exportar = new JButton("EXPORTAR CSV (Ctrl+E)");
        btn_exportar.setBounds(601, 145, 395, 40);
        contentPane.add(btn_exportar);

        
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(25, 220, 971, 420);
        contentPane.add(tabbedPane);

        
        JPanel panelContactos = new JPanel();
        panelContactos.setLayout(null);
        tabbedPane.addTab("Contactos", null, panelContactos, null);

        
        String[] columnas = {"Nombre", "Teléfono", "Email", "Categoría", "Favorito"};
        modeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tablaContactos = new JTable(modeloTabla);
        sorter = new TableRowSorter<>(modeloTabla);
        tablaContactos.setRowSorter(sorter); 

        JScrollPane scrTabla = new JScrollPane(tablaContactos);
        scrTabla.setBounds(10, 10, 946, 370);
        panelContactos.add(scrTabla);

        
        menuContextual = new JPopupMenu();
        menuEditar = new JMenuItem("Editar Contacto");
        menuEliminar = new JMenuItem("Eliminar Contacto");
        menuContextual.add(menuEditar);
        menuContextual.add(menuEliminar);
        tablaContactos.setComponentPopupMenu(menuContextual);

        
        JPanel panelEstadisticas = new JPanel();
        tabbedPane.addTab("Estadísticas", null, panelEstadisticas, null);
        panelEstadisticas.add(new JLabel("Aquí irán los gráficos o contadores en el futuro."));

        
        JLabel lbl_etiqueta4 = new JLabel("BUSCAR POR NOMBRE:");
        lbl_etiqueta4.setBounds(25, 661, 192, 13);
        contentPane.add(lbl_etiqueta4);

        txt_buscar = new JTextField();
        txt_buscar.setBounds(212, 650, 784, 31);
        contentPane.add(txt_buscar);
        
        progressBar = new JProgressBar();
        progressBar.setBounds(25, 700, 971, 20);
        progressBar.setStringPainted(true);
        contentPane.add(progressBar);

        
        logica_ventana lv = new logica_ventana(this);
    }
}
