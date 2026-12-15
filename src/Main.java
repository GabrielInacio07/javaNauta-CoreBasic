import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

       int[] listNumber = {10,20,30,40,50};
       String[] listString;

       listString = new String[]{"Goat","João","Dota 2"};

//        for (int i = 0; i < listNumber.length; i++) {
//            System.out.println(listNumber[i]);
//        }
//
//        for (int i = 0; i < listString.length; i++) {
//            System.out.println(listString[i]);
//        }

        for (String list : listString) {
            System.out.println(list);
        }


    }
}
