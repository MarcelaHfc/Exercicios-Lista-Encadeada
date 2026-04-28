import java.util.*;

class Exercicio9 {
    static class Disciplina {
        String nome;
        double nota;

        Disciplina(String n,double nota){
            nome=n; this.nota=nota;
        }

        public String toString(){
            return nome+" - "+nota;
        }
    }

    public static void main(String[] args) {
        LinkedList<Disciplina> lista = new LinkedList<>();

        lista.add(new Disciplina("Mat",8));
        lista.add(new Disciplina("Port",7));
        lista.add(new Disciplina("Hist",9));
        lista.add(new Disciplina("Geo",6));
        lista.add(new Disciplina("Fis",8));

        System.out.println(lista);
        System.out.println("Posição 1: " + lista.get(1));
        System.out.println("Total: " + lista.size());
    }
}