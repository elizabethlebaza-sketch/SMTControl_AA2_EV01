package dao;

import conexion.ConexionBD;
import modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void insertarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario(nombre, correo, rol, contrasena) VALUES (?, ?, ?, ?)";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getRol());
            ps.setString(4, usuario.getContrasena());

            ps.executeUpdate();

            System.out.println("Usuario registrado correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al registrar el usuario.");
            e.printStackTrace();

        }

    }
    public List<Usuario> listarUsuarios() {

        List<Usuario> listaUsuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuario";

        try {
            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId_usuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setRol(rs.getString("rol"));
                usuario.setContrasena(rs.getString("contrasena"));

               listaUsuarios.add(usuario);

            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return listaUsuarios;
 
    }

    public void actualizarUsuario(Usuario usuario) {

       String sql = "UPDATE usuario SET nombre=?, correo=?, rol=?, contrasena=? WHERE id_usuario=?";

         try {

           Connection conexion = ConexionBD.conectar();

           PreparedStatement ps = conexion.prepareStatement(sql);

           ps.setString(1, usuario.getNombre());
           ps.setString(2, usuario.getCorreo());
           ps.setString(3, usuario.getRol());
           ps.setString(4, usuario.getContrasena());
           ps.setInt(5, usuario.getId_usuario());

           ps.executeUpdate();

           System.out.println("Usuario actualizado correctamente.");

           ps.close();
           conexion.close();

        } catch (SQLException e) {

          System.out.println("Error al actualizar usuario.");
          e.printStackTrace();
        }
    }

    public void eliminarUsuario(int id_usuario) {

        String sql = "DELETE FROM usuario WHERE id_usuario=?";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id_usuario);

            ps.executeUpdate();

            System.out.println("Usuario eliminado correctamente.");

            ps.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error al eliminar usuario.");
            e.printStackTrace();
        }
    }

}
