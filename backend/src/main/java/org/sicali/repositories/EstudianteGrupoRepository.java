package org.sicali.repositories;

import org.sicali.models.EstudianteGrupo;
import org.sicali.models.GrupoAsignatura;
import org.sicali.models.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteGrupoRepository {
    private Connection connection;
    private GrupoAsignaturaRepository grupoAsignaturaRepository;
    private UsuarioRepository usuarioRepository;

    public EstudianteGrupoRepository(Connection connection) {
        this.connection = connection;
        this.grupoAsignaturaRepository = new GrupoAsignaturaRepository(connection);
        this.usuarioRepository = new UsuarioRepository(connection);
    }

    public EstudianteGrupo crear(EstudianteGrupo estudianteGrupo) throws SQLException {
        String sql = "INSERT INTO estudiante_grupo (id_grupoAsignatura, id_estudiante, calificacion) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, estudianteGrupo.getIdGrupoAsignatura().getIdGrupoAsignatura());
            stmt.setInt(2, estudianteGrupo.getIdEstudiante().getId_usuario());
            stmt.setInt(3, estudianteGrupo.getCalificacion());
            stmt.executeUpdate();
        }
        return estudianteGrupo;
    }

    /**
     * Obtiene un registro de estudiante-grupo usando una clave primaria compuesta.
     * Busca por la combinacion de idGrupoAsignatura e idEstudiante, que juntos identifican
     * un unico registro que representa la inscripcion de un estudiante en un grupo de asignatura.
     * Carga las relaciones asociadas (GrupoAsignatura y Usuario).
     * 
     * @param idGrupoAsignatura el ID del grupo-asignatura
     * @param idEstudiante el ID del estudiante
     * @return el objeto EstudianteGrupo si existe, o null en caso contrario
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public EstudianteGrupo obtenerPorIds(int idGrupoAsignatura, int idEstudiante) throws SQLException {
        String sql = "SELECT * FROM estudiante_grupo WHERE id_grupoAsignatura = ? AND id_estudiante = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idGrupoAsignatura);
            stmt.setInt(2, idEstudiante);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                GrupoAsignatura grupoAsignatura = grupoAsignaturaRepository.obtenerPorId(rs.getInt("id_grupoAsignatura"));
                Usuario estudiante = usuarioRepository.obtenerPorId(rs.getInt("id_estudiante"));
                return new EstudianteGrupo(
                        grupoAsignatura,
                        estudiante,
                        rs.getInt("calificacion")
                );
            }
        }
        return null;
    }

    /**
     * Obtiene todos los registros de estudiante-grupo cargando las relaciones
     * a grupo-asignatura y usuario estudiante.
     * Este metodo presenta problemas de rendimiento tipo N+1: realiza una consulta inicial
     * y luego para cada registro realiza dos consultas adicionales para cargar las relaciones.
     * Considere optimizar con JOINs si obtenerTodos se invoca frecuentemente.
     * 
     * @return lista de todos los registros de estudiante-grupo
     * @throws SQLException si ocurre un error en las consultas a base de datos
     */
    public List<EstudianteGrupo> obtenerTodos() throws SQLException {
        List<EstudianteGrupo> estudianteGrupos = new ArrayList<>();
        String sql = "SELECT * FROM estudiante_grupo";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                GrupoAsignatura grupoAsignatura = grupoAsignaturaRepository.obtenerPorId(rs.getInt("id_grupoAsignatura"));
                Usuario estudiante = usuarioRepository.obtenerPorId(rs.getInt("id_estudiante"));
                estudianteGrupos.add(new EstudianteGrupo(
                        grupoAsignatura,
                        estudiante,
                        rs.getInt("calificacion")
                ));
            }
        }
        return estudianteGrupos;
    }

    public void actualizar(EstudianteGrupo estudianteGrupo) throws SQLException {
        String sql = "UPDATE estudiante_grupo SET calificacion = ? WHERE id_grupoAsignatura = ? AND id_estudiante = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, estudianteGrupo.getCalificacion());
            stmt.setInt(2, estudianteGrupo.getIdGrupoAsignatura().getIdGrupoAsignatura());
            stmt.setInt(3, estudianteGrupo.getIdEstudiante().getId_usuario());
            stmt.executeUpdate();
        }
    }

    public void eliminar(int idGrupoAsignatura, int idEstudiante) throws SQLException {
        String sql = "DELETE FROM estudiante_grupo WHERE id_grupoAsignatura = ? AND id_estudiante = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idGrupoAsignatura);
            stmt.setInt(2, idEstudiante);
            stmt.executeUpdate();
        }
    }
}