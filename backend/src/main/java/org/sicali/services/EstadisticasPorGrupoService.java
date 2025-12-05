package org.sicali.services;

import org.sicali.models.EstadisticasPorGrupo;
import org.sicali.repositories.EstadisticasPorGrupoRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EstadisticasPorGrupoService {
    private EstadisticasPorGrupoRepository estadisticasPorGrupoRepository;

    public EstadisticasPorGrupoService(Connection connection) {
        this.estadisticasPorGrupoRepository = new EstadisticasPorGrupoRepository(connection);
    }

    /**
     * Obtiene estadisticas consolidadas para un grupo especifico.
     * Valida previamente que el ID del grupo sea positivo antes de consultar.
     * Esta validacion previene consultas con IDs invalidos que no generarian resultados.
     * 
     * @param idGrupo el ID del grupo para obtener sus estadisticas
     * @return lista de registros de estadisticas para el grupo
     * @throws SQLException si el ID es menor o igual a 0, o si hay error en BD
     */
    public List<EstadisticasPorGrupo> obtenerEstadisticasPorGrupo(int idGrupo) throws SQLException {
        if (idGrupo <= 0) {
            throw new SQLException("El ID del grupo debe ser mayor a 0");
        }
        return estadisticasPorGrupoRepository.obtenerEstadisticasPorGrupo(idGrupo);
    }
}