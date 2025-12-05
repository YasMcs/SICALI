package org.sicali.services;

import org.sicali.models.EstadisticasPorEstudiante;
import org.sicali.repositories.EstadisticasPorEstudianteRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EstadisticasPorEstudianteService {
    private EstadisticasPorEstudianteRepository estadisticasPorEstudianteRepository;

    public EstadisticasPorEstudianteService(Connection connection) {
        this.estadisticasPorEstudianteRepository = new EstadisticasPorEstudianteRepository(connection);
    }

    /**
     * Obtiene estadisticas consolidadas para un estudiante especifico.
     * Realiza validacion del ID del estudiante (debe ser positivo) antes de consultar.
     * Las estadisticas pueden incluir promedio general, asistencia, ranking academico,
     * grupos en los que esta inscrito, y otros indicadores de desempeno estudiantil.
     * 
     * @param idEstudiante el ID del estudiante para obtener sus estadisticas
     * @return lista de registros de estadisticas del estudiante
     * @throws SQLException si el ID es menor o igual a 0, o si hay error en BD
     */
    public List<EstadisticasPorEstudiante> obtenerEstadisticasPorEstudiante(int idEstudiante) throws SQLException {
        if (idEstudiante <= 0) {
            throw new SQLException("El ID del estudiante debe ser mayor a 0");
        }
        return estadisticasPorEstudianteRepository.obtenerEstadisticasPorEstudiante(idEstudiante);
    }
}