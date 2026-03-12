import java.util.Scanner;

public class Desafio {


    public static double calcularTotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    public static double calcularDesconto(double total, int formaPagamento) {
        if (formaPagamento == 1) {
            return total * 0.90;
        } else if (formaPagamento == 3) {
            return total * 0.95;
        } else {
            return total;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int produto;
        int quantidade;
        int pagamento;

        String nomeProduto = "";
        double preco = 0;

        String formaPagamento = "";


        System.out.println("Escolha o produto:");
        System.out.println("1 – Hambúrguer");
        System.out.println("2 – Pizza");
        System.out.println("3 – Batata frita");
        System.out.println("4 – Refrigerante");
        System.out.println("5 – Milkshake");

        produto = sc.nextInt();

        switch (produto) {
            case 1:
                nomeProduto = "Hambúrguer";
                preco = 18.00;
                break;

            case 2:
                nomeProduto = "Pizza";
                preco = 25.00;
                break;

            case 3:
                nomeProduto = "Batata frita";
                preco = 12.00;
                break;

            case 4:
                nomeProduto = "Refrigerante";
                preco = 8.00;
                break;

            case 5:
                nomeProduto = "Milkshake";
                preco = 15.00;
                break;

            default:
                System.out.println("Produto inválido!");
                return;
        }


        System.out.print("Informe a quantidade: ");
        quantidade = sc.nextInt();


        double totalPedido = calcularTotal(preco, quantidade);


        System.out.println("Forma de pagamento:");
        System.out.println("1 – Dinheiro");
        System.out.println("2 – Cartão");
        System.out.println("3 – Pix");

        pagamento = sc.nextInt();

        switch (pagamento) {
            case 1:
                formaPagamento = "Dinheiro";
                break;
            case 2:
                formaPagamento = "Cartão";
                break;
            case 3:
                formaPagamento = "Pix";
                break;
            default:
                System.out.println("Forma de pagamento inválida!");
                return;
        }


        double totalComDesconto = calcularDesconto(totalPedido, pagamento);


        double taxaEntrega = 0;

        if (totalComDesconto < 40) {
            taxaEntrega = 8;
        }


        double valorFinal = totalComDesconto + taxaEntrega;


        System.out.println("\n--- RESUMO DO PEDIDO ---");
        System.out.println("Produto escolhido: " + nomeProduto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor unitário: " + preco);
        System.out.println("Total do pedido: " + totalPedido);
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Total com desconto: " + totalComDesconto);
        System.out.println("Taxa de entrega: " + taxaEntrega);
        System.out.println("Valor final do pedido: " + valorFinal);


    }
}