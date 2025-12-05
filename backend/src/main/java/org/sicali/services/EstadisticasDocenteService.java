package org.sicali.services;

import org.sicali.models.EstadisticasDocente;
import org.sicali.repositories.EstadisticasDocenteRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EstadisticasDocenteService {
    private EstadisticasDocenteRepository estadisticasDocenteRepository;

    public EstadisticasDocenteService(Connection connection) {
        this.estadisticasDocenteRepository = new EstadisticasDocenteRepository(connection);
    }

    /**
     * Obtiene estadisticas consolidadas para un docente especifico.
     * Valida que el ID del docente sea positivo antes de realizar la consulta.
     * Las estadisticas pueden incluir calificaciones promedio, cantidad de estudiantes,
     * resultados de grupos asignados, u otros indicadores de desempeno docente.
     * 
     * @param idDocente el ID del docente para obtener sus estadisticas
     * @return lista de registros de estadisticas del docente
     * @throws SQLException si el ID es menor o igual a 0, o si hay error en BD
     */
    public List<EstadisticasDocente> obtenerEstadisticasPorDocente(int idDocente) throws SQLException {
        if (idDocente <= 0) {
            throw new SQLException("El ID del docente debe ser mayor a 0");
        }
        return estadisticasDocenteRepository.obtenerEstadisticasPorDocente(idDocente);
    }
}