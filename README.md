# Simulador de Cofrinhos com Spring Boot

Projeto desenvolvido para o desafio de Padrões de Projeto (Design Patterns) com Java e Spring Boot da **Digital Innovation One (DIO)**.

## Padrões de Projeto Utilizados
* **Singleton:** Gerenciado nativamente pelo Spring Framework através das anotações `@Service`, `@Component` e `@Autowired`.
* **Strategy:** Implementado pela interface `RendimentoStrategy` com as variações `RendimentoCdiStrategy` (rendimento CDI) e `RendimentoDolarStrategy` (rendimento em Dólar).
* **Facade:** Representado pela classe `CofrinhoService`, que centraliza a regra de escolha da estratégia de rendimento e a persistência no banco de dados.

## Tecnologias
* Java 17
* Spring Boot (Web & Data JPA)
* Banco de dados em memória H2

## Endpoints da API
* **`POST /cofrinhos`**: Cria um novo cofrinho aplicando a estratégia escolhida (`rendimentoCdiStrategy` ou `rendimentoDolarStrategy`).
* **`GET /cofrinhos`**: Lista todos os cofrinhos cadastrados.


## Protótipo Interativo (Frontend)
Acesse a simulação visual dos cofrinhos (Itaú, Avenue e dinheiro físico) rodando online:
🔗 [Simulador de Cofrinhos - Lovable](https://four-piggy-choco-coin.lovable.app)


