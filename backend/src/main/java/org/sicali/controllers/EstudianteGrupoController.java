package org.sicali.controllers;

import org.sicali.config.DatabaseConfig;
import org.sicali.models.EstudianteGrupo;
import org.sicali.services.EstudianteGrupoService;
import io.javalin.http.Context;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

public class EstudianteGrupoController {

    public static void obtenerTodos(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            List<EstudianteGrupo> estudiantesGrupos = service.obtenerTodosEstudiantesGrupos();
            ctx.json(estudiantesGrupos);
        } catch (Exception e) {
            ctx.status(500).json("Error: " + e.getMessage());
        }
    }

    public static void obtenerPorIds(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idGrupoAsignatura = Integer.parseInt(ctx.pathParam("idGrupoAsignatura"));
            int idEstudiante = Integer.parseInt(ctx.pathParam("idEstudiante"));
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            EstudianteGrupo estudianteGrupo = service.obtenerEstudianteGrupoPorIds(idGrupoAsignatura, idEstudiante);
            ctx.json(estudianteGrupo);
        } catch (Exception e) {
            ctx.status(404).json("Error: " + e.getMessage());
        }
    }

    public static void crear(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            EstudianteGrupo estudianteGrupo = ctx.bodyAsClass(EstudianteGrupo.class);
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            EstudianteGrupo nuevoEstudianteGrupo = service.crearEstudianteGrupo(estudianteGrupo);
            ctx.status(201).json(nuevoEstudianteGrupo);
        } catch (Exception e) {
            ctx.status(400).json("Error: " + e.getMessage());
        }
    }

    /**
     * Maneja solicitud PUT para actualizar la calificacion de un estudiante en un grupo.
     * Extrae los IDs de grupo-asignatura y estudiante del parametro de ruta,
     * y la nueva calificacion del cuerpo JSON.
     * La calificacion se recibe como tipo generico Number para mayor flexibilidad
     * en el JSON de entrada, luego se convierte a entero.
     * Responde con estado 400 si la calificacion esta fuera de rango (0-100).
     */
    public static void actualizarCalificacion(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idGrupoAsignatura = Integer.parseInt(ctx.pathParam("idGrupoAsignatura"));
            int idEstudiante = Integer.parseInt(ctx.pathParam("idEstudiante"));
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            int nuevaCalificacion = ((Number) body.get("calificacion")).intValue();
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            service.actualizarCalificacion(idGrupoAsignatura, idEstudiante, nuevaCalificacion);
            ctx.json("Calificación actualizada");
        } catch (Exception e) {
            ctx.status(400).json("Error: " + e.getMessage());
        }
    }

    public static void eliminar(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idGrupoAsignatura = Integer.parseInt(ctx.pathParam("idGrupoAsignatura"));
            int idEstudiante = Integer.parseInt(ctx.pathParam("idEstudiante"));
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            service.eliminarEstudianteGrupo(idGrupoAsignatura, idEstudiante);
            ctx.json("Estudiante-Grupo eliminado");
        } catch (Exception e) {
            ctx.status(400).json("Error: " + e.getMessage());
        }
    }

    public static void obtenerEstudiantesPorGrupoAsignatura(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idGrupoAsignatura = Integer.parseInt(ctx.pathParam("idGrupoAsignatura"));
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            List<EstudianteGrupo> estudiantesGrupos = service.obtenerEstudiantesPorGrupoAsignatura(idGrupoAsignatura);
            ctx.json(estudiantesGrupos);
        } catch (Exception e) {
            ctx.status(500).json("Error: " + e.getMessage());
        }
    }

    /**
     * Maneja solicitud GET para obtener todos los grupos en los que esta inscrito
     * un estudiante especifico. Retorna todos los registros estudiante-grupo para ese estudiante.
     */
    public static void obtenerGruposPorEstudiante(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idEstudiante = Integer.parseInt(ctx.pathParam("idEstudiante"));
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            List<EstudianteGrupo> estudiantesGrupos = service.obtenerGruposPorEstudiante(idEstudiante);
            ctx.json(estudiantesGrupos);
        } catch (Exception e) {
            ctx.status(500).json("Error: " + e.getMessage());
        }
    }

    /**
     * Maneja solicitud GET para calcular el promedio de calificaciones de un estudiante
     * en todos sus grupos. Realiza la media aritmetica de todas las calificaciones.
     * Retorna JSON con la clave promedio y su valor numerico.
     */
    public static void calcularPromedioEstudiante(Context ctx) {
        try (Connection conn = DatabaseConfig.getConnection()) {
            int idEstudiante = Integer.parseInt(ctx.pathParam("idEstudiante"));
            EstudianteGrupoService service = new EstudianteGrupoService(conn);
            double promedio = service.calcularPromedioEstudiante(idEstudiante);
            ctx.json(Map.of("promedio", promedio));
        } catch (Exception e) {
            ctx.status(500).json("Error: " + e.getMessage());
        }
    }
}