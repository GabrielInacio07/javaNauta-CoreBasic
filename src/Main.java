import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> estoque = new HashMap<>();

        // put(chave, valor): cadastra produtos
        estoque.put("Arroz", 10);
        estoque.put("Feijão", 5);
        estoque.put("Leite", 0);
        System.out.println("Estoque inicial: " + estoque);

        // size(): quantos produtos diferentes estão cadastrados
        System.out.println("Produtos cadastrados: " + estoque.size());   // 3

        // containsKey(chave): o produto existe no cadastro?
        System.out.println("Tem Arroz cadastrado? " + estoque.containsKey("Arroz"));   // true
        System.out.println("Tem Café cadastrado? " + estoque.containsKey("Café"));     // false

        // containsValue(valor): algum produto tem essa quantidade?
        // Uso prático: descobrir se tem algum produto zerado
        if (estoque.containsValue(0)) {
            System.out.println("Atenção: existe produto sem estoque!");
        }

        // get(chave): consulta a quantidade (valor) de um produto
        System.out.println("Quantidade de Feijão: " + estoque.get("Feijão"));   // 5

        // put em chave que já existe: ATUALIZA o valor
        // Uso prático: vendeu 3 pacotes de arroz
        estoque.put("Arroz", estoque.get("Arroz") - 3);
        System.out.println("Arroz depois da venda: " + estoque.get("Arroz"));   // 7

        // getOrDefault(chave, padrão): consulta sem risco de null
        System.out.println("Quantidade de Café: " + estoque.getOrDefault("Café", 0));   // 0

        // containsKey antes de vender: evita erro com produto inexistente
        String produto = "Café";
        if (estoque.containsKey(produto)) {
            System.out.println("Vendendo " + produto);
        } else {
            System.out.println(produto + " não está cadastrado.");
        }

        // remove(chave): tira o produto do cadastro
        estoque.remove("Leite");
        System.out.println("Depois de remover Leite: " + estoque);
        System.out.println("Produtos cadastrados: " + estoque.size());   // 2

        // percorrendo: relatório do estoque
        System.out.println("--- Relatório ---");
        for (String chave : estoque.keySet()) {
            int quantidade = estoque.get(chave);
            System.out.println(chave + " => " + quantidade + " unidades");
        }

        // isEmpty(): o estoque está vazio?
        System.out.println("Estoque vazio? " + estoque.isEmpty());   // false

        // clear(): apaga tudo
        estoque.clear();
        System.out.println("Depois do clear, estoque vazio? " + estoque.isEmpty());   // true
    }
}