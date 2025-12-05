package org.sicali.services;

import org.sicali.models.Grupo;
import org.sicali.repositories.GrupoRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class GrupoService {
    private GrupoRepository grupoRepository;

    public GrupoService(Connection connection) {
        this.grupoRepository = new GrupoRepository(connection);
    }

    public Grupo crearGrupo(Grupo grupo) throws SQLException {
        validarGrupo(grupo);
        return grupoRepository.crear(grupo);
    }

    public Grupo obtenerGrupoPorId(int id) throws SQLException {
        Grupo grupo = grupoRepository.obtenerPorId(id);
        if (grupo == null) {
            throw new SQLException("Grupo no encontrado con id: " + id);
        }
        return grupo;
    }

    public List<Grupo> obtenerTodosGrupos() throws SQLException {
        return grupoRepository.obtenerTodos();
    }

    public void actualizarGrupo(Grupo grupo) throws SQLException {
        validarGrupo(grupo);
        grupoRepository.actualizar(grupo);
    }

    public void eliminarGrupo(int id) throws SQLException {
        grupoRepository.eliminar(id);
    }

    /**
     * Obtiene todos los grupos asignados a un docente específico.
     * Esta implementación carga todos los grupos en memoria y filtra por docente,
     * lo que es ineficiente con grandes volúmenes de datos.
     * Considere optimizar realizando la comparación de ID en la consulta SQL.
     * 
     * @param idDocente el ID del docente para filtrar grupos
     * @return lista de grupos asignados al docente
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<Grupo> obtenerGruposPorDocente(int idDocente) throws SQLException {
        List<Grupo> grupos = grupoRepository.obtenerTodos();
        grupos.removeIf(g -> g.getIdDocente().getId_usuario() != idDocente);
        return grupos;
    }

    /**
     * Obtiene todos los grupos que pertenecen a un periodo académico específico.
     * Similar al método de filtrado por docente, esta implementación carga todos
     * los grupos en memoria y luego filtra por periodo.
     * Considere optimizar con una consulta SQL que filtre directamente en la base de datos.
     * 
     * @param idPeriodo el ID del periodo académico para filtrar grupos
     * @return lista de grupos del periodo especificado
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<Grupo> obtenerGruposPorPeriodo(int idPeriodo) throws SQLException {
        List<Grupo> grupos = grupoRepository.obtenerTodos();
        grupos.removeIf(g -> g.getIdPeriodo().getIdPeriodo() != idPeriodo);
        return grupos;
    }

    /**
     * Valida que los campos obligatorios del grupo no sean nulos ni vacíos.
     * Verifica el nombre del grupo, grado, periodo y docente como campos obligatorios.
     * La validación de objetos relacionados (periodo y docente) verifican que no sean nulos,
     * pero no valida que existan en base de datos.
     * 
     * @param grupo el grupo a validar
     * @throws SQLException si algún campo obligatorio está vacío o nulo
     */
    private void validarGrupo(Grupo grupo) throws SQLException {
        if (grupo.getGrupo() == null || grupo.getGrupo().trim().isEmpty()) {
            throw new SQLException("El nombre del grupo es requerido");
        }
        if (grupo.getGrado() == null || grupo.getGrado().trim().isEmpty()) {
            throw new SQLException("El grado es requerido");
        }
        if (grupo.getIdPeriodo() == null) {
            throw new SQLException("El periodo es requerido");
        }
        if (grupo.getIdDocente() == null) {
            throw new SQLException("El docente es requerido");
        }
    }
}