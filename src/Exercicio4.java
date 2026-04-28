import java.util.*;

class Exercicio4 {
    static class Livro {
        String titulo, autor;
        int ano;

        Livro(String t, String a, int ano) {
            titulo = t;
            autor = a;
            this.ano = ano;
        }

        public String toString() {
            return titulo + " - " + autor + " (" + ano + ")";
        }
    }

    public static void main(String[] args) {
        LinkedList<Livro> lista = new LinkedList<>();

        lista.add(new Livro("Livro1","Autor1",2000));
        lista.add(new Livro("Livro2","Autor2",2005));
        lista.add(new Livro("Livro3","Autor3",2010));
        lista.add(new Livro("Livro4","Autor4",2015));
        lista.add(new Livro("Livro5","Autor5",2020));

        System.out.println(lista);
        System.out.println("Primeiro: " + lista.getFirst());
        System.out.println("Último: " + lista.getLast());
    }
}