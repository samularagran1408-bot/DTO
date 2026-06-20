package com.ejemplo.usuarios.controller;

import com.ejemplo.usuarios.dto.UsuarioRequestDTO;
import com.ejemplo.usuarios.dto.UsuarioResponseDTO;
import com.ejemplo.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService = null;

    /**
     * POST /api/usuarios
     * Registrar nuevo usuario
     */
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> registrarUsuario(@Valid @RequestBody UsuarioRequestDTO registroDTO) {
        UsuarioResponseDTO usuarioCreado = usuarioService.registrarUsuario(registroDTO);
        return new ResponseEntity<>(usuarioCreado, HttpStatus.CREATED);
    }

    /**
     * GET /api/usuarios
     * Listar todos los usuarios (SIN contraseña)
     */
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        List<UsuarioResponseDTO> usuarios = usuarioService.listarUsuarios();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    /**
     * GET /api/usuarios/{id}
     * Obtener usuario por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuario(@PathVariable Long id) {
        UsuarioResponseDTO usuario = usuarioService.obtenerUsuarioPorId(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    /**
     * GET /api/usuarios/correo/{correo}
     * Obtener usuario por correo
     */
    @GetMapping("/correo/{correo}")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorCorreo(@PathVariable String correo) {
        UsuarioResponseDTO usuario = usuarioService.obtenerUsuarioPorCorreo(correo);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    /**
     * DELETE /api/usuarios/{id}
     * Eliminar usuario
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * PATCH /api/usuarios/{id}/desactivar
     * Desactivar usuario
     */
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivarUsuario(@PathVariable Long id) {
        usuarioService.desactivarUsuario(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    /**
     * PATCH /api/usuarios/{id}/activar
     * Activar usuario
     */
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activarUsuario(@PathVariable Long id) {
        usuarioService.activarUsuario(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}