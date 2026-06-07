package com.senac.meccontrol.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "ordens_servico") // Nome da coleção no Mongo
public class OrdemServico {

    @Id
    private String id;
    private String numeroOS;
    private LocalDateTime dataAbertura;
    private LocalDateTime dataFechamento;
    private String status; // ABERTA, EM_ANDAMENTO, CONCLUIDA

    private Cliente cliente; // Embutido
    private Veiculo veiculo; // Embutido
    private List<ItemServico> itens; // Lista embutida

    private double valorTotalOS;
    private String observacoesMecanico;

    public OrdemServico() {
        this.dataAbertura = LocalDateTime.now();
        this.status = "ABERTA";
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNumeroOS() { return numeroOS; }
    public void setNumeroOS(String numeroOS) { this.numeroOS = numeroOS; }

    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalDateTime getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDateTime dataFechamento) { this.dataFechamento = dataFechamento; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }

    public List<ItemServico> getItens() { return itens; }
    public void setItens(List<ItemServico> itens) { this.itens = itens; }

    public double getValorTotalOS() { return valorTotalOS; }
    public void setValorTotalOS(double valorTotalOS) { this.valorTotalOS = valorTotalOS; }

    public String getObservacoesMecanico() { return observacoesMecanico; }
    public void setObservacoesMecanico(String observacoesMecanico) { this.observacoesMecanico = observacoesMecanico; }
}
