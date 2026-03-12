import java.util.Scanner;

public class Lanchonete {

    public static double calcularTotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    public static double calcularDesconto(double total, int formaPagamento) {

        if (formaPagamento == 1) {
            total = total * 0.90;
        } 
        else if (formaPagamento == 3) { 
            total = total * 0.95;
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int produto;
        int quantidade;
        int pagamento;

        String nomeProduto = "";
        String formaPagamento = "";

        double preco = 0;

        System.out.println("Cardápio:");
        System.out.println("1 - Hamburguer - 18.00");
        System.out.println("2 - Pizza - 25.00");
        System.out.println("3 - Batata frita - 12.00");
        System.out.println("4 - Refrigerante - 8.00");
        System.out.println("5 - Milkshake - 15.00");

        System.out.print("Digite o código do produto: ");
        produto = scanner.nextInt();

        switch (produto) {
            case 1:
                nomeProduto = "Hamburguer";
                preco = 18.0;
                break;

            case 2:
                nomeProduto = "Pizza";
                preco = 25.0;
                break;

            case 3:
                nomeProduto = "Batata frita";
                preco = 12.0;
                break;

            case 4:
                nomeProduto = "Refrigerante";
                preco = 8.0;
                break;

            case 5:
                nomeProduto = "Milkshake";
                preco = 15.0;
                break;

            default:
                System.out.println("Produto inválido.");
                scanner.close();
                return;
        }


        System.out.print("Digite a quantidade: ");
        quantidade = scanner.nextInt();

        double total = calcularTotal(preco, quantidade);

        System.out.println("Forma de pagamento:");
        System.out.println("1 - Dinheiro");
        System.out.println("2 - Cartão");
        System.out.println("3 - Pix");
        System.out.print("Escolha a forma de pagamento: ");

        pagamento = scanner.nextInt();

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
                System.out.println("Forma de pagamento inválida.");
                scanner.close();
                return;
        }

        double totalComDesconto = calcularDesconto(total, pagamento);

        double taxaEntrega;

        if (totalComDesconto < 40) {
            taxaEntrega = 8;
        } else {
            taxaEntrega = 0;
        }

        double valorFinal = totalComDesconto + taxaEntrega;

        System.out.println("\nResumo do pedido");
        System.out.println("Produto escolhido: " + nomeProduto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor unitário: " + preco);
        System.out.println("Total do pedido: " + total);
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Total com desconto: " + totalComDesconto);
        System.out.println("Taxa de entrega: " + taxaEntrega);
        System.out.println("Valor final do pedido: " + valorFinal);

        scanner.close();
    }
}