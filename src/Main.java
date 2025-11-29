import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        start();

    }
        static void start() {
            System.out.println("Введите вашу сумму: ");
            Scanner scan = new Scanner(System.in);
            int vvod = scan.nextInt();

            System.out.println("Выберите нужную валюту: ");
            System.out.println("1. USD");
            System.out.println("2. EUR");
            int val = scan.nextByte();

            String result = perevod(vvod,val);
            int dotIndex= result.indexOf(".");
            String finalyRes= result.substring(0,dotIndex+2);
            System.out.println("По текущему курсу сумма составит: " + finalyRes);
            start();

        }

        static String perevod(int vvod, int val) {
          //курс USD=0,012; EUR=0,011;
            double rubToUsd=0.012;
            double rubToEur=0.011;
            switch (val) {
                case 1:
                    double resUsd= vvod*rubToUsd;
                    return String.valueOf(resUsd);
                case 2:
                    double resEur= vvod*rubToEur;
                    return String.valueOf(resEur);
            }
            return "0";
        }

}
