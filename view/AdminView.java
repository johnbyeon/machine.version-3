package view;

import DTO.PaymentAccountDTO;
import DTO.PaymentHistoryDTO;
import DTO.ProductDTO;
import DTO.UserDTO;
import Entity.PaymentHistory;
import Entity.User;
import Entity.Product;
import Service.ProcessService;
import Service.ProductService;
import Controler.ConsoleColor;
import Controler.ScanInput;
import Controler.ScreenCleaner;
import Controler.ScreenControl;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import Enum.SearchType;
import Enum.CrudType;
import Enum.SyetemSleep;
import Service.UserService;

public class AdminView {
    public static final String USER_ADD_PRINT = "|                    회원 등록                        |";
    public static final String PRODUCT_ADD_PRINT = "|                 상품 등록 페이지                    |";


    UserService userService = new UserService();
    ProductService productService = new ProductService();
    ProcessService processService = new ProcessService();

    public int AllUserView(int mode) {
        //System.out.println("관리자가 모든 회원정보를 읽어옵니다.");
        List<User> userList = userService.allUserFind();
        return printCustomers(userList, mode);
    }

    public void updateUserView() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_YELLOW);
        int record = AllUserView(CrudType.UPDATE);
        UserView suv = new UserView();
        User user = userService.findUserNum(record);
        suv.updateUserView(UserDTO.fromEntity(user));
    }

    public void updateProductView() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
        int record = AllProductView(CrudType.UPDATE);
        if (record == 0) return;
        Product product = productService.findProduct(record);
        if (product == null) {
            System.out.println("해당번호가 없습니다.");
            return;
        }
        String productName = null;
        boolean isChange = false;
        int maxDisplayCount = product.getDisplayCount() + product.getInventoryCount();
        int productNum = product.getNum();
        int displayCount = product.getDisplayCount();
        int reNewDisplayCount = -1;
        int inventoryCount = product.getInventoryCount();
        int price = product.getPrice();
        int inventoryAdd;
        int reNewPrice = -1;
        if (reNew("제품명 : " + product.getName()) == true) {
            while (true) {
                productName = checkProductName(product.getName());
                if (productName != null) {
                    isChange = true;
                    break;
                }
            }
        } else {
            productName = product.getName();
        }
        if (reNew("재고 갯수 :" + product.getInventoryCount()) == true){
            while (true) {
                System.out.print("추가할 재고 갯수를 입력하세요 (음수가능) : ");
                inventoryAdd = ScanInput.scanIntMinus();
                System.out.print(inventoryAdd + "개 만큼 추가할까요?(Y/N) : ");
                String yesOrNo = ScanInput.scanStr();
                if (yesOrNo.toUpperCase().equals("Y")) {
                    isChange = true;
                    maxDisplayCount = maxDisplayCount + inventoryAdd;
                    break;
                }
            }
        }

        if (reNew("진열 갯수 : " + product.getDisplayCount()+ ", 최대수량 : " + maxDisplayCount) == true) {
            while (true) {
                reNewDisplayCount = checkDisplayCount(maxDisplayCount);
                if (reNewDisplayCount > -1) {
                    isChange = true;
                    inventoryCount = maxDisplayCount - reNewDisplayCount;
                    break;

                }
            }
        }
        if (

                reNew("판매금액 : " + product.getPrice()) == true) {
            while (true) {
                reNewPrice = checkPrice(price, displayCount);
                if (reNewPrice > -1) {
                    isChange = true;
                    break;
                }
            }
        }
        ScreenControl.ColorReset();
        if (isChange == true) {
            productService.update(ProductDTO
                    .makeDto(productNum, productName, reNewDisplayCount, null, null, inventoryCount, price));

        } else {
            System.out.println("변경된 내용이 없어서 처음으로 돌아갑니다.");

        }
        SyetemSleep.shortSleep();
    }

    public Boolean checkString(String checkStr, String printStr) {
        while (true) {
            System.out.println(printStr + "(Y/N) : ");
            String str = ScanInput.scanStr();
            if (str.toUpperCase().equals("Y")) {
                return true;
            } else if (str.toUpperCase().equals("N")) {
                return false;
            }
        }
    }

    public String checkProductName(String beforeName) {
        String name = null;
        while (true) {
            System.out.print("제품명을 입력하세요 : ");
            name = ScanInput.scanStr();
            if (false == checkString(name, "제품명을 "+beforeName + " -> " + name + "으로 변경할까요?"))
                continue;
            if (name.equals("")) {
                return null;
            } else if (name.length() > 20) {
                System.out.println("제품명은 20자를 넘길수 없습니다.");
            } else {
                return name;
            }
        }
    }

    public int checkPrice(int beforePrice, int option) {
        while (true) {
            System.out.print("판매 가격을 입력하세요 : ");
            int count = ScanInput.scanInt();
            if (false == checkString(String.valueOf(count), "설정하신 판매가격이 " + String.valueOf(count) + "이(가) 맞습니까?"))
                continue;
            if (beforePrice == count) {
                System.out.println("입력한 수량이 이전수량과 같아서 수량 수정을 취소합니다.");
                return -1;
            }
            if (count < 0) {
                System.out.println("판매가격은 음수가 될 수 없습니다.");
            } else {
                return count;
            }
        }
    }

    public int checkDisplayCount(int MaxDisplayCount) {
         while (true) {
                    System.out.print("진열할 수량을 입력하세요 (최대수량 : " + MaxDisplayCount + ")");
                    int count = ScanInput.scanInt();
                    if (false == checkString(String.valueOf(count),  count + "개로 진열 할까요?"))
                        continue;
                    if (count > MaxDisplayCount) {
                        System.out.println("진열 수량은 최대수량을 넘을수 없습니다.(최대수량 :" + MaxDisplayCount + ")");
                    } else if (count < 0) {
                        System.out.println("진열 수량은 음수가 될 수 없습니다.(최대수량 :" + MaxDisplayCount + ")");
                    } else {
                        return count;
                    }
                }
    }

    public boolean reNew(String reNewMsg) {
        while (true) {
            System.out.println(reNewMsg);
            System.out.println(" 변경할까요?? (Y/N) : ");
            String yesOrNo = ScanInput.scanStr();
            if (yesOrNo.toUpperCase().equals("Y")) {
                return true;
            } else if (yesOrNo.toUpperCase().equals("N")) {
                return false;
            }
        }
    }

    public int AllProductView(int mode) {
        List<Product> productList = productService.allProductFined();
        return printProducts(productList, mode);
    }

    public void createUserView() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_BLUE);
        UserView suv = new UserView();
        suv.createUserView(USER_ADD_PRINT);
    }

    //아이디나 이름으로 검색하는 뷰
    public void readUserView() {
        while (true) {
            ScreenControl.OpenScreen(ConsoleColor.FONT_BLUE);
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                     회원 관리                       |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   1. 회원 아이디 검색   |    2.  회원 이름 검색     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   3.    돌아가기        |                           |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.printf("회원정보를 검색할 방법을 입력 : ");
            int num = ScanInput.scanInt();
            String name = "";
            switch (num) {
                case SearchType.USER_ID:
                    name = "아이디를";
                    break;
                case SearchType.USER_NAME:
                    name = "이름을";
                    break;
                case 3:
                    return;
                default:
                    continue;
            }
            System.out.printf("검색할 " + name + " 입력하세요 : ");
            String keyword = ScanInput.scanStr();
            List<User> userList = userService.findKeyWord(num, keyword);
            if (!userList.iterator().hasNext()) {
                System.out.println("데이터가 없습니다.");
                ScreenControl.ColorReset();
                SyetemSleep.shortSleep();
                return;
            }
            printCustomers(userList, CrudType.NORMAL);
        }


    }

    //전체 제품정보를 넘겨받아 뿌려주고 모드에 따라서 다른 입력값을 받아옴
    public int printProducts(List<Product> productList, int mode) {
        ScreenControl.CLR();
        System.out.println("|  제품 번호  |  \t\t제품 이름\t\t  |  \t진열 갯수\t  |\t\t\t재고 수량\t\t\t| \t\t제품 가격\t\t | \t등록 날짜\t | \t\t수정 날짜\t\t  |");


        for (Product product : productList) {
            String name = product.getName();
            name = getBlanksLeft(name, Product.Column.NAME_VARCHAR_MAX_COUNT);

            if (product.getDisplayCount() > 0) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
            } else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            }
            System.out.printf("|\t\t%4d  \t|" +
                            "\t %24s \t|" +
                            "\t %10d \t|" +
                            "\t%10d\t|" +
                            "\t%10d\t|" +
                            "\t%s\t|" +
                            "\t%s\t|\n"
                    ,
                    product.getNum(),
                    name,
                    product.getDisplayCount(),
                    product.getInventoryCount(),
                    product.getPrice(),
                    product.getAddTime().toString(),
                    product.getUpdateTime().toString()
            );
            ScreenControl.ColorReset();
        }

        switch (mode) {
            case CrudType.UPDATE:
                System.out.printf("변경할 제품번호를 입력하세요 (취소 : 0번) : ");
                ScreenControl.ColorReset();
                int record = ScanInput.scanInt();
                return record;
            case CrudType.DELETE:
                System.out.printf("삭제할 제품번호를 입력하세요 (취소 : 0번) : ");
                ScreenControl.ColorReset();
                int record1 = ScanInput.scanInt();
                return record1;
            case CrudType.NORMAL:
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

    //전체 회원정보를 넘겨받아 뿌려주고 모드에 따라서 다른 입력값을 받아옴
    public int printCustomers(List<User> userList, int mode) {
        System.out.println("|   회원 번호   |       회원  아이디            |         회원 이름             |    회원 전화번호   |      보유금액     |        가입 날짜        |       마지막 로그인     |");

        for (User user : userList) {
            String name = user.getName();
            String id = user.getId();
            String phone = user.getPhone();
            name = getBlanksLeft(name, User.Column.NAME_VARCHAR_MAX_COUNT);
            id = getBlanksRight(id, User.Column.ID_VARCHAR_MAX_COUNT);
            phone = getBlanksRight(phone, User.Column.PHONE_VARCHAR_MAX_COUNT);

            System.out.printf("|       %4d    |" +
                            "    %24s   |" +
                            "     %20s   |" +
                            "   %s   |" +
                            "  %15d  |" +
                            "  %s  |" +
                            "  %s  |\n",
                    user.getNum(),
                    id,
                    name,
                    phone,
                    user.getMainCardNum(),
                    user.getFirstDate().toString(),
                    user.getLastDate().toString()
            );
        }
        switch (mode) {
            case CrudType.UPDATE:
                System.out.printf("변경할 회원번호를 입력하세요 : ");
                ScreenControl.ColorReset();
                int record = ScanInput.scanInt();
                return record;
            case CrudType.DELETE:
                System.out.printf("삭제할 회원번호를 입력하세요 : ");
                ScreenControl.ColorReset();
                int record1 = ScanInput.scanInt();
                return record1;
            case CrudType.NORMAL:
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

    //회원정보를 가져와서 뿌려주고 삭제할 값을 받아서 삭제함
    public void deletUserView() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_CYAN);
        int record = AllUserView(CrudType.DELETE);
        UserView suv = new UserView();
        User user = userService.findUserNum(record);
        if (user == null) {
            System.out.println("데이터가 잘못되었습니다.");
            SyetemSleep.shortSleep();
        } else {
            suv.deleteUserView(record);
            SyetemSleep.shortSleep();
        }
    }

    //회원정보 메인메뉴 뷰
    public void UserManagementView() {
        while (true) {
            ScreenControl.OpenScreen(ConsoleColor.FONT_PURPLE);
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                     회원 관리                       |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   1. 회원 리스트 보기   |    2.  회원 검색 하기     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   3. 회원 등록 하기     |    4.  회원 수정 하기     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   5. 회원 삭제 하기     |    6. 이전메뉴 돌아가기   |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print("원하시는 메뉴 번호를 입력하세요 : ");
            ScreenControl.ColorReset();
            int pageNum = ScanInput.scanInt();
            switch (pageNum) {
                case 1:
                    AllUserView(CrudType.NORMAL);
                    break;
                case 2:
                    readUserView();
                    break;
                case 3:
                    createUserView();
                    break;
                case 4:
                    updateUserView();
                    break;
                case 5:
                    deletUserView();
                    break;
                case 6:
                    return;
            }
        }

    }

    //제품을 등록하는 뷰
    public void createProductView(String keyword) {
        ScreenControl.CLR();
        System.out.println("+-----------------------------------------------------+");
        System.out.println(keyword);
        System.out.println("+-----------------------------------------------------+");
        int inventoryCount;
        String name;
        int displayCount;
        int price;
        while (true) {
            System.out.print("제품 이름을 입력하세요 : ");
            name = ScanInput.scanStrln();
            if (name.equals("")) return;
            if (true == checkString(name, "제품 이름을 " + name + "(으)로 설정할까요? ")) {
                break;
            }
        }
        while (true) {
            System.out.print("총 재고 갯수를 입력하세요 (취소 : 0): ");
            inventoryCount = ScanInput.scanInt();
            if (inventoryCount == 0) return;
            if (true == checkString(String.valueOf(inventoryCount), "총 재고 갯수를 " + inventoryCount + "(으)로 설정할까요? ")) {
                break;
            }
        }
        displayCount = checkDisplayCount(inventoryCount);
        while (true) {
            System.out.print("판매 가격을 입력하세요 (취소 : 0): ");
            price = ScanInput.scanInt();
            if (price == 0) return;
            if (true == checkString(String.valueOf(price), "판매 가격을 " + price + "으로 설정할까요? ")) {
                break;
            }
        }
        Timestamp nowTimestamp = new Timestamp(System.currentTimeMillis());
        productService.input(ProductDTO
                .makeDto(0, name, displayCount, nowTimestamp, nowTimestamp, inventoryCount, price));
    }

    //회원정보 메인메뉴 뷰
    public void productMainview() {
        while (true) {
            ScreenControl.OpenScreen(ConsoleColor.FONT_PURPLE);
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                    제품  페이지                     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   1. 제품 리스트 보기   |   2.  제품 검색 하기      |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   3.  제품 등록 하기    |   4.  제품 수정 하기      |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   5.  제품 삭제 하기    |   6. 이전메뉴 돌아가기    |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print("원하시는 메뉴 번호를 입력하세요 : ");
            ScreenControl.ColorReset();
            int pageNum = ScanInput.scanInt();
            switch (pageNum) {
                case 1:
                    AllProductView(CrudType.NORMAL);
                    break;
                case 2:
                    readProductView();
                    break;
                case 3:
                    createProductView(PRODUCT_ADD_PRINT);
                    break;
                case 4:
                    updateProductView();
                    break;
                case 5:
                    deleteProductView();
                    break;
                case 6:
                    return;
            }
        }
    }

    public void printAcounttingBook(List<PaymentAccountDTO> paymentAccountDtoList) {

        System.out.println("|  거래번호 | 거래성사번호  | 제품번호 |          제품 이름            |  거래 갯수  |  고객번호   |  고객 아이디  |        결 제 일         |  결제 상태  | 결제 금액 |");

        for (PaymentAccountDTO paymentAccountDTO : paymentAccountDtoList) {
            if (paymentAccountDTO.getPay_satus() == PaymentHistory.Column.STATUS_SUCCESS) {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_GREEN);
            } else {
                ScreenControl.ColorSetScreen(ConsoleColor.FONT_RED);
            }
            System.out.printf("|    %4d   |" +
                            "        %4d   |" +
                            "  %4d    |" +
                            "  %20s   |" +
                            "     %4d    |" +
                            "     %4d    |" +
                            "      %s  |" +
                            "  %s  |" +
                            "     %d    |" +
                            "    %d   |\n",
                    paymentAccountDTO.getAcnt_num(),
                    paymentAccountDTO.getAcnt_pay_num(),
                    paymentAccountDTO.getProduct_num(),
                    paymentAccountDTO.getProduct_name(),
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

    public void showAcounttingBook() {
        List<PaymentAccountDTO> paymentAccountDTOList = processService.allAccountHistoryFind();
        printAcounttingBook(paymentAccountDTOList);
    }


    public void readProductView() {
        ScreenControl.OpenScreen(ConsoleColor.FONT_RED);
        while (true) {
            ScreenControl.OpenScreen(ConsoleColor.FONT_BLUE);
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                     제품 관리                       |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   1. 제품번호로 검색    |   2. 제품 이름으로 검색   |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|   3.    돌아가기        |                           |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.print("제품정보를 검색할 방법을 입력 : ");
            int SerchNum = ScanInput.scanInt();
            String name = "";
            switch (SerchNum) {
                case SearchType.PRODUCT_NUM:
                    name = "번호를";
                    break;
                case SearchType.PRODUCT_NAME:
                    name = "이름을";
                    break;
                case 3:
                    return;
                default:
                    continue;
            }
            System.out.printf("검색할 " + name + " 입력하세요 : ");
            String keyword = ScanInput.scanStr();
            List<Product> productList = productService.findKeyWord(SerchNum, keyword);
            if (!productList.iterator().hasNext()) {
                System.out.println("데이터가 없습니다.");
                ScreenControl.ColorReset();
                SyetemSleep.shortSleep();
                return;
            }
            printProducts(productList, CrudType.NORMAL);
        }

    }


    public void deleteProductView() {
        ScreenControl.ColorSetScreen(ConsoleColor.FONT_YELLOW);
        int record;
        while (true) {
            record = AllProductView(CrudType.DELETE);
            if (true == checkString(String.valueOf(record), "제품번호 " + String.valueOf(record) + "번을 삭제하시겠습니까?"))
                break;
        }
        Product product = productService.findProduct(record);
        if (product == null) {
            System.out.println("데이터가 잘못되었습니다.");
            SyetemSleep.shortSleep();
        } else {
            productService.delete(record);
            SyetemSleep.shortSleep();
        }
    }

    public void adminMain() {
        while (true) {
            String consolColor = ConsoleColor.FONT_WHITE;
            String consoleBackColor = ConsoleColor.BACKGROUND_BLACK;
            String consolReset = ConsoleColor.RESET;
            System.out.printf(consoleBackColor + consolColor);
            ScreenCleaner.ClrScreen();
            System.out.println("+-----------------------------------------------------+");
            System.out.println("|                   관리자  페이지                    |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|    1. 제품 관리 하기    |     2. 회원 관리 하기     |");
            System.out.println("+-------------------------+---------------------------+");
            System.out.println("|    3. 판매내역 보기     |     4.   로그 아웃        |");
            System.out.println("+-----------------------------------------------------+");
            System.out.print("원하시는 메뉴 번호를 입력하세요 : ");
            System.out.printf(consolReset);
            int pageNum = ScanInput.scanInt();
            switch (pageNum) {
                case 1:
                    productMainview();
                    break;
                case 2:
                    UserManagementView();
                    break;
                case 3:
                    showAcounttingBook();
                    break;
                case 4:
                    userService.LOGOUT();
                    return;
            }
        }


    }
}
