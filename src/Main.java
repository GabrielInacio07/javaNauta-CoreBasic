public class Main {
    public static void main(String[] args) {

        //casting

        double number = 10.5;
        int numberInt = (int) number;


        String numberString = "20";
        int numberInteger = Integer.parseInt(numberString);
        double numberDouble = Double.parseDouble(numberString);
        long numberLong = Long.parseLong(numberString);

        System.out.println("Valor: " + number);
        System.out.println("Valor com CASTING: " + numberInt);

        System.out.println();

        System.out.println("Valor em String: " + numberString);
        System.out.println("Valor com INT (Casting): " + numberInteger);
        System.out.println("Valor com Double (Casting): " + numberDouble);
        System.out.println("Valor com Long (Casting): " + numberLong);


    }
}
