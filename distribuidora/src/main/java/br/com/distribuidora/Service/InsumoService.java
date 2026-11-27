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


    public Insumo editarInsumo(Long id, Insumo insumoAtualizado) {
        Insumo insumoExistente = buscarPorId(id);

        if (insumoAtualizado.getNome() != null) {
            insumoExistente.setNome(insumoAtualizado.getNome());
        }

        if (insumoAtualizado.getTamanho() != null) {
            insumoExistente.setTamanho(insumoAtualizado.getTamanho());
        }

        if (insumoAtualizado.getCategoria() != null) {
            insumoExistente.setCategoria(insumoAtualizado.getCategoria());
        }

        if (insumoAtualizado.getTipo() != null) {
            insumoExistente.setTipo(insumoAtualizado.getTipo());
        }

        if (insumoAtualizado.getMaterial() != null) {
            insumoExistente.setMaterial(insumoAtualizado.getMaterial());
        }

        if (insumoAtualizado.getQuantidadeEstoque() != null) {
            insumoExistente.setQuantidadeEstoque(insumoAtualizado.getQuantidadeEstoque());
        }

        if (insumoAtualizado.getEstoqueMinimo() != null) {
            insumoExistente.setEstoqueMinimo(insumoAtualizado.getEstoqueMinimo());
        }

        if (insumoAtualizado.getDataValidade() != null) {
            insumoExistente.setDataValidade(insumoAtualizado.getDataValidade());
        }


        return insumoRepository.save(insumoExistente);
    }

    public void deletarInsumo(Long id) {
        insumoRepository.deleteById(id);
    }
}
