package org.sicali.repositories;

import org.sicali.models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private Connection connection;

    public UsuarioRepository(Connection connection) {
        this.connection = connection;
    }

    /**
     * Crea un nuevo usuario en la base de datos y asigna el ID generado automáticamente.
     * Utiliza PreparedStatement con RETURN_GENERATED_KEYS para obtener la clave primaria
     * generada por la base de datos después de la inserción.
     * El ID se establece en el objeto Usuario antes de retornarlo.
     * 
     * @param usuario el objeto Usuario a insertar con sus datos
     * @return el mismo objeto Usuario con el ID generado asignado
     * @throws SQLException si ocurre un error en la inserción
     */
    public Usuario crear(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, ape_p, ape_m, curp, rfc, sexo, usuario, password, rol, habilitado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApe_p());
            stmt.setString(3, usuario.getApe_m());
            stmt.setString(4, usuario.getCurp());
            stmt.setString(5, usuario.getRfc());
            stmt.setString(6, usuario.getSexo());
            stmt.setString(7, usuario.getUsuario());
            stmt.setString(8, usuario.getPassword());
            stmt.setString(9, usuario.getRol());
            stmt.setBoolean(10, usuario.isHabilitado());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                usuario.setId_usuario(rs.getInt(1));
            }
        }
        return usuario;
    }

    public Usuario obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearUsuario(rs);
            }
        }
        return null;
    }

    public List<Usuario> obtenerTodos() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                usuarios.add(mapearUsuario(rs));
            }
        }
        return usuarios;
    }

    public void actualizar(Usuario usuario) throws SQLException {
        String sql = "UPDATE usuario SET nombre = ?, ape_p = ?, ape_m = ?, curp = ?, rfc = ?, sexo = ?, usuario = ?, password = ?, rol = ?, habilitado = ? WHERE id_usuario = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApe_p());
            stmt.setString(3, usuario.getApe_m());
            stmt.setString(4, usuario.getCurp());
            stmt.setString(5, usuario.getRfc());
            stmt.setString(6, usuario.getSexo());
            stmt.setString(7, usuario.getUsuario());
            stmt.setString(8, usuario.getPassword());
            stmt.setString(9, usuario.getRol());
            stmt.setBoolean(10, usuario.isHabilitado());
            stmt.setInt(11, usuario.getId_usuario());
            stmt.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    /**
     * Mapea una fila de ResultSet a un objeto Usuario.
     * Este método centraliza la lógica de construcción de objetos Usuario desde datos de base de datos,
     * facilitando el mantenimiento cuando cambia la estructura de la tabla.
     * Asume que el ResultSet está posicionado en una fila válida.
     * 
     * @param rs el ResultSet posicionado en la fila a mapear
     * @return un objeto Usuario construido con los datos del ResultSet
     * @throws SQLException si ocurre un error al leer los datos del ResultSet
     */
    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id_usuario"),
                rs.getString("nombre"),
                rs.getString("ape_p"),
                rs.getString("ape_m"),
                rs.getString("curp"),
                rs.getString("rfc"),
                rs.getString("sexo"),
                rs.getString("usuario"),
                rs.getString("password"),
                rs.getString("rol"),
                rs.getBoolean("habilitado")
        );
    }
}