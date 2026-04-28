import java.util.*;

class Exercicio1 {
    static class Aluno {
        String nome;
        String matricula;

        Aluno(String nome, String matricula) {
            this.nome = nome;
            this.matricula = matricula;
        }

        public String toString() {
            return nome + " - " + matricula;
        }
    }

    public static void main(String[] args) {
        LinkedList<Aluno> lista = new LinkedList<>();

        lista.add(new Aluno("Ana", "001"));
        lista.add(new Aluno("Bruno", "002"));
        lista.add(new Aluno("Carlos", "003"));
        lista.add(new Aluno("Diana", "004"));
        lista.add(new Aluno("Eduardo", "005"));

        System.out.println("Lista:");
        System.out.println(lista);

        System.out.println("Primeiro: " + lista.getFirst());
        System.out.println("Último: " + lista.getLast());
        System.out.println("Total: " + lista.size());
    }
}