package org.sicali.services;

import org.sicali.models.Periodo;
import org.sicali.repositories.PeriodoRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PeriodoService {
    private PeriodoRepository periodoRepository;

    public PeriodoService(Connection connection) {
        this.periodoRepository = new PeriodoRepository(connection);
    }

    public Periodo crearPeriodo(Periodo periodo) throws SQLException {
        validarPeriodo(periodo);
        return periodoRepository.crear(periodo);
    }

    public Periodo obtenerPeriodoPorId(int id) throws SQLException {
        Periodo periodo = periodoRepository.obtenerPorId(id);
        if (periodo == null) {
            throw new SQLException("Periodo no encontrado con id: " + id);
        }
        return periodo;
    }

    public List<Periodo> obtenerTodosPeriodos() throws SQLException {
        return periodoRepository.obtenerTodos();
    }

    public void actualizarPeriodo(Periodo periodo) throws SQLException {
        validarPeriodo(periodo);
        periodoRepository.actualizar(periodo);
    }

    public void eliminarPeriodo(int id) throws SQLException {
        periodoRepository.eliminar(id);
    }

    /**
     * Obtiene todos los periodos academicos que pertenecen a un ciclo especifico.
     * Implementacion que carga todos los periodos en memoria y filtra por ciclo.
     * Un ciclo academico puede contener varios periodos (ej: primavera, verano, otoño).
     * Considere optimizar con una consulta SQL filtrada directamente en BD.
     * 
     * @param idCiclo el ID del ciclo para filtrar periodos
     * @return lista de periodos que pertenecen al ciclo especificado
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<Periodo> obtenerPeriodosPorCiclo(int idCiclo) throws SQLException {
        List<Periodo> periodos = periodoRepository.obtenerTodos();
        periodos.removeIf(p -> p.getIdCiclo().getIdCiclo() != idCiclo);
        return periodos;
    }

    private void validarPeriodo(Periodo periodo) throws SQLException {
        if (periodo.getIdCiclo() == null) {
            throw new SQLException("El ciclo es requerido");
        }
    }
}