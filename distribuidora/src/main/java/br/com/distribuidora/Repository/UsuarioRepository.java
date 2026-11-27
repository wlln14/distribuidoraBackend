package br.com.distribuidora.Repository;

import br.com.distribuidora.Enums.TipoUsuario;
import br.com.distribuidora.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByLogin(String login);

    boolean existsByTipoUsuario(TipoUsuario tipoUsuario);
}
