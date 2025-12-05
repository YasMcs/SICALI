package org.sicali.config;

import org.sicali.controllers.*;
import org.sicali.routes.*;
import org.sicali.services.*;

public class configModule {

    public static AsignaturaRoutes initAsignaturaRoutes() {
        AsignaturaRoutes ra = new AsignaturaRoutes();
        return ra;
    }

    public static AsistenciaRoutes initAsistenciaRoutes() {
        AsistenciaRoutes ra = new AsistenciaRoutes();
        return ra;
    }

    public static UsuarioRoutes initUsuarioRoutes() {
        UsuarioRoutes ru = new UsuarioRoutes();
        return ru;
    }

    public static CicloRoutes initCicloRoutes() {
        CicloRoutes rc = new CicloRoutes();
        return rc;
    }

    public static GrupoRoutes initGrupoRoutes() {
        GrupoRoutes rg = new GrupoRoutes();
        return rg;
    }

    public static EstudianteGrupoRoutes initEstudianteGrupoRoutes() {
        EstudianteGrupoRoutes re = new EstudianteGrupoRoutes();
        return re;
    }

    public static GrupoAsignaturaRoutes initGrupoAsignaturaRoutes() {
        GrupoAsignaturaRoutes rga = new GrupoAsignaturaRoutes();
        return rga;
    }

    public static PeriodoRoutes initPeriodoRoutes() {
        PeriodoRoutes rp = new PeriodoRoutes();
        return rp;
    }

    public static TutorEstudianteRoutes initTutorEstudianteRoutes() {
        TutorEstudianteRoutes rt = new TutorEstudianteRoutes();
        return rt;
    }

    // --- Módulos de Estadísticas ---
    public static EstadisticasDocenteRoutes initEstadisticasDocenteRoutes() {
        EstadisticasDocenteRoutes red = new EstadisticasDocenteRoutes();
        return red;
    }

    public static EstadisticasPorEstudianteRoutes initEstadisticasPorEstudianteRoutes() {
        EstadisticasPorEstudianteRoutes ree = new EstadisticasPorEstudianteRoutes();
        return ree;
    }

    public static EstadisticasPorGrupoRoutes initEstadisticasPorGrupoRoutes() {
        EstadisticasPorGrupoRoutes reg = new EstadisticasPorGrupoRoutes();
        return reg;
    }

    public static EstadisticasTutorRoutes initEstadisticasTutorRoutes() {
        EstadisticasTutorRoutes ret = new EstadisticasTutorRoutes();
        return ret;
    }
}
