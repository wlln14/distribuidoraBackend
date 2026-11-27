
package br.com.distribuidora.Role;

import br.com.distribuidora.Enums.TipoUsuario;
import br.com.distribuidora.Model.Usuario;
import br.com.distribuidora.Repository.UsuarioRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner criarAdmin(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            boolean existeAdmin = usuarioRepository
                    .existsByTipoUsuario(
                            TipoUsuario.ADMIN
                    );

            if (!existeAdmin) {

                Usuario admin = new Usuario();

                admin.setNome("Administrador");
                admin.setLogin("admin");
                admin.setSenha(
                        passwordEncoder.encode("123456")
                );
                admin.setTipoUsuario(
                        TipoUsuario.ADMIN
                );

                usuarioRepository.save(admin);

                System.out.println(
                        "ADMIN inicial criado com sucesso!"
                );

            } else {
                System.out.println(
                        "ADMIN já existe no banco."
                );
            }
        };
    }
}
