import java.util.*;

class Exercicio5 {
    static class Pagina {
        String titulo, url;

        Pagina(String t, String u) {
            titulo = t;
            url = u;
        }

        public String toString() {
            return titulo + " - " + url;
        }
    }

    public static void main(String[] args) {
        LinkedList<Pagina> lista = new LinkedList<>();

        for(int i=1;i<=8;i++){
            lista.add(new Pagina("Site"+i,"www.site"+i+".com"));
        }

        System.out.println(lista);
        System.out.println("Última: " + lista.getLast());
        System.out.println("Total: " + lista.size());
    }
}