package org.sicali.services;

import org.sicali.models.Asistencia;
import org.sicali.repositories.AsistenciaRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class AsistenciaService {
    private AsistenciaRepository asistenciaRepository;

    public AsistenciaService(Connection connection) {
        this.asistenciaRepository = new AsistenciaRepository(connection);
    }

    public Asistencia crearAsistencia(Asistencia asistencia) throws SQLException {
        validarAsistencia(asistencia);
        return asistenciaRepository.crear(asistencia);
    }

    public Asistencia obtenerAsistenciaPorId(int id) throws SQLException {
        Asistencia asistencia = asistenciaRepository.obtenerPorId(id);
        if (asistencia == null) {
            throw new SQLException("Asistencia no encontrada con id: " + id);
        }
        return asistencia;
    }

    public List<Asistencia> obtenerTodasAsistencias() throws SQLException {
        return asistenciaRepository.obtenerTodos();
    }

    public void actualizarAsistencia(Asistencia asistencia) throws SQLException {
        validarAsistencia(asistencia);
        asistenciaRepository.actualizar(asistencia);
    }

    /**
     * Obtiene todos los registros de asistencia para un estudiante especifico.
     * Carga todos los registros de asistencia en memoria y luego filtra por ID de estudiante.
     * Esta operacion puede ser costosa con grandes volumenes de datos.
     * 
     * @param idEstudiante el ID del estudiante para filtrar registros
     * @return lista de registros de asistencia del estudiante
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<Asistencia> obtenerAsistenciasPorEstudiante(int idEstudiante) throws SQLException {
        List<Asistencia> asistencias = asistenciaRepository.obtenerTodos();
        asistencias.removeIf(a -> a.getIdEstudiante().getId_usuario() != idEstudiante);
        return asistencias;
    }

    public List<Asistencia> obtenerAsistenciasPorGrupo(int idGrupo) throws SQLException {
        List<Asistencia> asistencias = asistenciaRepository.obtenerTodos();
        asistencias.removeIf(a -> a.getIdGrupo().getIdGrupo() != idGrupo);
        return asistencias;
    }

    public List<Asistencia> obtenerAsistenciasPorFecha(Date fecha) throws SQLException {
        List<Asistencia> asistencias = asistenciaRepository.obtenerTodos();
        asistencias.removeIf(a -> !a.getFecha().equals(fecha));
        return asistencias;
    }

    /**
     * Calcula el porcentaje de asistencia de un estudiante en un grupo especifico.
     * Obtiene todos los registros de asistencia, filtra por estudiante y grupo,
     * y luego calcula el porcentaje de dias asistidos respecto al total.
     * Retorna 0 si no hay registros de asistencia para esa combinacion.
     * 
     * @param idEstudiante el ID del estudiante
     * @param idGrupo el ID del grupo
     * @return el porcentaje de asistencia en rango 0-100, o 0 si no hay registros
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public double calcularPorcentajeAsistencia(int idEstudiante, int idGrupo) throws SQLException {
        List<Asistencia> asistencias = asistenciaRepository.obtenerTodos();
        asistencias.removeIf(a -> a.getIdEstudiante().getId_usuario() != idEstudiante
                || a.getIdGrupo().getIdGrupo() != idGrupo);

        if (asistencias.isEmpty()) {
            return 0.0;
        }

        long asistenciasTotales = asistencias.size();
        long asistenciasPresentes = asistencias.stream().filter(Asistencia::isAsistencia).count();

        return (asistenciasPresentes * 100.0) / asistenciasTotales;
    }

    private void validarAsistencia(Asistencia asistencia) throws SQLException {
        if (asistencia.getIdEstudiante() == null) {
            throw new SQLException("El estudiante es requerido");
        }
        if (asistencia.getIdGrupo() == null) {
            throw new SQLException("El grupo es requerido");
        }
        if (asistencia.getFecha() == null) {
            throw new SQLException("La fecha es requerida");
        }
    }
}