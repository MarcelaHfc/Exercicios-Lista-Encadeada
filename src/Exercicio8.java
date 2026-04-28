import java.util.*;

class Exercicio8 {
    static class Contato {
        String nome, telefone;

        Contato(String n,String t){
            nome=n; telefone=t;
        }

        public String toString(){
            return nome+" - "+telefone;
        }
    }

    public static void main(String[] args) {
        LinkedList<Contato> lista = new LinkedList<>();

        for(int i=1;i<=6;i++){
            lista.add(new Contato("Contato"+i,"9999-000"+i));
        }

        System.out.println(lista);
        System.out.println("Total: " + lista.size());
    }
}