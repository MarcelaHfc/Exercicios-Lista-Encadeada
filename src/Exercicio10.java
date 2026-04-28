import java.util.*;

class Exercicio10 {
    static class Carro {
        String placa, modelo;

        Carro(String p,String m){
            placa=p; modelo=m;
        }

        public String toString(){
            return placa+" - "+modelo;
        }
    }

    public static void main(String[] args) {
        LinkedList<Carro> lista = new LinkedList<>();

        lista.add(new Carro("ABC1","Gol"));
        lista.add(new Carro("DEF2","Civic"));
        lista.add(new Carro("GHI3","Onix"));
        lista.add(new Carro("JKL4","HB20"));
        lista.add(new Carro("MNO5","Corolla"));

        System.out.println(lista);
        System.out.println("Primeiro: " + lista.getFirst());
        System.out.println("Último: " + lista.getLast());
    }
}