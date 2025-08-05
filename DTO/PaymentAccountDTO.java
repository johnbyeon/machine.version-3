package DTO;

import java.sql.Timestamp;

public class PaymentAccountDTO {
    private int acnt_num;
    private int acnt_pay_num;
    private int acnt_product_count;
    private int cus_num;
    private String cus_id;
    private Timestamp pay_date;
    private int pay_satus;
    private int pay_amount;
    private int product_num;
    private String product_name;
    public PaymentAccountDTO(){}
    public PaymentAccountDTO(String product_name, int product_num, int pay_amount, int pay_satus, Timestamp pay_date, String cus_id, int cus_num, int acnt_product_count, int acnt_pay_num, int acnt_num) {
        this.product_name = product_name;
        this.product_num = product_num;
        this.pay_amount = pay_amount;
        this.pay_satus = pay_satus;
        this.pay_date = pay_date;
        this.cus_id = cus_id;
        this.cus_num = cus_num;
        this.acnt_product_count = acnt_product_count;
        this.acnt_pay_num = acnt_pay_num;
        this.acnt_num = acnt_num;
    }






    public void setPay_satus(int pay_satus) {
        this.pay_satus = pay_satus;
    }
    public void setPay_amount(int pay_amount) {
        this.pay_amount = pay_amount;
    }

    public void setAcnt_num(int acnt_num) {
        this.acnt_num = acnt_num;
    }

    public void setCus_num(int cus_num) {
        this.cus_num = cus_num;
    }

    public void setCus_id(String cus_id) {
        this.cus_id = cus_id;
    }

    public void setAcnt_pay_num(int acnt_pay_num) {
        this.acnt_pay_num = acnt_pay_num;
    }

    public void setProduct_num(int product_num) {
        this.product_num = product_num;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setAcnt_product_count(int acnt_product_count) {
        this.acnt_product_count = acnt_product_count;
    }

    public void setPay_date(Timestamp pay_date) {
        this.pay_date = pay_date;
    }

    public int getPay_satus() {
        return pay_satus;
    }

    public int getCus_num() {
        return cus_num;
    }

    public int getAcnt_num() {
        return acnt_num;
    }

    public String getCus_id() {
        return cus_id;
    }

    public int getAcnt_pay_num() {
        return acnt_pay_num;
    }

    public int getProduct_num() {
        return product_num;
    }

    public String getProduct_name() {
        return product_name;
    }

    public int getAcnt_product_count() {
        return acnt_product_count;
    }

    public int getPay_amount() {
        return pay_amount;
    }

    public Timestamp getPay_date() {
        return pay_date;
    }






}
