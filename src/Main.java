import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> lista = new ArrayList<>();

        // add(elemento): adiciona no final
        lista.add("Pão");
        lista.add("Presunto");
        lista.add("Queijo");

        // add(posição, elemento): adiciona numa posição específica
        lista.add(2, "Hambúrguer");
        System.out.println("Lista inicial: " + lista);

        // size(): quantidade de itens
        System.out.println("Tamanho: " + lista.size());

        // get(posição): pega o item de uma posição (começa em 0)
        System.out.println("Primeiro item: " + lista.get(0));
        System.out.println("Último item: " + lista.get(lista.size() - 1));

        // set(posição, elemento): substitui o item de uma posição
        lista.set(1, "Peito de peru");
        System.out.println("Depois do set: " + lista);

        // contains(elemento): verifica se o item existe (true/false)
        System.out.println("Tem Queijo? " + lista.contains("Queijo"));
        System.out.println("Tem Alface? " + lista.contains("Alface"));

        // indexOf(elemento): posição do item (-1 se não existir)
        System.out.println("Posição do Queijo: " + lista.indexOf("Queijo"));

        // remove(elemento): remove pelo valor
        lista.remove("Hambúrguer");
        System.out.println("Depois de remover Hambúrguer: " + lista);

        // remove(posição): remove pela posição
        lista.remove(0);
        System.out.println("Depois de remover a posição 0: " + lista);

        // Collections.sort(lista): ordena em ordem alfabética
        lista.add("Alface");
        lista.add("Tomate");
        Collections.sort(lista);
        System.out.println("Ordenada: " + lista);

        // for-each: percorre a lista
        System.out.println("--- Itens ---");
        for (String item : lista) {
            System.out.println(item);
        }

        // for com índice: útil quando precisa da posição
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(i + " - " + lista.get(i));
        }

        // isEmpty(): verifica se está vazia
        System.out.println("Está vazia? " + lista.isEmpty());

        // clear(): apaga tudo
        lista.clear();
        System.out.println("Depois do clear: " + lista);
        System.out.println("Está vazia? " + lista.isEmpty());
    }
}