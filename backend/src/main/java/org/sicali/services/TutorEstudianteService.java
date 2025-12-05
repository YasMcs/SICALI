package org.sicali.services;

import org.sicali.models.TutorEstudiante;
import org.sicali.repositories.TutorEstudianteRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class TutorEstudianteService {
    private TutorEstudianteRepository tutorEstudianteRepository;

    public TutorEstudianteService(Connection connection) {
        this.tutorEstudianteRepository = new TutorEstudianteRepository(connection);
    }

    public TutorEstudiante crearTutorEstudiante(TutorEstudiante tutorEstudiante) throws SQLException {
        validarTutorEstudiante(tutorEstudiante);
        return tutorEstudianteRepository.crear(tutorEstudiante);
    }

    public TutorEstudiante obtenerTutorEstudiantePorIds(int idTutor, int idEstudiante) throws SQLException {
        TutorEstudiante tutorEstudiante = tutorEstudianteRepository.obtenerPorIds(idTutor, idEstudiante);
        if (tutorEstudiante == null) {
            throw new SQLException("Relación Tutor-Estudiante no encontrada");
        }
        return tutorEstudiante;
    }

    public List<TutorEstudiante> obtenerTodosTutorEstudiantes() throws SQLException {
        return tutorEstudianteRepository.obtenerTodos();
    }

    public void eliminarTutorEstudiante(int idTutor, int idEstudiante) throws SQLException {
        tutorEstudianteRepository.eliminar(idTutor, idEstudiante);
    }

    /**
     * Obtiene todos los estudiantes asignados a un tutor especifico.
     * Implementacion que carga todos los registros tutor-estudiante en memoria
     * y luego filtra por ID de tutor.
     * Util para obtener la lista de tutorados de un tutor en particular.
     * 
     * @param idTutor el ID del tutor
     * @return lista de relaciones tutor-estudiante donde el tutor es el especificado
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<TutorEstudiante> obtenerEstudiantesPorTutor(int idTutor) throws SQLException {
        List<TutorEstudiante> tutorEstudiantes = tutorEstudianteRepository.obtenerTodos();
        tutorEstudiantes.removeIf(te -> te.getIdTutor().getId_usuario() != idTutor);
        return tutorEstudiantes;
    }

    /**
     * Obtiene todos los tutores asignados a un estudiante especifico.
     * Implementacion que carga todos los registros tutor-estudiante en memoria
     * y luego filtra por ID de estudiante.
     * Un estudiante puede tener multiples tutores asignados.
     * Considere optimizar con una consulta SQL filtrada directamente en BD.
     * 
     * @param idEstudiante el ID del estudiante
     * @return lista de relaciones tutor-estudiante donde el estudiante es el especificado
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<TutorEstudiante> obtenerTutoresPorEstudiante(int idEstudiante) throws SQLException {
        List<TutorEstudiante> tutorEstudiantes = tutorEstudianteRepository.obtenerTodos();
        tutorEstudiantes.removeIf(te -> te.getIdEstudiante().getId_usuario() != idEstudiante);
        return tutorEstudiantes;
    }

    /**
     * Valida que los campos obligatorios de la relacion tutor-estudiante esten presentes
     * y que cumplan con la regla de negocio: un usuario no puede ser tutor de si mismo.
     * Esta validacion es importante para mantener la integridad de la relacion tutorado.
     * 
     * @param tutorEstudiante la relacion tutor-estudiante a validar
     * @throws SQLException si algun campo es nulo o si el tutor y estudiante son la misma persona
     */
    private void validarTutorEstudiante(TutorEstudiante tutorEstudiante) throws SQLException {
        if (tutorEstudiante.getIdTutor() == null) {
            throw new SQLException("El tutor es requerido");
        }
        if (tutorEstudiante.getIdEstudiante() == null) {
            throw new SQLException("El estudiante es requerido");
        }
        if (tutorEstudiante.getIdTutor().getId_usuario() == tutorEstudiante.getIdEstudiante().getId_usuario()) {
            throw new SQLException("Un usuario no puede ser tutor de si mismo");
        }
    }
}