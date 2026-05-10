package br.com.distribuidora.Service;

import br.com.distribuidora.Enums.TipoMovimentacao;
import br.com.distribuidora.Model.Insumo;
import br.com.distribuidora.Model.Movimentacao;
import br.com.distribuidora.Model.Usuario;
import br.com.distribuidora.Repository.InsumoRepository;
import br.com.distribuidora.Repository.MovimentacaoRepository;
import br.com.distribuidora.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimentacaoService {

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    @Autowired
    private InsumoRepository insumoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Movimentacao registrarMovimentacao(
            Movimentacao movimentacao,
            Long insumoId,
            String login) {

        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        Insumo insumo = insumoRepository.findById(insumoId)
                .orElseThrow(() ->
                        new RuntimeException("Insumo não encontrado"));

        if (movimentacao.getTipoMovimentacao() == TipoMovimentacao.SAIDA) {

            if (insumo.getQuantidadeEstoque()
                    < movimentacao.getQuantidade()) {

                throw new RuntimeException("Estoque insuficiente");
            }

            insumo.setQuantidadeEstoque(
                    insumo.getQuantidadeEstoque()
                            - movimentacao.getQuantidade()
            );
        }

        if (movimentacao.getTipoMovimentacao() == TipoMovimentacao.ENTRADA) {

            insumo.setQuantidadeEstoque(
                    insumo.getQuantidadeEstoque()
                            + movimentacao.getQuantidade()
            );
        }

        insumoRepository.save(insumo);

        movimentacao.setUsuario(usuario);

        movimentacao.setInsumo(insumo);

        movimentacao.setDataMovimentacao(LocalDateTime.now());

        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listarMovimentacoes() {
        return movimentacaoRepository.findAll();
    }
}