package dao;

import conexion.conexionBD;
import modelo.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    // CREATE: registrar un libro
    public boolean insertar(Libro libro) {

        String sql = "INSERT INTO libros (titulo, descripcion) VALUES (?, ?)";

        try (Connection con = conexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getDescripcion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar libro: " + e.getMessage());
            return false;
        }
    }

    // READ: consultar todos los libros
    public List<Libro> listar() {

        List<Libro> lista = new ArrayList<>();

        String sql = "SELECT id_libro, titulo, descripcion FROM libros";

        try (Connection con = conexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Libro libro = new Libro(
                    rs.getInt("id_libro"),
                    rs.getString("titulo"),
                    rs.getString("descripcion")
                );

                lista.add(libro);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }

        return lista;
    }

    // UPDATE: actualizar un libro
    public boolean actualizar(Libro libro) {

        String sql = "UPDATE libros SET titulo = ?, descripcion = ? WHERE id_libro = ?";

        try (Connection con = conexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getDescripcion());
            ps.setInt(3, libro.getIdLibro());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    // DELETE: eliminar un libro
    public boolean eliminar(int idLibro) {

        String sql = "DELETE FROM libros WHERE id_libro = ?";

        try (Connection con = conexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLibro);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }
}

