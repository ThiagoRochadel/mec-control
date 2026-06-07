package com.senac.meccontrol.repository;

import com.senac.meccontrol.model.OrdemServico;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrdemServicoRepository extends MongoRepository<OrdemServico, String> {

    List<OrdemServico> findByVeiculoPlaca(String placa);

    // NOVO: Busca todas as OSs de um cliente específico pelo CPF/CNPJ
    List<OrdemServico> findByClienteCpfCnpj(String cpfCnpj);

    // NOVO: Busca todas as OSs por Status (ex: todas "ABERTA" ou "CONCLUIDA")
    List<OrdemServico> findByStatus(String status);
}
