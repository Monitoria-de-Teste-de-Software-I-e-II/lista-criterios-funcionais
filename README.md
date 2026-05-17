
# Lista de Exercícios — Teste de Software I (UFRN/IMD)

Repositório com as implementações e testes unitários da lista de exercícios da disciplina **Teste de Software I**, com foco em **critérios funcionais**, **particionamento do domínio de entrada** e **análise de valor limite**.

## Objetivo

Aplicar as técnicas de **particionamento de equivalência** e **valores limite** para:

- identificar partições válidas e inválidas;
- derivar casos de teste representativos;
- aumentar a cobertura de cenários e fronteiras;
- evidenciar falhas de implementação por meio de testes unitários.

## Estrutura do projeto

- `src/main/java`: implementações (serviços/métodos) relacionados às questões
- `src/test/java`: testes unitários para as implementações
- `pom.xml`: configuração do projeto Maven (inclui JUnit 5)

## Como importar o projeto e executar na sua ide favorita

1. Clone ou baixe este repositório.
```bash
git clone https://github.com/Monitoria-de-Teste-de-Software-I-e-II/lista-criterios-funcionais.git
```

- [IntelliJ IDEA](./docs/intellij-idea.md)
- [Eclipse](./docs/eclipe.md)
- [VSCode](./docs/vs-code.md)

## Questões + código relacionado

### Q1 — Conceitual

### Q2 — Cadastro de drones (conceitual)

### Q3 — Cálculo de frete da Shopee

[LogisticaShopee.java](src/main/java/br/ufrn/dimap/shopee/LogisticaShopee.java) | [LogisticaShopeeTest.java](src/test/java/br/ufrn/dimap/shopee/LogisticaShopeeTest.java)

### Q4 — Sistema de microcrédito (montante em 24 meses)

[BancoComunitarioService.java](src/main/java/br/ufrn/dimap/bancocomunitario/BancoComunitarioService.java) | [BancoComunitarioServiceTest.java](src/test/java/br/ufrn/dimap/bancocomunitario/BancoComunitarioServiceTest.java)

### Q5 — Sistema de reserva de hotel

[HotelReservaService.java](src/main/java/br/ufrn/dimap/hotel/HotelReservaService.java) | [HotelReservaServiceTest.java](src/test/java/br/ufrn/dimap/hotel/HotelReservaServiceTest.java)

### Q6 — Sistema de streaming

[StreamingService.java](src/main/java/br/ufrn/dimap/streaming/StreamingService.java) | [StreamingServiceTest.java](src/test/java/br/ufrn/dimap/streaming/StreamingServiceTest.java)

### Q7 — Sistema de cobrança de estacionamento

[EstacionamentoService.java](src/main/java/br/ufrn/dimap/estacionamento/EstacionamentoService.java) | [EstacionamentoServiceTest.java](src/test/java/br/ufrn/dimap/estacionamento/EstacionamentoServiceTest.java)

### Q8 — Cálculo de taxa de entrega

[TaxaEntregaService.java](src/main/java/br/ufrn/dimap/delivery/TaxaEntregaService.java) | [TaxaEntregaServiceTest.java](src/test/java/br/ufrn/dimap/delivery/TaxaEntregaServiceTest.java)

### Q9 — Desconto progressivo em loja de maquiagem

[DescontoService.java](src/main/java/br/ufrn/dimap/maquiagem/DescontoService.java) | [DescontoServiceTest.java](src/test/java/br/ufrn/dimap/maquiagem/DescontoServiceTest.java)

### Q10 — Classificação de casos de teste (conceitual)
