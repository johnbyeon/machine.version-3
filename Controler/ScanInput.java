package Controler;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ScanInput {
    public static Scanner sc = new Scanner(System.in);
    public static int scanIntMinus(){
            sc = new Scanner(System.in);
              int  num = sc.nextInt();
        return num;
    }

    public static int scanInt() {
        int num = -1;
        boolean InputBtn = true;
        while (InputBtn) {
            sc = new Scanner(System.in);
            try {
                num = sc.nextInt();
                if (num >= 0) {
                    InputBtn = false;
                } else {
                    System.out.print("음수(-) 값은 사용할수 없습니다. 값을 입력하세요 :");
                }
            } catch (InputMismatchException e) {
                System.out.println("잘못된 입력입니다. 정수를 입력해주세요.");
            }

        }
        return num;
    }

    public static String scanStr() {
        String str = "";
        sc = new Scanner(System.in);
        str = sc.next();

        return str;
    }

    public static String scanStrln() {
        String str = "";
        sc = new Scanner(System.in);
        str = sc.nextLine();

        return str;
    }
}
