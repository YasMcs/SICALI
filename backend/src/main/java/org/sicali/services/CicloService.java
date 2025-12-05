package org.sicali.services;

import org.sicali.models.Ciclo;
import org.sicali.repositories.CicloRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class CicloService {
    private CicloRepository cicloRepository;

    public CicloService(Connection connection) {
        this.cicloRepository = new CicloRepository(connection);
    }

    public Ciclo crearCiclo(Ciclo ciclo) throws SQLException {
        validarCiclo(ciclo);
        return cicloRepository.crear(ciclo);
    }

    public Ciclo obtenerCicloPorId(int id) throws SQLException {
        Ciclo ciclo = cicloRepository.obtenerPorId(id);
        if (ciclo == null) {
            throw new SQLException("Ciclo no encontrado con id: " + id);
        }
        return ciclo;
    }

    public List<Ciclo> obtenerTodosCiclos() throws SQLException {
        return cicloRepository.obtenerTodos();
    }

    public void actualizarCiclo(Ciclo ciclo) throws SQLException {
        validarCiclo(ciclo);
        cicloRepository.actualizar(ciclo);
    }

    public void eliminarCiclo(int id) throws SQLException {
        cicloRepository.eliminar(id);
    }

    /**
     * Obtiene el ciclo academico actual comparando la fecha de hoy con los rangos
     * de inicio y fin de cada ciclo.
     * Carga todos los ciclos en memoria y luego itera para encontrar aquel cuyo
     * rango de fechas contiene a la fecha actual.
     * Retorna null si no existe ciclo activo (por ejemplo, entre ciclos o fuera de calendario).
     * 
     * @return el ciclo academico activo, o null si no hay ciclo que cubra la fecha actual
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public Ciclo obtenerCicloActivo() throws SQLException {
        Date hoy = new Date();
        List<Ciclo> ciclos = cicloRepository.obtenerTodos();
        for (Ciclo ciclo : ciclos) {
            if (ciclo.getFechaInicio().before(hoy) && ciclo.getFechaFin().after(hoy)) {
                return ciclo;
            }
        }
        return null;
    }

    /**
     * Valida la coherencia temporal de un ciclo academico.
     * Verifica que las fechas de inicio y fin no sean nulas, y que la fecha de inicio
     * no sea posterior a la fecha de fin.
     * Esta validacion es critica para evitar ciclos con rangos temporales invalidos.
     * 
     * @param ciclo el ciclo a validar
     * @throws SQLException si las fechas son nulas o si inicio es posterior a fin
     */
    private void validarCiclo(Ciclo ciclo) throws SQLException {
        if (ciclo.getFechaInicio() == null) {
            throw new SQLException("La fecha de inicio es requerida");
        }
        if (ciclo.getFechaFin() == null) {
            throw new SQLException("La fecha de fin es requerida");
        }
        if (ciclo.getFechaInicio().after(ciclo.getFechaFin())) {
            throw new SQLException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }
    }
}