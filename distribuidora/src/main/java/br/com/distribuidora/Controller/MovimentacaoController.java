package br.com.distribuidora.Controller;

import br.com.distribuidora.Model.Movimentacao;
import br.com.distribuidora.Service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    @Autowired
    private MovimentacaoService movimentacaoService;

    @PostMapping("/{insumoId}")
    public Movimentacao registrarMovimentacao(
            @RequestBody Movimentacao movimentacao, @PathVariable Long insumoId, Authentication authentication) {

        return movimentacaoService
                .registrarMovimentacao(movimentacao, insumoId, authentication.getName());
    }

    @GetMapping
    public List<Movimentacao> listarMovimentacoes() {

        return movimentacaoService.listarMovimentacoes();
    }
}
