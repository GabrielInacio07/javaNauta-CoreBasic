public class Main {
    public static void main(String[] args) {

        //Estrutura condicionais.

    boolean temMoney = true;
    boolean temCard = false;

    if(temMoney && temCard){
        System.out.println("PEDE IFOOOOD e um ZÉ DELIVERY");
    }else if (temMoney || temCard){
        System.out.println("PEDE IFOOOOD");
    }else{
        System.out.println("Come pão com ovo");
    }


    }
}
