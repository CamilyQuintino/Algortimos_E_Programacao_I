package ProjetoDIamante;

import java.util.Scanner;

public class ProjetoDiamante1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantidade;
        int produtoEscolhido;
        System.out.println("""
                ESCOLHA O PRODUTO:
                
                1 - HAMBÚRGUER: R$ 18,00
                2 - PIZZA: R$ 25,00
                3 - BATATA FRITA: R$ 12,00
                4 - REFRIGERANTE: R$ 8,00
                5 - MILKSAHE: R$ 15,00
                """);

        produtoEscolhido = sc.nextInt();

        String nomeDoProduto = "";
        double valorDoProduto = 0.00;
        switch (produtoEscolhido) {
            case 1:
                nomeDoProduto = "Hamburger";
                valorDoProduto = 18.00;
                break;
            case 2:
                nomeDoProduto = " Pizza";
                valorDoProduto = 25.00;
                break;
            case 3:
                nomeDoProduto = "Batata Frita";
                valorDoProduto = 12.00;
                break;
            case 4:
                nomeDoProduto = "Refrigerante";
                valorDoProduto = 8.00;
                break;

            case 5:
                nomeDoProduto = "Milkshake";
                valorDoProduto = 15.00;
                break;
            default:
                System.out.println("Código Inválido:");
        }

        System.out.println("Quantos " + nomeDoProduto + " você deseja?");
        quantidade = sc.nextInt();

        double totalSemDesconto = calcularTotal(quantidade, (int) valorDoProduto);

        System.out.println("""
                Forma de Pagamento:
                1 - Dinheiro
                2 - Cartão
                3- Pix
                """);
        int formaDePagamento = sc.nextInt();


        String formaDePagamentoEscolhida = "";
        switch (formaDePagamento) {
            case 1:
                formaDePagamentoEscolhida = "Dinheiro";
                break;
            case 2:
                formaDePagamentoEscolhida = "Cartão";
                break;
            case 3:
                formaDePagamentoEscolhida = "Pix";
                break;

            default:
                System.out.println("Opção invalida.");
        }
        double totalComDesconto = calcularDesconto(totalSemDesconto, formaDePagamento);


        double taxaDeEntrega = 0;
        if (totalComDesconto < 40) {
            taxaDeEntrega = 8.0;
        }
        System.out.println("--- RESUMO DO PEDIDO---");

        double valorTotalASerPago = totalComDesconto + taxaDeEntrega;
        System.out.println("Produto escolhido: " + nomeDoProduto);
        System.out.println("Quantidade desejada: " + quantidade);
        System.out.println("Valor unitario: " + valorDoProduto);
        System.out.println("Total do pedido: " + totalSemDesconto);
        System.out.println("Forma de pagamento: " + formaDePagamentoEscolhida);
        System.out.println("Total com desconto: " + totalComDesconto);
        System.out.println("Taxa de entrega: " + taxaDeEntrega);
        System.out.println("Valor a ser pago: " + valorTotalASerPago);


    }


    public static double calcularTotal(double valorDoProduto, int quantidade) {
        return quantidade * valorDoProduto;
    }

    public static double calcularDesconto(double total, int formaDePagamento) {
        if (formaDePagamento == 1) {
            return total * 0.90;
        } else if (formaDePagamento == 2) {
            return total;
        } else
            return total * 0.95;
    }

}