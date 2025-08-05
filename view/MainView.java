package view;

import java.util.Scanner;

import Controler.ConsoleColor;
import Enum.SystemUser;
import Controler.ScanInput;
import Controler.ScreenControl;
import Service.UserService;

public class MainView {
    public static final String USER_SIGNIN_PRINT = "|           회원가입 양식을 입력하세요                |";


    private static Scanner sc = new Scanner(System.in);
    private  ConsoleColor cc = new ConsoleColor(ConsoleColor.FONT_PURPLE,ConsoleColor.BACKGROUND_BLACK);

    public void viewMain() {
        AdminView adminView = new AdminView();
        UserView userView = new UserView();
        SystemUser.setUserEnum(SystemUser.TypeEnum.UNINIT);
        while (true) {
            ScreenControl.CLR();
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|      자판기 프로그램에 오신 것을 환영합니다.        |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|       1. 회원가입       |         2.로그인          |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|       3. 종료하기       |                           |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print("원하시는 메뉴를 입력하세요 : ");
            cc.ConReset();
            int menu = ScanInput.scanInt();
            switch (menu) {
                case 1:
                    userView.createUserView(USER_SIGNIN_PRINT);
                    break;
                case 2:
                    ScreenControl.OpenScreen(ConsoleColor.FONT_YELLOW);
                    LOGIN();
                    if (SystemUser.TypeEnum.ADMIN.equals(SystemUser.getUserEnum())){
                        adminView.adminMain();
                    }else if (SystemUser.TypeEnum.CUSTOMER.equals(SystemUser.getUserEnum())){
                        userView.userMain();
                    }
                break;
                case 3:
                    SystemUser.setUserID("");
                    SystemUser.setUserEnum(SystemUser.TypeEnum.UNKNOWN);
                    return;
                default:
            }

        }

    }

    public void LOGIN() {
        UserService userService = new UserService();
        ScreenControl.CLR();
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
        System.out.println("+-----------------------------------------------------+");
        System.out.println("|              로그인 정보를 입력하세요               |");
        System.out.println("+-----------------------------------------------------+");
        System.out.print("|          ");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_BLUE);
        System.out.print("관리자 -> ");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_WHITE);
        System.out.print("ID: admin,   PW : 1111");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                System.out.println("           |");
        System.out.println("+-----------------------------------------------------+");
        System.out.print("|             ");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_YELLOW);
        System.out.print("일반 유저는 새로가입  또는");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
        System.out.println("              |");
        System.out.print("|            ");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_WHITE);
        System.out.print("ID : user11        pw : 1234");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
        System.out.println("             |");
        System.out.println("+-----------------------------------------------------+");
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_CYAN);
        System.out.print("아이디 : ");
        ScreenControl.ColorReset();
        String id = ScanInput.scanStr();
        id = id.toLowerCase();
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_PURPLE);
        System.out.print("비밀번호 : ");
        ScreenControl.ColorReset();
        String pw = ScanInput.scanStr();
        ScreenControl.ColorReset();
        userService.LOGIN(id, pw);
    }




}
