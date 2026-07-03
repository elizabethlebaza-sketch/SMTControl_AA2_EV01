package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.GridBagConstraints;
import java.awt.Insets;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import modelo.Usuario;
import dao.UsuarioDAO;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FormularioUsuario {

    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JTextField txtRol;
    private JPasswordField txtContrasena;
    
    private JButton btnGuardar;
    private JTable tablaUsuarios;
    private DefaultTableModel modelo;
    private JButton btnConsultar;
    private JButton btnActualizar;
    private JButton btnEliminar;

    public FormularioUsuario() {

        JFrame ventana = new JFrame();

        JPanel panel = new JPanel(new java.awt.GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(20);
        
        JLabel lblCorreo = new JLabel("Correo:");
        txtCorreo = new JTextField(20);
        
        JLabel lblRol = new JLabel("Rol:");
        txtRol = new JTextField(20);
        
        JLabel lblContrasena = new JLabel("Contrasena:");
        txtContrasena = new JPasswordField(20);
        
        btnGuardar = new JButton("Guardar");
        btnConsultar = new JButton("Consultar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");

        ventana.setTitle("SMTControl - Gestión de Usuarios");

        ventana.setSize(800, 600);

        ventana.setLocationRelativeTo(null);

        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ventana.add(panel);

        JLabel titulo = new JLabel("SMTControl - Gestión de Usuarios");
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        panel.add(titulo, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblNombre, gbc);

        gbc.gridx = 1;
        panel.add(txtNombre, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblCorreo, gbc);

        gbc.gridx = 1;
        panel.add(txtCorreo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(lblRol, gbc);

        gbc.gridx = 1;
        panel.add(txtRol, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(lblContrasena, gbc);

        gbc.gridx = 1;
        panel.add(txtContrasena, gbc);

        JPanel panelBotones = new JPanel();

        panelBotones.add(btnGuardar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar); 

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(panelBotones, gbc);

        modelo = new DefaultTableModel();
        tablaUsuarios = new JTable(modelo);

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");
        modelo.addColumn("Rol");

        JScrollPane scroll = new JScrollPane(tablaUsuarios);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;

        panel.add(scroll, gbc);

        tablaUsuarios.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && tablaUsuarios.getSelectedRow() != -1) {
 
               int fila = tablaUsuarios.getSelectedRow();

               txtNombre.setText(modelo.getValueAt(fila, 1).toString());
               txtCorreo.setText(modelo.getValueAt(fila, 2).toString());
               txtRol.setText(modelo.getValueAt(fila, 3).toString());

            }

        });

        btnGuardar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                Usuario usuario = new Usuario();

                UsuarioDAO dao = new UsuarioDAO();

                usuario.setNombre(txtNombre.getText());
                usuario.setCorreo(txtCorreo.getText());
                usuario.setRol(txtRol.getText());
                usuario.setContrasena(new String(txtContrasena.getPassword()));

                dao.insertarUsuario(usuario);

                cargarUsuarios();

                txtNombre.setText("");
                txtCorreo.setText("");
                txtRol.setText("");
                txtContrasena.setText("");

            }

        });

        btnConsultar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                UsuarioDAO dao = new UsuarioDAO();
                List<Usuario> lista = dao.listarUsuarios();

                modelo.setRowCount(0); // limpia la tabla

                for (Usuario u : lista) {
                     modelo.addRow(new Object[]{
                        u.getId_usuario(),
                        u.getNombre(),
                        u.getCorreo(),
                        u.getRol()
                    });
                }
            }
        });

        btnActualizar.addActionListener(new ActionListener() {

             @Override
             public void actionPerformed(ActionEvent e) {

                 int fila = tablaUsuarios.getSelectedRow();

                if (fila == -1) {
                   System.out.println("Selecciona un usuario de la tabla.");
                   return;
                }

                Usuario usuario = new Usuario();
                UsuarioDAO dao = new UsuarioDAO();

                usuario.setId_usuario((int) modelo.getValueAt(fila, 0));
                usuario.setNombre(txtNombre.getText());
                usuario.setCorreo(txtCorreo.getText());
                usuario.setRol(txtRol.getText());
                usuario.setContrasena(new String(txtContrasena.getPassword()));

                dao.actualizarUsuario(usuario);

                cargarUsuarios();

                txtNombre.setText("");
                txtCorreo.setText("");
                txtRol.setText("");
                txtContrasena.setText("");

                System.out.println("Actualización enviada a MySQL.");
            }
        });

        btnEliminar.addActionListener(new ActionListener() {

           @Override
           public void actionPerformed(ActionEvent e) {

              int fila = tablaUsuarios.getSelectedRow();

              if (fila == -1) {
                  System.out.println("Selecciona un usuario para eliminar.");
                  return;
                }

                int id = (int) modelo.getValueAt(fila, 0);
       
                UsuarioDAO dao = new UsuarioDAO();

                dao.eliminarUsuario(id);

                cargarUsuarios();

                txtNombre.setText("");
                txtCorreo.setText("");
                txtRol.setText("");
                txtContrasena.setText("");

                System.out.println("Eliminación enviada a MySQL.");
            }
        });

        ventana.setVisible(true);

    }

    public void cargarUsuarios() {

        UsuarioDAO dao = new UsuarioDAO();

        java.util.List<Usuario> lista = dao.listarUsuarios();

        modelo.setRowCount(0);

        for (Usuario u : lista) {

          modelo.addRow(new Object[]{
            u.getId_usuario(),
            u.getNombre(),
            u.getCorreo(),
            u.getRol()
          });

        }

    }
    public static void main(String[] args) {
       new FormularioUsuario();
    }

}
