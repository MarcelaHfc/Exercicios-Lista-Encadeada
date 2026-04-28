import java.util.*;

class Exercicio3 {
    static class Produto {
        String nome;
        int qtd;

        Produto(String n, int q) {
            nome = n;
            qtd = q;
        }

        public String toString() {
            return nome + " - " + qtd;
        }
    }

    public static void main(String[] args) {
        LinkedList<Produto> lista = new LinkedList<>();

        lista.add(new Produto("Arroz", 2));
        lista.add(new Produto("Feijão", 1));
        lista.add(new Produto("Leite", 3));
        lista.add(new Produto("Pão", 5));
        lista.add(new Produto("Café", 1));
        lista.add(new Produto("Açúcar", 2));
        lista.add(new Produto("Sal", 1));

        System.out.println(lista);
        System.out.println("Item posição 2: " + lista.get(2));
        System.out.println("Total: " + lista.size());
    }
}