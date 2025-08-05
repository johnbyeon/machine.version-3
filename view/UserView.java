package view;

import DAO.UserDAO;
import DTO.*;
import Entity.*;
import Service.CardPaymentService;
import Service.ProcessService;
import Service.ProductService;
import exception.SHA256;
import exception.InputValidation;
import exception.MyException;

import Service.UserService;

import Enum.SyetemSleep;
import Enum.SystemUser;
import Enum.CrudType;
import Controler.ConsoleColor;
import Controler.ScanInput;
import Controler.ScreenControl;
import org.w3c.dom.ls.LSOutput;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

public class UserView {
    InputValidation validation = new InputValidation();
    UserDAO userDAO = new UserDAO();
    UserService userService = new UserService();
    ProductService productService = new ProductService();
    CardPaymentService cardPaymentService = new CardPaymentService();
    ProcessService processService = new ProcessService();
    public String getBlanksRight(String str, int MaxLength) {
        int getLen = str.length();
        for (int i = 0; i <= (MaxLength - getLen); i++) {
            str += " ";
        }
        return str;
    }

    public String getBlanksLeft(String str, int MaxLength) {
        int getLen = str.length();
        for (int i = 0; i <= (MaxLength - getLen); i++) {
            String result = str;
            str = " " + str;
        }
        return str;
    }

    public void buyMenu() {
        List<Product> productList = productService.allProductFined();
        if (productList == null) {
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            System.out.println("제품이 없습니다.");
            SyetemSleep.shortSleep();
            return;
        }
        User user = SystemUser.getUser();
        CreditCard creditCard = cardPaymentService.getCard(user.getMainCardNum());
        if (creditCard == null) {
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            System.out.println("구매할 카드가 없습니다 카드부터 만드세요");
            ScreenControl.ColorReset();
            SyetemSleep.shortSleep();
            return;
        }


        while (true) {
            System.out.println("|  제품 번호  |           제품 이름           |  판매 갯수  |   제품 가격   |");
            Product product1 = null;
            for (Product product : productList) {
                String name = product.getName();
                name = getBlanksLeft(name, Product.Column.NAME_VARCHAR_MAX_COUNT);

                if (product.getDisplayCount() > 0) {
                    ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                    System.out.printf("|    %4d    |" +
                                    "   %24s   |" +
                                    "      %4d   |" +
                                    "  %10d  |\n",
                            product.getNum(),
                            name,
                            product.getDisplayCount(),
                            product.getPrice()
                    );

                } else {
                    ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                }


            }
            while (true) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                System.out.print("현재 잔액 : ");
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_WHITE);
                System.out.println(creditCard.getCardBalance());
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                System.out.print("구매하실 제품 번호를 입력하세요(취소: 0 ) : ");
                ScreenControl.ColorReset();
                int num = ScanInput.scanInt();
                if (num == 0) {
                    return;
                } else {
                    for (Product product : productList) {
                        if (product.getNum() == num) {
                            product1 = product;
                            if (product1.getDisplayCount() == 0) {
                                System.out.println("없는 번호입니다.");
                                break;
                            }
                        }

                    }
                    if (product1 == null)
                        continue;
                    else
                        break;
                }
            }
            while (true) {
                System.out.println(product1.getName()+"의 개당 가격 : " +product1.getPrice()+ ", 현재 잔액 : "+ creditCard.getCardBalance());
                System.out.println("몇개를 구매하시겠습니까? (최대: " + product1.getDisplayCount() + ", 취소: 0)");
                int count = ScanInput.scanInt();
                if (count == 0)
                    return;
                else if (product1.getDisplayCount() >= count) {


                    if (creditCard.getCardBalance() > (count * product1.getPrice())) {

                        //카드잔액계산
                        creditCard.setCardBalance(creditCard.getCardBalance() - count * product1.getPrice());
                        cardPaymentService.updateBalance(creditCard);

                        PaymentHistory paymentHistory = new PaymentHistory();
                        paymentHistory.setAmount(count * product1.getPrice());
                        paymentHistory.setCreNum(creditCard.getNum());
                        paymentHistory.setStatus(PaymentHistory.Column.STATUS_SUCCESS);
                        paymentHistory.setBalance(creditCard.getCardBalance());
                        cardPaymentService.setPaymentHistory(PaymentHistoryDTO.fromEntity(paymentHistory));

                        int getNum = cardPaymentService.getPaymentHistoryNum();
                        AccountingBook accountingBook = new AccountingBook();
                        accountingBook.setCusNum(user.getNum());
                        accountingBook.setPayNum(getNum);
                        accountingBook.setProductNum(product1.getNum());
                        accountingBook.setProductCount(count);
                        cardPaymentService.setAccountingBook(AccountingBookDTO.fromEntity(accountingBook));

                        Product productDto = new Product(
                                product1.getNum(),
                                product1.getName(),
                                product1.getDisplayCount() - count,
                        product1.getAddTime(),
                        product1.getUpdateTime(),
                        product1.getInventoryCount(),
                        product1.getPrice());
                        productService.update(ProductDTO.fromEntity(productDto));

                        SyetemSleep.shortSleep();
                        return;
                    } else {
                        System.out.println("카드 잔액이 부족합니다.");
                        SyetemSleep.shortSleep();
                    }
                }
            }
        }
    }


    public void userMain() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_CYAN);
        while (true) {
            ScreenControl.CLR();
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                   회원제 자판기                     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|       1. 제품 구매      |        2. 카드 관리       |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|       3. 로그 아웃      |                           |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print("     원하시는 메뉴를 입력하세요 : ");
            ScreenControl.ColorReset();
            int menu = ScanInput.scanInt();
            switch (menu) {
                case 1:
                    buyMenu();
                    break;
                case 2:
                    CreditCardMain();
                    break;
                case 3:
                    userService.LOGOUT();
                    return;
                default:

            }

        }
    }


    public void CreditCardMain() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_YELLOW);
        while (true) {
            ScreenControl.CLR();
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                     카드 관리                       |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   1. 카드 등록 하기     |     2. 카드 리스트 보기   |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   3. 메인 카드 변경     |     4. 카드 충전 하기     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   5. 카드 명세서 보기   |     6.   이전 메뉴로      |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print(" 원하시는 메뉴를 입력하세요 : ");
            ScreenControl.ColorReset();
            int menu = ScanInput.scanInt();
            switch (menu) {
                case 1:
                    createCreditCard();
                    break;
                case 2:
                    allCardView();
                    break;
                case 3:
                    changeMainCard();
                    break;
                case 4:
                    chargeBalance();
                    break;
                case 5:
                    PaymentHistoryShow();
                    break;
                case 6:
                    return;
                default:

            }

        }
    }

    private void PaymentHistoryShow() {
        List<PaymentAccountDTO> paymentAccountDTOList = processService.allAccountHistoryFind();
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
        System.out.println("|  거래번호 | 거래성사번호  |  제품번호  |            제품 이름            |  거래 갯수 |  고객번호 |       고객 아이디       |          결 제 일         |  결제 상태  | 결제 금액 |");

        for (PaymentAccountDTO paymentAccountDTO : paymentAccountDTOList) {
            String ID = paymentAccountDTO.getCus_id();
            String productName = paymentAccountDTO.getProduct_name();
            ID = getBlanksLeft(ID, User.Column.ID_VARCHAR_MAX_COUNT);
            productName = getBlanksLeft(productName,Product.Column.NAME_VARCHAR_MAX_COUNT);

            if (paymentAccountDTO.getPay_satus() > PaymentHistory.Column.STATUS_SUCCESS) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
            } else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            }
            System.out.printf("|    %4d   |" +
                            "   %10d  |" +
                            "      %4d  |" +
                            "   %15s   |" +
                            "      %4d  |" +
                            "     %4d  |" +
                            "   %20s  |" +
                            "    %s  |" +
                            "       %d     |" +
                            "     %d  |\n",
                    paymentAccountDTO.getAcnt_num(),
                    paymentAccountDTO.getAcnt_pay_num(),
                    paymentAccountDTO.getProduct_num(),
                    productName,
                    paymentAccountDTO.getAcnt_product_count(),
                    paymentAccountDTO.getCus_num(),
                    paymentAccountDTO.getCus_id(),
                    paymentAccountDTO.getPay_date(),
                    paymentAccountDTO.getPay_satus(),
                    paymentAccountDTO.getPay_amount());
            ScreenControl.ColorReset();
        }
        System.out.printf("이전메뉴로 돌아가려면 엔터 입력 : ");
        ScreenControl.ColorReset();
        try {
            System.in.read();
        } catch (IOException e) {
        }
    }

    private void chargeBalance() {
        //System.out.println(SystemUser.getUser().getMainCardNum());
        CreditCard creditCard = cardPaymentService.getCard(SystemUser.getUser().getMainCardNum());
       // System.out.println(creditCard);
        if (creditCard == null) {
            System.out.println("카드가 없습니다.카드부터 등록하세요");
            SyetemSleep.shortSleep();
            return;
        }
        while (true) {
            System.out.printf("충전하실 금액을 입력하세요.");
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
            System.out.println("현재 금액:" +creditCard.getCardBalance()+" (취소:0)");
            int money = ScanInput.scanInt();
            if (money == 0) return;
            if ((money % 1000) > 0) {
                System.out.println("금액을 1천원 단위로 입력해주세요");

            } else {
                creditCard.setCardBalance(money + creditCard.getCardBalance());
                if (cardPaymentService.updateBalance(creditCard) > 0) {
                    SyetemSleep.shortSleep();
                    break;
                }
            }
        }
    }

    private void changeMainCard() {
       // System.out.println(SystemUser.getUser().getMainCardNum());
        CreditCard creditCard = cardPaymentService.getCard(SystemUser.getUser().getMainCardNum());
       // System.out.println(creditCard);
        if (creditCard == null) {
            System.out.println("카드가 없습니다. 카드부터 등록하세요");
            SyetemSleep.shortSleep();
            return;
        }
        List<CreditCardDTO> creditCardDTOList = cardPaymentService.getAllCardList();
        int num = printAllCard(creditCardDTOList, CrudType.UPDATE);
        if (num == 0) return;
        SystemUser.getUser().setMainCardNum(num);
        userService.update(UserDTO.fromEntity(SystemUser.getUser()));
        CreditCard creditCard1 = cardPaymentService.getCard(num);
        creditCard.setUseStatus(CreditCard.UNUSED_CARD);
        creditCard1.setUseStatus(CreditCard.USING_CARD);
        cardPaymentService.updateCard(creditCard);
        cardPaymentService.updateCard(creditCard1);
    }

    public int printAllCard(List<CreditCardDTO> creditCardDTOList, int mode) {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_WHITE);
        ScreenControl.CLR();
        System.out.println("| 메인 카드 |   등록 번호  |       카드 번호       |    카드 잔액     |           등록일          |");
        String str = " ";
        for (CreditCardDTO creditCardDTO : creditCardDTOList) {
            CreditCard creditCard = CreditCardDTO.fromDto(creditCardDTO);
            if (creditCardDTO.getUseStatus() == CreditCard.USING_CARD) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_BLUE);
                str = "✔";
            } else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            }

            System.out.printf("|     %s     |" +
                            "      %4d    |" +
                            "    %16s   |" +
                            "     %10d   |" +
                            "   %s   |\n",
                    str,
                    creditCard.getNum(),
                    creditCard.getCardNum(),
                    creditCard.getCardBalance(),
                    creditCard.getFirstDate()
            );
            ScreenControl.ColorReset();
        }
        switch (mode) {
            case CrudType.UPDATE:
                while (true) {
                    ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                    System.out.printf("메인카드로 변경할 카드의 등록 번호를 입력하세요 (취소 : 0): ");
                    ScreenControl.ColorReset();
                    int record = ScanInput.scanInt();
                    if (0 == record) return 0;
                    if (SystemUser.getUser().getMainCardNum() != record) {
                        return record;
                    }
                }
            case CrudType.DELETE:
                while (true) {
                    ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
                    System.out.printf("삭제할 카드 등록 번호를 입력하세요 : ");
                    ScreenControl.ColorReset();
                    int record1 = ScanInput.scanInt();
                    if (SystemUser.getUser().getMainCardNum() != record1) {
                        return record1;
                    } else {
                        ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                        System.out.println("메인카드는 삭제 할 수 없습니다. 변경 후 시도하세요");
                        SyetemSleep.shortSleep();
                    }
                }
            case CrudType.NORMAL:
                ScreenControl.ColorSetScreen(ConsoleColor.BACKGROUND_WHITE,ConsoleColor.BACKGROUND_PURPLE);
                System.out.printf("이전메뉴로 돌아가려면 엔터 입력 : ");
                ScreenControl.ColorReset();
                try {
                    System.in.read();
                } catch (IOException e) {
                }
                return 0;
            default:
                return 0;
        }

    }

    private void allCardView() {
        CreditCard creditCard = cardPaymentService.getCard(SystemUser.getUser().getMainCardNum());
        if (creditCard == null) {
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            System.out.println("카드가 없습니다.카드부터 등록하세요");
            SyetemSleep.shortSleep();
            return;
        }
        List<CreditCardDTO> creditCardDTOList = cardPaymentService.getAllCardList();
        printAllCard(creditCardDTOList, CrudType.NORMAL);
    }

    public void createCreditCard() {
        checkCard();
    }

    private String checkName() {
        boolean checkName = true;
        String name = null;
        do {
            try {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_WHITE);
                System.out.println("이름을 입력하세요 (15자내외)");
                name = ScanInput.scanStr();
                if (name.length() <= User.Column.NAME_VARCHAR_MAX_COUNT) {
                    validation.nameCheck(name);
                    checkName = false;
                }
            } catch (MyException e) {
                System.out.println(e.getMessage());
            }
        } while (checkName);
        return name;
    }

    private String checkPhone() {
        boolean check = true;
        String phone = null;
        do {
            try {
                System.out.println("전화번호를 입력하세요 : ");
                phone = ScanInput.scanStr();
                validation.phoneCheck(phone);
                check = false;
            } catch (MyException e) {
                System.out.println(e.getMessage());
            }
        } while (check);
        return phone;
    }

    private void checkCard() {
        ScreenControl.CLR();
        String cardnum;
        while (true) {
            System.out.print("카드번호를 입력하세요 : ");
            cardnum = ScanInput.scanStrln();
            cardnum = cardnum.replace(" ", "");
            cardnum = cardnum.replace("-", "");
            if(cardnum.equals(""))return;
            validation.cardCheck(cardnum);

            if (cardnum.length() <= CreditCard.CARD_NUMBER_VARCHAR_MAX) {
                int result = luhnAlgorithm(cardnum);
                if (result == 1) {
                    if (null == cardPaymentService.getCard(cardnum)) {
                        CreditCard creditCard = new CreditCard();
                        creditCard.setCusNum(SystemUser.getUser().getNum());
                        creditCard.setCardNum(cardnum);
                        creditCard.setCardBalance(0);
                        creditCard.setUseStatus(CreditCard.USING_CARD);
                        cardPaymentService.setNewCard(creditCard);
                        cardPaymentService.updateMainCard(SystemUser.getUser().getMainCardNum());
                        return;
                    } else {
                        System.out.println("카드가 이미 존재합니다.");
                        SyetemSleep.shortSleep();
                        return;
                    }
                } else {
                    System.out.println("카드번호가 존재하지 않습니다.");
                    SyetemSleep.shortSleep();
                    return;
                }
            } else {
                System.out.println("카드번호 길이가 맞지 않습니다.");
                SyetemSleep.shortSleep();
                return;
            }

        }
    }

    private int luhnAlgorithm(String cardNum) {
        int result = 0;
        int sum = 0;
        for (int i = cardNum.length()-1; i >= 0 ; i--) {
            if ((i % 2) == 1) {
                int odd = Character.getNumericValue(cardNum.charAt(i));
                //System.out.println("odd : " + odd);
                sum += odd;
                //System.out.println("sum : " + sum);

            } else {
                int even = Character.getNumericValue(cardNum.charAt(i));
                //System.out.println("even : " + even);
                even = even * 2;
                //System.out.println("even * 2 : " + even);
                if (even > 10) {
                    even = (even % 10) + 1;
                    //System.out.println("(even % 10) + 1 : " + even);
                }
                sum += even;
                //System.out.println("sum : " + sum);
            }
        }
        //System.out.println("총합 sum : " + sum);
        if (sum % 10 == 0) {
            result = 1;
        }


        return result;

    }

    private String checkPassword() {
        String userpw;
        String userpwcheck;
        while (true) {
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
            System.out.print("비밀번호 입력하세요 : ");
            userpw = ScanInput.scanStr();
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_CYAN);
            System.out.print("비밀번호가 다른지 확인을 위해 다시 입력하세요 : ");
            userpwcheck = ScanInput.scanStr();
            if (userpw.equals(userpwcheck)) {
                try {
                    String newUserpw = SHA256.encrypt(userpw);
                    return newUserpw;
                } catch (Exception e) {
                    ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                    System.out.println("비밀번호 변환 실패  : " + e.getMessage());
                }
            } else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                System.out.println("비밀번호가 서로 다릅니다.");
                if (yesOrNot() == false) {
                    return null;
                }
            }
        }
    }

    public boolean yesOrNot() {
        while (true) {
            System.out.println("계속 진행할까요? (Y|N)");
            String yesOrNot = ScanInput.scanStr();
            if (yesOrNot.toUpperCase().equals("Y")) {
                return true;
            } else if (yesOrNot.toUpperCase().equals("N")) {
                return false;
            }
        }
    }

    private String checkUser() {

        while (true) {
            ScreenControl.ColorSetScreen(ConsoleColor.FONT_YELLOW);
            System.out.print("아이디를 입력하세요 : ");
            String userId = ScanInput.scanStr();
            if (userId.length() > User.Column.ID_VARCHAR_MAX_COUNT)
                continue;
            userId = userId.toLowerCase();
            try {
                validation.idCheck(userId);
            } catch (MyException e) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                System.out.println("아이디가 잘못되었습니다." + e.getMessage());
                ScreenControl.ColorReset();
                continue;
            }


            User user = (User) userDAO.getOne(userId);
            if (user == null)
                return userId;
            else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
                System.out.println("아이디가 중복 되었습니다.");
                if (yesOrNot() == false) {
                    return null;
                }
            }
        }

    }

    public void createUserView(String keyword) {
        ScreenControl.CLR();
        System.out.println("+-----------------------------------------------------+");
        System.out.println(keyword);
        System.out.println("+-----------------------------------------------------+");

        String  userId = checkUser();


       String password = checkPassword();
        if(password == null) return;
        String name = checkName();
        String phone = checkPhone();
        ScreenControl.ColorReset();
        Timestamp nowTimestamp = new Timestamp(System.currentTimeMillis());
        userService.input(UserDTO
                .makeDto(0, userId, password, name, phone, 0, nowTimestamp, nowTimestamp));
    }


    public boolean reNew(String reNewMsg) {
        while (true) {
            System.out.println(reNewMsg);
            System.out.println("변경하시겠습니까?");
            String yesOrNo = ScanInput.scanStr();
            if (yesOrNo.toUpperCase().equals("Y")) {
                return true;
            } else if (yesOrNo.toUpperCase().equals("N")) {
                return false;
            }
        }
    }

    public void updateUserView(UserDTO userDTO) {
        String userId;
        String password = userDTO.getPassword();
        String name;
        String phone;
        boolean isChange = false;

        int cardNum = userDTO.getMainCardNum();
        if (reNew("아이디 : " + userDTO.getId()) == true) {
            while (true) {
                userId = checkUser();
                if (userId != null) {
                    isChange = true;
                    break;
                }
            }
        } else {
            userId = userDTO.getId();
        }
        if (reNew("이름 : " + userDTO.getName())) {
            while (true) {
                name = checkName();
                if (name != null) {
                    isChange = true;
                    break;
                }
            }
        } else {
            name = userDTO.getName();
        }
        if (reNew("전화번호 : " + userDTO.getPhone())) {
            while (true) {
                phone = checkPhone();
                if (phone != null) {
                    isChange = true;
                    break;
                }
            }
        } else {
            phone = userDTO.getPhone();
        }
        ScreenControl.ColorReset();
        if (isChange == true) {
            userService.update(UserDTO
                    .makeDto(userDTO.getNum(), userId, password, name, phone, cardNum, userDTO.getFirstDate(), userDTO.getLastDate()));

        } else {
            System.out.println("변경된 내용이 없어서 처음으로 돌아갑니다.");

        }
        SyetemSleep.shortSleep();


    }

    public void deleteUserView(int record) {
        ScreenControl.CLR();
        userService.delete(record);
    }

}
