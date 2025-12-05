package org.sicali.services;

import org.sicali.models.Usuario;
import org.sicali.repositories.UsuarioRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class UsuarioService {
    private UsuarioRepository usuarioRepository;

    public UsuarioService(Connection connection) {
        this.usuarioRepository = new UsuarioRepository(connection);
    }

    public Usuario crearUsuario(Usuario usuario) throws SQLException {
        validarUsuario(usuario);
        return usuarioRepository.crear(usuario);
    }

    public Usuario obtenerUsuarioPorId(int id) throws SQLException {
        Usuario usuario = usuarioRepository.obtenerPorId(id);
        if (usuario == null) {
            throw new SQLException("Usuario no encontrado con id: " + id);
        }
        return usuario;
    }

    public List<Usuario> obtenerTodosUsuarios() throws SQLException {
        return usuarioRepository.obtenerTodos();
    }

    public void actualizarUsuario(Usuario usuario) throws SQLException {
        validarUsuario(usuario);
        usuarioRepository.actualizar(usuario);
    }

    public void eliminarUsuario(int id) throws SQLException {
        usuarioRepository.eliminar(id);
    }

    /**
     * Obtiene todos los usuarios que coinciden con un rol específico.
     * Este método realiza una búsqueda en memoria después de obtener todos los usuarios,
     * lo que puede ser ineficiente con grandes volúmenes de datos.
     * Considere optimizar con una consulta directa a base de datos filtrada por rol.
     * 
     * @param rol el rol a filtrar entre los usuarios
     * @return lista de usuarios que coinciden con el rol especificado
     * @throws SQLException si ocurre un error en la consulta a base de datos
     */
    public List<Usuario> obtenerUsuariosPorRol(String rol) throws SQLException {
        List<Usuario> usuarios = usuarioRepository.obtenerTodos();
        usuarios.removeIf(u -> !u.getRol().equals(rol));
        return usuarios;
    }

    /**
     * Valida que los campos críticos del usuario no sean nulos ni vacíos.
     * Verifica nombre, nombre de usuario, contraseña y rol como campos obligatorios.
     * Esta validación es una primera línea de defensa que debe complementarse con
     * validación en base de datos y restricciones a nivel de esquema.
     * 
     * @param usuario el usuario a validar
     * @throws SQLException si algún campo obligatorio está vacío o nulo
     */
    private void validarUsuario(Usuario usuario) throws SQLException {
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
            throw new SQLException("El nombre del usuario es requerido");
        }
        if (usuario.getUsuario() == null || usuario.getUsuario().trim().isEmpty()) {
            throw new SQLException("El nombre de usuario es requerido");
        }
        if (usuario.getPassword() == null || usuario.getPassword().trim().isEmpty()) {
            throw new SQLException("La contraseña es requerida");
        }
        if (usuario.getRol() == null || usuario.getRol().trim().isEmpty()) {
            throw new SQLException("El rol es requerido");
        }
    }
}