package br.com.distribuidora.Service;

import br.com.distribuidora.Model.Insumo;
import br.com.distribuidora.Repository.InsumoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsumoService {

    @Autowired
    InsumoRepository insumoRepository;

    public Insumo cadastrarInsumo(@Valid Insumo insumo) {
        return insumoRepository.save(insumo);
    }

    public List<Insumo> listarInsumos() {
        return insumoRepository.findAll();
    }

    public Insumo buscarPorId(Long id) {
        return insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo não encontrado"));
    }


    public Insumo editarInsumo(Long id, @Valid Insumo insumoAtualizado) {
        Insumo insumoExistente = buscarPorId(id);

        insumoExistente.setNome(insumoAtualizado.getNome());
        insumoExistente.setCategoria(insumoAtualizado.getCategoria());
        insumoExistente.setTipo(insumoAtualizado.getTipo());
        insumoExistente.setTamanho(insumoAtualizado.getTamanho());
        insumoExistente.setMaterial(insumoAtualizado.getMaterial());
        insumoExistente.setQuantidadeEstoque(insumoAtualizado.getQuantidadeEstoque());
        insumoExistente.setEstoqueMinimo(insumoAtualizado.getEstoqueMinimo());
        insumoExistente.setDataValidade(insumoAtualizado.getDataValidade());

        return insumoRepository.save(insumoExistente);
    }

    public void deletarInsumo(Long id) {
        insumoRepository.deleteById(id);
    }
}
