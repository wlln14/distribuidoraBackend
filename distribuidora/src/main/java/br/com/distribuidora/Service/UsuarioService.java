package br.com.distribuidora.Service;

import br.com.distribuidora.DTO.LoginDTO;
import br.com.distribuidora.Model.Insumo;
import br.com.distribuidora.Model.Usuario;
import br.com.distribuidora.Repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder hash;

    public UsuarioService (UsuarioRepository usuarioRepository, PasswordEncoder hash) {
        this.usuarioRepository = usuarioRepository;
        this.hash = hash;
    }

    public Usuario cadastrar(Usuario usuario) {
        usuario.setSenha(hash.encode((usuario.getSenha())));
        return usuarioRepository.save(usuario);
    }

    public Usuario login(LoginDTO dto) {

        Usuario usuario = usuarioRepository
                .findByLogin(dto.getLogin())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        if (!hash.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Senha inválida");
        }

        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
    }

    public Usuario editarUsuario(Long id, Usuario usuarioAtualizado) {
        Usuario usuarioExistente = buscarPorId(id);

        if (usuarioAtualizado.getNome() != null) {
            usuarioExistente.setNome(usuarioAtualizado.getNome());
        }

        if (usuarioAtualizado.getSenha() != null
                && !usuarioAtualizado.getSenha().isBlank()) {
            usuarioExistente.setSenha(hash.encode(usuarioAtualizado.getSenha()));
        }

        if (usuarioAtualizado.getLogin() != null) {
            usuarioExistente.setLogin(usuarioAtualizado.getLogin());
        }

        if (usuarioAtualizado.getTipoUsuario() != null) {
            usuarioExistente.setTipoUsuario(usuarioAtualizado.getTipoUsuario());
        }

        return usuarioRepository.save(usuarioExistente);
    }

    public void deletarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
