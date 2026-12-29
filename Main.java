import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    // =========================================================================
    // 1. PADRÃO STRATEGY: Encapsula diferentes regras de cálculo de pagamento
    // =========================================================================
    interface EstrategiaPagamento {
        double calcularValorFinal(double valorBase);
        String getNomeMetodo();
    }

    static class PagamentoPix implements EstrategiaPagamento {
        @Override
        public double calcularValorFinal(double valorBase) {
            return valorBase * 0.90; // 10% de desconto no PIX
        }

        @Override
        public String getNomeMetodo() {
            return "PIX (10% de desconto)";
        }
    }

    static class PagamentoCartao implements EstrategiaPagamento {
        @Override
        public double calcularValorFinal(double valorBase) {
            return valorBase * 1.05; // 5% de acréscimo operacional
        }

        @Override
        public String getNomeMetodo() {
            return "Cartão de Crédito (+5% de taxa)";
        }
    }

    static class PagamentoBoleto implements EstrategiaPagamento {
        @Override
        public double calcularValorFinal(double valorBase) {
            return valorBase; // Sem desconto e sem taxa
        }

        @Override
        public String getNomeMetodo() {
            return "Boleto Bancário (valor integral)";
        }
    }

    // =========================================================================
    // 2. PADRÃO SINGLETON: Instância única para armazenar o histórico de pedidos
    // =========================================================================
    static class RegistroPedidos {
        private static RegistroPedidos instancia;
        private final List<String> historico = new ArrayList<>();

        private RegistroPedidos() {
        }

        public static synchronized RegistroPedidos getInstancia() {
            if (instancia == null) {
                instancia = new RegistroPedidos();
            }
            return instancia;
        }

        public void registrar(String resumoPedido) {
            historico.add(resumoPedido);
        }

        public List<String> listarTodos() {
            return Collections.unmodifiableList(historico);
        }
    }

    // =========================================================================
    // 3. PADRÃO FACADE: Interface simples que orquestra validação, Strategy e Singleton
    // =========================================================================
    static class CheckoutFacade {
        public void finalizarCompra(String cliente, double valorBase, EstrategiaPagamento estrategia) {
            if (valorBase <= 0) {
                throw new IllegalArgumentException("O valor da compra deve ser maior que zero.");
            }

            double valorFinal = estrategia.calcularValorFinal(valorBase);
            String resumo = String.format(
                "Cliente: %s | Original: R$ %.2f | Método: %s | Final: R$ %.2f",
                cliente, valorBase, estrategia.getNomeMetodo(), valorFinal
            );

            RegistroPedidos.getInstancia().registrar(resumo);
            System.out.println("Pedido aprovado -> " + resumo);
        }
    }

    // =========================================================================
    // EXECUÇÃO PRINCIPAL
    // =========================================================================
    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade();

        checkout.finalizarCompra("Ana Silva", 200.00, new PagamentoPix());
        checkout.finalizarCompra("Carlos Souza", 200.00, new PagamentoCartao());
        checkout.finalizarCompra("Mariana Lima", 200.00, new PagamentoBoleto());

        System.out.println("\n=== Histórico Centralizado (Singleton) ===");
        RegistroPedidos.getInstancia().listarTodos().forEach(System.out::println);
    }
}
