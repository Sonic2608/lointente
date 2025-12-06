package mx.com.ubam.isc.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.com.ubam.isc.usuarios.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
