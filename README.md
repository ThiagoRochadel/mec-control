# 🛠️ Mec Control - Sistema de Gerenciamento de Ordens de Serviço

O **Mec Control** é uma API REST desenvolvida para otimizar o fluxo de trabalho e o gerenciamento de Ordens de Serviço (O.S.) em oficinas mecânicas de veículos leves, inspirado no modelo de negócios da *Mecânica TopLider*. 

O projeto foi construído utilizando a arquitetura NoSQL para garantir alta performance, flexibilidade no armazenamento de dados e escalabilidade.

---

## 🚀 Principais Regras de Negócio Implementadas

* **Ciclo de Vida Automatizado da O.S.:** O sistema gerencia os estados da Ordem de Serviço transitando entre `ABERTA`, `EM_ANDAMENTO` e `CONCLUIDA`.
* **Linha do Tempo Auditável:** Registro automático de data/hora nos bastidores para cada movimentação de status (`dataAbertura`, `dataEmAndamento` e `dataFechamento`), permitindo o cálculo exato do tempo de pátio do veículo.
* **Múltiplos Mecânicos por Serviço:** Suporte nativo a arrays de operadores, permitindo que dois ou mais mecânicos trabalhem simultaneamente na mesma O.S.
* **Múltiplos Veículos por Cliente:** Estrutura orientada a documentos que permite vincular diversos veículos a um único CPF/CNPJ de forma totalmente independente e histórica.
* **Cálculo Automático de Valores:** O back-end processa a quantidade e o valor unitário de cada item/serviço inserido, gerando o valor total de cada item e a soma total da O.S. de forma dinâmica.

---

## 🏗️ Arquitetura e Tecnologias Utilizadas

* **Linguagem:** Java 17
* **Framework Principal:** Spring Boot 3.x
  * *Spring Web* (Criação das rotas RESTful)
  * *Spring Data MongoDB* (Persistência e comunicação com o banco de dados)
* **Banco de Dados:** MongoDB (Banco orientado a documentos, eliminando a necessidade de `JOINs` complexos através do uso de documentos embutidos/aninhados).
* **Testes de API:** Postman

---

## 📊 Estrutura de Dados (NoSQL Document Model)

Diferente do modelo relacional clássico (SQL), o Mec Control utiliza a estratégia de **Documentos Embutidos**, agregando o Cliente, o Veículo e a lista de Itens de Serviço diretamente dentro do documento da Ordem de Serviço. Isso otimiza o tempo de leitura e elimina custos de processamento com relacionamentos.

### Exemplo de Documento Guardado no MongoDB:
```json
{
  "_id": "6a25b672f1f1bd36e39b226c",
  "numeroOS": "OS-1708056434680",
  "dataAbertura": "2026-06-07T18:20:34.680+00:00",
  "dataEmAndamento": "2026-06-07T18:35:12.110+00:00",
  "dataFechamento": "2026-06-07T18:58:20.352+00:00",
  "status": "CONCLUIDA",
  "cliente": {
    "nome": "Marcos Almeida",
    "cpfCnpj": "111.222.333-44",
    "telefone": "(48) 98888-5555",
    "email": "marcos@oficina.com"
  },
  "veiculo": {
    "placa": "MEC2J26",
    "modelo": "Civic 2.0",
    "marca": "Honda",
    "ano": 2019,
    "cor": "Cinza"
  },
  "itens": [
    {
      "descricao": "Jogo de Pastilhas de Freio",
      "quantidade": 1,
      "valorUnitario": 240.0,
      "valorTotal": 240.0
    }
  ],
  "mecanicos": [
    "Mecânico Pedro Silva",
    "Mecânico João Souza"
  ],
  "valorTotalOS": 240.0,
  "observacoesMecanico": "Cliente relatou pedal borrachudo. Feita a troca das pastilhas."
}

```

---

## 🛣️ Endpoints da API (Rotas)

| Método | Endpoint | Descrição |
| --- | --- | --- |
| **POST** | `/api/ordens-servico` | Cria uma nova O.S. (Gera número, data de abertura e calcula totais) |
| **GET** | `/api/ordens-servico` | Lista todas as Ordens de Serviço cadastradas |
| **GET** | `/api/ordens-servico/{id}` | Busca uma O.S. específica pelo ID do MongoDB |
| **PUT** | `/api/ordens-servico/{id}` | Atualiza todos os dados de uma O.S. |
| **PUT** | `/api/ordens-servico/{id}/finalizar` | Finaliza a O.S., mudando o status para `CONCLUIDA` e gravando a data de fechamento |
| **PATCH** | `/api/ordens-servico/{id}` | Atualização parcial (usado para alterar status para `EM_ANDAMENTO` e injetar a data correspondente) |
| **DELETE** | `/api/ordens-servico/{id}` | Remove uma O.S. do sistema |

---

## 🛠️ Como Executar o Projeto

1. **Clonar o Repositório:**
```bash
git clone [https://github.com/seu-usuario/mec-control.git](https://github.com/seu-usuario/mec-control.git)

```


2. **Configurar o Banco de Dados:**
* Certifique-se de que o **MongoDB** está rodando localmente na porta padrão (`localhost:27017`).
* A API criará automaticamente o banco de dados `mec_control_db` e a coleção `ordens_servico`.


3. **Executar a Aplicação:**
* Abra o projeto no **IntelliJ IDEA**.
* Aguarde o download das dependências do Maven.
* Execute a classe principal `MeccontrolApplication.java`.


4. **Testar as Rotas:**
* Importe a collection do projeto no **Postman** e aponte para `http://localhost:8080`.



---

## 👥 Integrantes da Equipe

Projeto desenvolvido como requisito avaliativo para o Projeto Integrador do curso Programa Jovem Programador do Senac SC, por:

* **Juliana França Mendes**
* **Tais Sangaletti**
* **Thiago**

```

```