class GruposService {
    async getAll() {
        try {
            const response = await httpClient.get(API_CONFIG.ENDPOINTS.GRUPOS.LIST);
            if (response.success) {
                if (Array.isArray(response.data)) {
                    return response.data.map(g => normalizeGrupo(g));
                }
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message);
        } catch (error) {
            console.error('Error al obtener grupos:', error);
            throw error;
        }
    }

    async getById(id) {
        try {
            const response = await httpClient.get(API_CONFIG.ENDPOINTS.GRUPOS.GET_BY_ID(id));
            if (response.success) {
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message);
        } catch (error) {
            console.error(`Error al obtener grupo ${id}:`, error);
            throw error;
        }
    }

    async getByDocente(idDocente) {
        try {
            const response = await httpClient.get(API_CONFIG.ENDPOINTS.GRUPOS.BY_DOCENTE(idDocente));
            if (response.success) {
                if (Array.isArray(response.data)) return response.data.map(g => normalizeGrupo(g));
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message);
        } catch (error) {
            console.error(`Error al obtener grupos del docente ${idDocente}:`, error);
            throw error;
        }
    }

    async getByPeriodo(idPeriodo) {
        try {
            const response = await httpClient.get(API_CONFIG.ENDPOINTS.GRUPOS.BY_PERIODO(idPeriodo));
            if (response.success) {
                if (Array.isArray(response.data)) return response.data.map(g => normalizeGrupo(g));
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message);
        } catch (error) {
            console.error(`Error al obtener grupos del periodo ${idPeriodo}:`, error);
            throw error;
        }
    }

    async create(grupo) {
        try {
            const payload = {
                nombre: grupo.nombre?.trim(),
                grado: Number(grupo.grado),
                idPeriodo: Number(grupo.idPeriodo),
                idDocente: Number(grupo.idDocente)
            };
            const response = await httpClient.post(API_CONFIG.ENDPOINTS.GRUPOS.CREATE, payload);
            if (response.success) {
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message || 'Error al crear grupo');
        } catch (error) {
            console.error('Error al crear grupo:', error);
            throw error;
        }
    }

    async update(id, grupo) {
        try {
            const payload = {
                nombre: grupo.nombre?.trim(),
                grado: Number(grupo.grado),
                idPeriodo: Number(grupo.idPeriodo),
                idDocente: Number(grupo.idDocente)
            };
            const response = await httpClient.put(API_CONFIG.ENDPOINTS.GRUPOS.UPDATE(id), payload);
            if (response.success) {
                return normalizeGrupo(response.data);
            }
            throw new Error(response.message || `Error al actualizar grupo ${id}`);
        } catch (error) {
            console.error(`Error al actualizar grupo ${id}:`, error);
            throw error;
        }
    }

    async delete(id) {
        try {
            const response = await httpClient.delete(API_CONFIG.ENDPOINTS.GRUPOS.DELETE(id));
            return response.success;
        } catch (error) {
            console.error(`Error al eliminar grupo ${id}:`, error);
            throw error;
        }
    }

    validate(grupo) {
        const errors = [];
        if (!grupo.nombre || grupo.nombre.trim() === '') errors.push('El nombre del grupo es requerido');
        if (!grupo.grado || grupo.grado < 1 || grupo.grado > 6) errors.push('El grado debe ser un número entre 1 y 6');
        if (!grupo.idPeriodo || isNaN(Number(grupo.idPeriodo))) errors.push('El periodo es requerido y debe ser válido');
        if (!grupo.idDocente || isNaN(Number(grupo.idDocente))) errors.push('El docente es requerido y debe ser válido');
        return { isValid: errors.length === 0, errors };
    }
}

// Helper: normaliza estructura de grupo
function normalizeGrupo(g) {
    if (!g || typeof g !== 'object') return g;
    const out = { ...g };

    // id
    out.id = out.idGrupo;

    // normalizar idPeriodo y idDocente
    if (out.idPeriodo && typeof out.idPeriodo === 'object') {
        out.idPeriodo = out.idPeriodo.idPeriodo || out.idPeriodo.id;
    }
    if (out.idDocente && typeof out.idDocente === 'object') {
        out.idDocente.id = out.idDocente.id_usuario || out.idDocente.id;
    }

    return out;
}

// Instancia global
const gruposService = new GruposService();
if (typeof module !== 'undefined' && module.exports) {
    module.exports = { GruposService, gruposService };
}
