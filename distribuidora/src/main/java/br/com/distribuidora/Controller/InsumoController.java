package br.com.distribuidora.Controller;

import br.com.distribuidora.Model.Insumo;
import br.com.distribuidora.Service.InsumoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
public class InsumoController {

    @Autowired
    InsumoService insumoService;

    @PostMapping
    public Insumo cadastrarInsumo(@Valid @RequestBody Insumo insumo) {
        return insumoService.cadastrarInsumo(insumo);
    }

    @GetMapping
    public List<Insumo> listarInsumos() {
        return insumoService.listarInsumos();
    }

    @GetMapping("/{id}")
    public Insumo buscarPorId(@PathVariable Long id) {
        return insumoService.buscarPorId(id);
    }

    @PatchMapping("/editar/{id}")
    public Insumo editarInsumo(@PathVariable Long id, @Valid @RequestBody Insumo insumo) {
        return insumoService.editarInsumo(id, insumo);
    }

    @DeleteMapping("/deletar/{id}")
    public void deletarInsumo(@PathVariable Long id) {
        insumoService.deletarInsumo(id);
    }
}
