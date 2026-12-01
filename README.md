# Baozi Store — API REST
Projeto acadêmico de Desenvolvimento Web Back End. Java 17+, Spring Boot, Spring Data JPA, H2 e JSON. Arquitetura MVC (model, repository, controller).

## Executar no Windows
1. Instale JDK 17 ou 21 e Maven 3.9, ou abra o pom.xml no IntelliJ IDEA e use o Maven integrado. Instale Postman.
2. No terminal, dentro desta pasta, execute `mvn spring-boot:run`. No IntelliJ, também pode executar a classe BaoziStoreApplication.
3. Aguarde o servidor iniciar na porta 8080. H2 cria o banco em `data/baozi.mv.db` automaticamente. Console opcional: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:file:./data/baozi`, usuário `sa`, senha vazia).
4. Importe `postman/BaoziStore.postman_collection.json`. A variável nomeCliente já está preenchida com o nome e RU solicitados.
5. Execute as 12 requisições individualmente, na ordem apresentada. Os POSTs armazenam IDs automaticamente nas variáveis da coleção. Tire um print real de cada resposta (URL, método, status e corpo). Nos DELETEs, o corpo vazio é esperado (204). Exclua pedido antes do cliente e do produto.
6. Publique esta pasta em um repositório GitHub, sem a pasta data, e copie o link para o relatório. Preencha nome, RU, curso, cidade e os prints no documento; exporte para PDF.

## Endpoints
Para cada recurso `/api/clientes`, `/api/produtos` e `/api/pedidos`: POST (201), GET geral (200), GET /{id} (200 ou 404), DELETE /{id} (204 ou 404). PUT é opcional no enunciado e não foi implementado.

Pedido usa duas chaves estrangeiras JPA (ManyToOne), expostas na API como clienteId e produtoId. Estoque representa disponibilidade (booleano), não quantidade. O sistema rejeita pedido com produto indisponível e quantidade não positiva.

## Verificação
O código foi preparado, mas não compilado nem executado no ambiente de geração, que não possui Maven/dependências. Os prints e a publicação devem ser feitos de verdade antes da entrega.

## Atalho de automacao Windows
- INICIAR.bat inicia a API se Java e Maven estiverem no PATH. Mantenha a janela aberta.
- TESTAR.bat executa as 12 chamadas HTTP reais e registra status e corpos em arquivos locais. Exclui somente os registros criados por essa execucao. Esses logs nao substituem os prints do Postman.
- No Postman, importe a colecao JSON, abra a colecao e escolha Run (Collection Runner), execute na ordem original e capture os resultados reais. Para prints detalhados, execute cada requisicao individualmente na ordem original.
- Os scripts Windows foram preparados, mas nao executados neste ambiente.
