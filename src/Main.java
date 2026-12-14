public class Main {
    public static void main(String[] args) {

        //Trabalhando com String

        String nome = "João";
        String sobrenome = " da Silva";
        //String nome2 = "João da silva";

        String nomeMinusculo = nome.toLowerCase();
        //String nome2Minusculo = nome2.toLowerCase();
        int nomeTamanho = nome.length();
        String nomeCompleto = nome.concat(sobrenome);

        //boolean comparable = nomeMinusculo.equals(nome2Minusculo);

        System.out.println("Hello, " + nome + "!");
        //System.out.println("Hello, " + nomeMinusculo + "!");
        //System.out.println("Hello, " + nomeMaiusculo + "!");
        System.out.println("tamanho do texto: " + nomeTamanho + "!");
        System.out.println(nomeCompleto);
        //System.out.println(comparable);


    }
}
