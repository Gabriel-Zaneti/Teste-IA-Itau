# 🛒 Sistema de Checkout com Design Patterns em Java Puro

Projeto prático desenvolvido para consolidar a aplicação de **Padrões de Projeto (Design Patterns)** em Java puro, simulando o processamento de pedidos e regras de pagamento de um e-commerce.

---

## 🎯 Padrões Aplicados

| Padrão | Categoria | Implementação | Problema Resolvido |
| :--- | :--- | :--- | :--- |
| **Strategy** | Comportamental | `EstrategiaPagamento`, `PagamentoPix`, `PagamentoCartao`, `PagamentoBoleto` | Elimina condicionais extensas (`if/else`) ao encapsular diferentes regras de cálculo de desconto e taxa em classes intercambiáveis. |
| **Singleton** | Criacional | `RegistroPedidos` | Garante uma única instância centralizada em memória para armazenar e consultar o histórico de pedidos da aplicação. |
| **Facade** | Estrutural | `CheckoutFacade` | Fornece uma interface única e simplificada para o cliente (`Main`), orquestrando validação, cálculo de pagamento e registro no histórico. |

---

## 🚀 Como Executar

1. Clone este repositório:
   ```bash
   git clone https://github.com
   ```
2. Compile o arquivo Java:
   ```bash
   javac Main.java
   ```
3. Execute o programa:
   ```bash
   java Main
   ```

---

## 💻 Exemplo de Saída

```text
Pedido aprovado -> Cliente: Ana Silva | Original: R\$ 200,00 | Método: PIX (10% de desconto) | Final: R\$ 180,00
Pedido aprovado -> Cliente: Carlos Souza | Original: R\$ 200,00 | Método: Cartão de Crédito (+5% de taxa) | Final: R\$ 210,00
Pedido aprovado -> Cliente: Mariana Lima | Original: R\$ 200,00 | Método: Boleto Bancário (valor integral) | Final: R\$ 200,00

=== Histórico Centralizado (Singleton) ===
Cliente: Ana Silva | Original: R\$ 200,00 | Método: PIX (10% de desconto) | Final: R\$ 180,00
Cliente: Carlos Souza | Original: R\$ 200,00 | Método: Cartão de Crédito (+5% de taxa) | Final: R\$ 210,00
Cliente: Mariana Lima | Original: R\$ 200,00 | Método: Boleto Bancário (valor integral) | Final: R\$ 200,00
```
