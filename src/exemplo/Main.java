package exemplo;

public class Main {
    public static void main(String[] args) {
        Produto[] produtos = new Produto[3];

        produtos[0] = new Produto("camiseta", 1000, 50);
        produtos[1] = new Produto("calça", 100, 500);
        produtos[2] = new Produto("camisa", 10, 900);

        imprimir(produtos);
        imprimirValorTotalEstoque(produtos);
    }

    public static void imprimir(Produto[] produtos) {
        for(Produto p : produtos) {
            System.out.println(p.nome);
            System.out.println(p.quantidade);
            System.out.println(p.valor);
            System.out.println();
        }
    }

    public static void imprimirValorTotalEstoque(Produto[] produtos) {
        double aux = 0;
        for(Produto p : produtos) {
            aux += p.quantidade * p.valor;
        }
        System.out.println("valor total R$ " + aux);
    }
}
