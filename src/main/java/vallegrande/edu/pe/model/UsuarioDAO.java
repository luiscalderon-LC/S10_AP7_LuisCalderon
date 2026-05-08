package vallegrande.edu.pe.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    Connection conn;

    // =========================
    // LISTAR USUARIOS
    // =========================
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {

            conn = ConexionBD.conectar();

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Usuario u = new Usuario();

                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setTelefono(rs.getString("telefono"));

                lista.add(u);
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        return lista;
    }

    // =========================
    // AGREGAR USUARIO
    // =========================
    public void agregar(Usuario usuario) {

        String sql =
                "INSERT INTO usuarios(nombre, correo, telefono) VALUES (?, ?, ?)";

        try {

            conn = ConexionBD.conectar();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getTelefono());

            ps.executeUpdate();

            System.out.println("Usuario guardado");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // =========================
    // ELIMINAR USUARIO
    // =========================
    public void eliminar(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {

            conn = ConexionBD.conectar();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Usuario eliminado");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}