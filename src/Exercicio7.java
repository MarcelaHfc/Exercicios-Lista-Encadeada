import java.util.*;

class Exercicio7 {
    static class Produto {
        String nome;
        double preco;
        int qtd;

        Produto(String n,double p,int q){
            nome=n; preco=p; qtd=q;
        }

        public String toString(){
            return nome+" - "+preco+" - "+qtd;
        }
    }

    public static void main(String[] args) {
        LinkedList<Produto> lista = new LinkedList<>();

        lista.add(new Produto("Prod1",10,5));
        lista.add(new Produto("Prod2",20,3));
        lista.add(new Produto("Prod3",15,7));
        lista.add(new Produto("Prod4",8,2));
        lista.add(new Produto("Prod5",12,4));

        System.out.println(lista);
        System.out.println("Posição 2: " + lista.get(2));
        System.out.println("Primeiro: " + lista.getFirst());
        System.out.println("Último: " + lista.getLast());
    }
}