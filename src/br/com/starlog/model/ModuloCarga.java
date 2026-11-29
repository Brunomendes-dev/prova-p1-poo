package br.com.starlog.model;

import java.util.ArrayList;
import java.util.List;

import br.com.starlog.exception.CapacidadeExcedidaException;

// Conteiner fisico de cargas com limite e relatorios analiticos via Streams
public class ModuloCarga {

    private String codigoModulo;
    private int capacidadeMaxima;
    private List<Carga> cargas = new ArrayList<>();

    public ModuloCarga(String codigoModulo, int capacidadeMaxima) {
        this.codigoModulo = codigoModulo;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    // RN02: dispara a excecao checada quando a capacidade e atingida/ultrapassada
    public void carregarCarga(Carga carga) throws CapacidadeExcedidaException {
        if (this.cargas.size() >= this.capacidadeMaxima) {
            throw new CapacidadeExcedidaException(
                    "Modulo '" + this.codigoModulo + "' atingiu a capacidade maxima de "
                            + this.capacidadeMaxima + " cargas.");
        }
        this.cargas.add(carga);
    }

    // RN05: metodos analiticos exclusivamente via Streams, sem for/while/if
    public double calcularSeguroTotal() {
        return this.cargas.stream()
                .mapToDouble(Carga::getValorSeguro)
                .sum();
    }

    public long contarCargasPorCategoria(String categoria) {
        return this.cargas.stream()
                .filter(c -> c.getCategoria().equalsIgnoreCase(categoria))
                .count();
    }

    public double calcularSeguroCargasPesadas(String categoria, double pesoMinimo) {
        return this.cargas.stream()
                .filter(c -> c.getCategoria().equalsIgnoreCase(categoria) && c.getPesoKg() > pesoMinimo)
                .mapToDouble(Carga::getValorSeguro)
                .sum();
    }

    public String getCodigoModulo() {
        return codigoModulo;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public List<Carga> getCargas() {
        return cargas;
    }
}
