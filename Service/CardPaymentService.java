package Service;

import DAO.*;
import DTO.AccountingBookDTO;
import DTO.CreditCardDTO;
import DTO.PaymentHistoryDTO;
import DTO.UserDTO;
import Entity.CreditCard;
import Entity.PaymentHistory;
import Entity.User;
import Enum.SystemUser;
import java.util.ArrayList;
import java.util.List;

public class CardPaymentService {
        CreditCardDAO creditCardDAO = new CreditCardDAO();
        PaymentHistoryDAO paymentHistoryDAO = new PaymentHistoryDAO();
        AccountingBookDAO accountingBookDAO = new AccountingBookDAO();
        UserDAO userDAO = new UserDAO();
    public CreditCard getCard(int keyNum) {
        Long objL = (long) keyNum;
        Object object = creditCardDAO.getOne(objL);
        if (object == null) return null;
        else
            return CreditCardDTO.fromDto((CreditCardDTO) object);
    }
    public CreditCard getCard(String CardNum) {
        Object object = creditCardDAO.getOne(CardNum);
        if (object == null) return null;
        else
            return CreditCardDTO.fromDto((CreditCardDTO) object);
    }
    public List<CreditCardDTO> getAllCardList(){
        List<Object> objectList = creditCardDAO.getListAll();
        if (objectList == null) return null;
        List<CreditCardDTO> creditCardDTOList = new ArrayList<>();
        for (Object o : objectList) {
            CreditCardDTO creditCardDTO = (CreditCardDTO)o;
            creditCardDTOList.add(creditCardDTO);
        }
        return creditCardDTOList;
    }
    public void setPaymentHistory(PaymentHistoryDTO paymentHistoryDTO){
        int result = 0;
        result = paymentHistoryDAO.insert(paymentHistoryDTO);
        if(result > 0) {
            System.out.println("카드 거래명세서가 성공적으로 등록 되었습니다");
        } else {
            System.out.println("카드 거래명세서가 등록 실패했습니다.");
        }
    }
    public void setAccountingBook(AccountingBookDTO accountingBookDTO){
        int result = 0;
        result = accountingBookDAO.insert(accountingBookDTO);
        if(result > 0) {
            System.out.println("판매장부가 성공적으로 등록 되었습니다");
        } else {
            System.out.println("판매장부가 등록 실패했습니다.");
        }
    }
    public int updateBalance(CreditCard object){
            int result = 0;
            result = creditCardDAO.update(object);
            if(result > 0) {
                System.out.println("카드 금액 성공적으로 변경");
            } else {
                System.out.println("카드 금액 변경 실패했습니다.");
            }
            return result;
    }
    public void updateMainCard(int changeMain){
        int result = 0;
        result = userDAO.updateMainCard(changeMain);
        if(result > 0) {
            System.out.println("유저의 메인 카드를 성공적으로 변경");
        } else {
            System.out.println("메인카드 변경 실패했습니다.");
        }

    }
    public int getPaymentHistoryNum() {
        return paymentHistoryDAO.getLastone();
    }
    public void updateCard(CreditCard creditCard)
    {
        int result = 0;
        result = creditCardDAO.update(creditCard);
        if(result > 0) {
            System.out.println("사용카드 성공적으로 변경");

            CreditCard card = CreditCardDTO.fromDto(
                    (CreditCardDTO)creditCardDAO.getOne(
                            creditCard.getCardNum()
                    )
            );
            SystemUser.getUser().setMainCardNum(card.getNum());
        } else {
            System.out.println("사용카드 변경 실패했습니다.");
        }
    }
    public void setNewCard(CreditCard creditCard) {
        int result = 0;
        result = creditCardDAO.insert(creditCard);
        if(result > 0) {
            System.out.println("메인 카드를 성공적으로 등록");

            CreditCard card = CreditCardDTO.fromDto(
                    (CreditCardDTO)creditCardDAO.getOne(
                            creditCard.getCardNum()
                    )
            );
            SystemUser.getUser().setMainCardNum(card.getNum());
        } else {
            System.out.println("메인카드 변경 실패했습니다.");
        }
    }
}
