package br.com.starlog.model;

import java.util.HashMap;
import java.util.Map;

// RN04: indexacao associativa com Map para busca O(1)
public class BaseLancamento {

    private Map<String, ModuloCarga> modulos = new HashMap<>();

    public BaseLancamento() {
    }

    public void cadastrarModulo(ModuloCarga modulo) {
        this.modulos.put(modulo.getCodigoModulo(), modulo);
    }

    public ModuloCarga buscarModulo(String codigoModulo) {
        return this.modulos.get(codigoModulo);
    }

    public Map<String, ModuloCarga> getModulos() {
        return modulos;
    }
}
