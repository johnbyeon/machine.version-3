package DTO;

import Entity.AccountingBook;
import Entity.CreditCard;

import java.sql.Timestamp;

public class CreditCardDTO {

    private int num;
    private int cusNum;
    private String cardNum;
    private int cardBalance;
    private Timestamp firstDate;
    private int useStatus;
    public CreditCardDTO(){}
    public CreditCardDTO(int num, int cusNum, String cardNum, int cardBalance, Timestamp firstDate, int useStatus) {
        this.num = num;
        this.cusNum = cusNum;
        this.cardNum = cardNum;
        this.cardBalance = cardBalance;
        this.firstDate = firstDate;
        this.useStatus = useStatus;
    }

    public static CreditCard fromDto(CreditCardDTO dto) {
        return new CreditCard(
                dto.getNum(),
                dto.getCusNum(),
                dto.getCardNum(),
                dto.getCardBalance(),
                dto.getFirstDate(),
                dto.getUseStatus()
        );
    }

    // Entity(TelBook)을 TelBookDto로 변환..
    public static CreditCardDTO fromEntity(CreditCard entity) {
        return new CreditCardDTO(
                entity.getNum(),
                entity.getCusNum(),
                entity.getCardNum(),
                entity.getCardBalance(),
                entity.getFirstDate(),
                entity.getUseStatus()
        );

    }

    public void setCardNum(String cardNum) {
        this.cardNum = cardNum;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public void setCusNum(int cusNum) {
        this.cusNum = cusNum;
    }

    public void setCardBalance(int cardBalance) {
        this.cardBalance = cardBalance;
    }

    public void setFirstDate(Timestamp firstDate) {
        this.firstDate = firstDate;
    }

    public void setUseStatus(int useStatus) {
        this.useStatus = useStatus;
    }
    public String getCardNum() {
        return cardNum;
    }

    public int getNum() {
        return num;
    }

    public int getCusNum() {
        return cusNum;
    }

    public int getCardBalance() {
        return cardBalance;
    }

    public Timestamp getFirstDate() {
        return firstDate;
    }

    public int getUseStatus() {
        return useStatus;
    }
}
