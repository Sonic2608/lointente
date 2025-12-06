package mx.com.ubam.isc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.ubam.isc.repositorio.UsuarioRepository;
import mx.com.ubam.isc.usuarios.Usuario;

@Service
public class Servicio {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public void guardar(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}