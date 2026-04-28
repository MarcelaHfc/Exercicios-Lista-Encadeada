import java.util.*;

class Exercicio6 {
    static class Convidado {
        String nome, cpf;

        Convidado(String n, String c) {
            nome = n;
            cpf = c;
        }

        public String toString() {
            return nome;
        }
    }

    public static void main(String[] args) {
        LinkedList<Convidado> lista = new LinkedList<>();

        for(int i=1;i<=6;i++){
            lista.add(new Convidado("Pessoa"+i,"000"+i));
        }

        System.out.println(lista);
        System.out.println("Total: " + lista.size());
    }
}