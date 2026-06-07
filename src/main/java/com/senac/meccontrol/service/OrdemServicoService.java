package com.senac.meccontrol.service;

import com.senac.meccontrol.model.OrdemServico;
import com.senac.meccontrol.repository.OrdemServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class OrdemServicoService {

    @Autowired
    private OrdemServicoRepository repository;

    // Criar Ordem de Serviço
    public OrdemServico criarOS(OrdemServico os) {
        os.setNumeroOS("OS-" + System.currentTimeMillis());
        os.setDataAbertura(LocalDateTime.now());
        os.setStatus("ABERTA");
        calcularValorTotal(os);
        return repository.save(os);
    }

    // Listar Todas
    public List<OrdemServico> listarTodas() {
        return repository.findAll();
    }

    // Buscar por ID
    public Optional<OrdemServico> buscarPorId(String id) {
        return repository.findById(id);
    }

    // Buscar por Placa
    public List<OrdemServico> buscarPorPlaca(String placa) {
        return repository.findByVeiculoPlaca(placa);
    }

    // Buscar por CPF/CNPJ
    public List<OrdemServico> buscarPorCpfCnpj(String cpfCnpj) {
        return repository.findByClienteCpfCnpj(cpfCnpj);
    }

    // Buscar por Status
    public List<OrdemServico> buscarPorStatus(String status) {
        return repository.findByStatus(status);
    }

    // Alterar/Atualizar uma O.S. existente (PUT completo)
    public OrdemServico atualizarOS(String id, OrdemServico osAtualizada) {
        return repository.findById(id).map(osExistente -> {
            osExistente.setCliente(osAtualizada.getCliente());
            osExistente.setVeiculo(osAtualizada.getVeiculo());
            osExistente.setItens(osAtualizada.getItens());
            osExistente.setObservacoesMecanico(osAtualizada.getObservacoesMecanico());
            osExistente.setStatus(osAtualizada.getStatus());

            calcularValorTotal(osExistente);
            return repository.save(osExistente);
        }).orElseThrow(() -> new RuntimeException("Ordem de Serviço não encontrada para atualizar!"));
    }

    // Rota para finalizar a O.S. (PUT específico que estávamos tentando rodar)
    public OrdemServico finalizarOS(String id) {
        return repository.findById(id).map(os -> {
            os.setStatus("CONCLUIDA");
            os.setDataFechamento(LocalDateTime.now());
            return repository.save(os);
        }).orElseThrow(() -> new RuntimeException("Ordem de Serviço não encontrada para finalizar!"));
    }

    // Atualização Parcial (PATCH corrigido com letras minúsculas)
    public OrdemServico atualizarParcialOS(String id, Map<String, Object> camposAtualizados) {
        return repository.findById(id).map(osExistente -> {

            if (camposAtualizados.containsKey("status")) {
                osExistente.setStatus((String) camposAtualizados.get("status"));
            }

            if (camposAtualizados.containsKey("observacoesMecanico")) {
                osExistente.setObservacoesMecanico((String) camposAtualizados.get("observacoesMecanico"));
            }

            if (camposAtualizados.containsKey("dataFechamento")) {
                osExistente.setDataFechamento(LocalDateTime.parse((String) camposAtualizados.get("dataFechamento")));
            }

            if (camposAtualizados.containsKey("veiculo")) {
                Map<String, Object> dadosVeiculo = (Map<String, Object>) camposAtualizados.get("veiculo");
                if (osExistente.getVeiculo() != null && dadosVeiculo.containsKey("cor")) {
                    osExistente.getVeiculo().setCor((String) dadosVeiculo.get("cor"));
                }
            }

            return repository.save(osExistente);
        }).orElseThrow(() -> new RuntimeException("Ordem de Serviço não encontrada para atualização parcial!"));
    }

    // Deletar O.S.
    public void deletarOS(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Ordem de Serviço não encontrada para exclusão!");
        }
        repository.deleteById(id);
    }

    // Método auxiliar para calcular valor total
    private void calcularValorTotal(OrdemServico os) {
        if (os.getItens() != null) {
            double total = os.getItens().stream()
                    .mapToDouble(item -> {
                        double itemTotal = item.getQuantidade() * item.getValorUnitario();
                        item.setValorTotal(itemTotal);
                        return itemTotal;
                    }).sum();
            os.setValorTotalOS(total);
        } else {
            os.setValorTotalOS(0.0);
        }
    }
}