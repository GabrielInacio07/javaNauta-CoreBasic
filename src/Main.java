public class Main {
    public static void main(String[] args) {

        //Operadores Aritméticos

        double pao = 0.75;
        int paoQuantity = 5;

        double queijo = 1.25;
        int queijoQuantity = 5;

        double presunto = 1.25;
        int presuntoQuantity = 5;

        int pessoasQuantity = 4;


        double custo = (pao * paoQuantity)  + (queijo * queijoQuantity) + (presunto * presuntoQuantity);
        double pagamento = custo/pessoasQuantity;

        System.out.println("O pão custa: R$" + pao + " comprou " + paoQuantity + " unidade.");
        System.out.println("O queijo custa: R$" + queijo + " comprou " + queijoQuantity + " unidade.");
        System.out.println("O presunto custa: R$" + presunto +  " comprou " + presuntoQuantity + " unidade.");
        System.out.println("O custo: R$" + custo);
        System.out.printf("O pagamento: R$%.2f" + " por pessoa",pagamento);

    }
}
