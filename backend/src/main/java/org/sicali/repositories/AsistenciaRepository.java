package org.sicali.repositories;

import org.sicali.models.Asistencia;
import org.sicali.models.Usuario;
import org.sicali.models.Grupo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaRepository {
    private Connection connection;
    private UsuarioRepository usuarioRepository;
    private GrupoRepository grupoRepository;

    public AsistenciaRepository(Connection connection) {
        this.connection = connection;
        this.usuarioRepository = new UsuarioRepository(connection);
        this.grupoRepository = new GrupoRepository(connection);
    }

    public Asistencia crear(Asistencia asistencia) throws SQLException {
        String sql = "INSERT INTO asistencia (id_estudiante, fecha, id_grupo, asistencia) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, asistencia.getIdEstudiante().getId_usuario());
            stmt.setDate(2, new java.sql.Date(asistencia.getFecha().getTime()));
            stmt.setInt(3, asistencia.getIdGrupo().getIdGrupo());
            stmt.setBoolean(4, asistencia.isAsistencia());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                asistencia.setIdAsistencia(rs.getInt(1));
            }
        }
        return asistencia;
    }

    /**
     * Obtiene un registro de asistencia por su ID y carga las relaciones asociadas.
     * Este metodo realiza consultas adicionales para obtener los objetos Usuario (estudiante)
     * y Grupo asociados, lo que puede impactar el rendimiento si se invoca frecuentemente.
     * Considere usar un enfoque con JOINs si las relaciones son siempre requeridas.
     * 
     * @param id el ID del registro de asistencia a obtener
     * @return el objeto Asistencia con sus relaciones cargadas, o null si no existe
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public Asistencia obtenerPorId(int id) throws SQLException {
        String sql = "SELECT * FROM asistencia WHERE id_asistencia = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Usuario estudiante = usuarioRepository.obtenerPorId(rs.getInt("id_estudiante"));
                Grupo grupo = grupoRepository.obtenerPorId(rs.getInt("id_grupo"));
                return new Asistencia(
                        rs.getInt("id_asistencia"),
                        estudiante,
                        rs.getDate("fecha"),
                        grupo,
                        rs.getBoolean("asistencia")
                );
            }
        }
        return null;
    }

    /**
     * Obtiene todos los registros de asistencia cargando las relaciones a estudiante y grupo.
     * Este metodo sufre del problema N+1 queries: realiza una consulta inicial para obtener
     * todos los registros de asistencia, luego para cada registro realiza dos consultas adicionales
     * (una para obtener el estudiante y otra para obtener el grupo).
     * Con N registros de asistencia, esto resulta en 1 + 2N consultas a base de datos.
     * 
     * @return lista de todos los registros de asistencia con sus relaciones cargadas
     * @throws SQLException si ocurre un error en las consultas a base de datos
     */
    public List<Asistencia> obtenerTodos() throws SQLException {
        List<Asistencia> asistencias = new ArrayList<>();
        String sql = "SELECT * FROM asistencia";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Usuario estudiante = usuarioRepository.obtenerPorId(rs.getInt("id_estudiante"));
                Grupo grupo = grupoRepository.obtenerPorId(rs.getInt("id_grupo"));
                asistencias.add(new Asistencia(
                        rs.getInt("id_asistencia"),
                        estudiante,
                        rs.getDate("fecha"),
                        grupo,
                        rs.getBoolean("asistencia")
                ));
            }
        }
        return asistencias;
    }

    public void actualizar(Asistencia asistencia) throws SQLException {
        String sql = "UPDATE asistencia SET id_estudiante = ?, fecha = ?, id_grupo = ?, asistencia = ? WHERE id_asistencia = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, asistencia.getIdEstudiante().getId_usuario());
            stmt.setDate(2, new java.sql.Date(asistencia.getFecha().getTime()));
            stmt.setInt(3, asistencia.getIdGrupo().getIdGrupo());
            stmt.setBoolean(4, asistencia.isAsistencia());
            stmt.setInt(5, asistencia.getIdAsistencia());
            stmt.executeUpdate();
        }
    }

}