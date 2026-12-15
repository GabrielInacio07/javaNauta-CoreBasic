public class Main {
    public static void main(String[] args) {

<<<<<<< HEAD
        //Estrutura condicionais.

    boolean temMoney = true;
    boolean temCard = false;
    int idade = 20;

//    if(temMoney && temCard){
//        System.out.println("PEDE IFOOOOD e um ZÉ DELIVERY");
//    }else if (temMoney || temCard){
//        System.out.println("PEDE IFOOOOD");
//    }else{
//        System.out.println("Come pão com ovo");
//    }

    if(temMoney && temCard){
        System.out.println("PEDE IFOOOOD e um ZÉ DELIVERY");
    }else if (temMoney || temCard){
        System.out.println("PEDE IFOOOOD");
    }else{
        System.out.println("Come pão com ovo");
    }

        //operador ternario
        String mensagem = idade >= 18 ? "Você é de maior" : "Você é de menor";

        System.out.println(mensagem);

    }
}
