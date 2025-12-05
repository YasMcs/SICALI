package org.sicali.services;

import org.sicali.models.EstadisticasTutor;
import org.sicali.repositories.EstadisticasTutorRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EstadisticasTutorService {
    private EstadisticasTutorRepository estadisticasTutorRepository;

    public EstadisticasTutorService(Connection connection) {
        this.estadisticasTutorRepository = new EstadisticasTutorRepository(connection);
    }

    /**
     * Obtiene estadisticas consolidadas para un tutor especifico.
     * Realiza validacion del ID del tutor (debe ser mayor a 0) antes de consultar BD.
     * Esto evita consultas innecesarias con parametros invalidos.
     * 
     * @param idTutor el ID del tutor para obtener sus estadisticas
     * @return lista de registros de estadisticas del tutor
     * @throws SQLException si el ID es menor o igual a 0, o si hay error en BD
     */
    public List<EstadisticasTutor> obtenerEstadisticasPorTutor(int idTutor) throws SQLException {
        if (idTutor <= 0) {
            throw new SQLException("El ID del tutor debe ser mayor a 0");
        }
        return estadisticasTutorRepository.obtenerEstadisticasPorTutor(idTutor);
    }
}