package DAO;

import DTO.PaymentAccountDTO;
import dbConnection.MysqlConnection;
import Entity.AccountingBook;
import Entity.PaymentHistory;
import Entity.Product;
import Entity.User;
import Enum.SystemUser;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentAccountDAO implements CrudInterface{
    @Override
    public int insert(Object object) {

        return 0;
    }

    @Override
    public int update(Object object) {
        return 0;
    }

    @Override
    public int delete(Long id) {
        return 0;
    }

    @Override
    public List<Object> getListAll() {
        List<Object> paymentAccountDTOList = new ArrayList<>();

        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        ResultSet rs = null;

        String sql = "SELECT " + AccountingBook.Column.NUM + ", " +
                AccountingBook.Column.PRODUCT_COUNT + ", " +
                AccountingBook.Column.PAYMENT_NUM + ", " +
                User.Column.NUM + ", " +
                User.Column.ID + ", " +
                PaymentHistory.Column.DATE + ", " +
                PaymentHistory.Column.STATUS + ", " +
                PaymentHistory.Column.AMOUNT + ", " +
                Product.Column.NUM + ", " +
                Product.Column.NAME +
                " FROM " + AccountingBook.Table.TABLE_NAME +
                " INNER JOIN " + PaymentHistory.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.NUM + " = " + PaymentHistory.Column.NUM +
                " INNER JOIN " + User.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.USER_NUM + " = " + User.Column.NUM +
                " INNER JOIN " + Product.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.PRODUCT_NUM + " = " + Product.Column.NUM +
                " ORDER BY " + AccountingBook.Column.NUM +" ASC";
        try {
            psmt = conn.prepareStatement(sql);
            rs = psmt.executeQuery();

            while (rs.next()) {
                PaymentAccountDTO paymentAccountDTO= new PaymentAccountDTO();
                paymentAccountDTO.setAcnt_num(rs.getInt(AccountingBook.Column.NUM));
                paymentAccountDTO.setAcnt_product_count(rs.getInt(AccountingBook.Column.PRODUCT_COUNT));
                paymentAccountDTO.setAcnt_pay_num(rs.getInt(AccountingBook.Column.PAYMENT_NUM));
                paymentAccountDTO.setCus_num(rs.getInt(User.Column.NUM));
                paymentAccountDTO.setCus_id(rs.getString(User.Column.ID));
                paymentAccountDTO.setPay_date(rs.getTimestamp(PaymentHistory.Column.DATE));
                paymentAccountDTO.setPay_satus(rs.getInt(PaymentHistory.Column.STATUS));
                paymentAccountDTO.setPay_amount(rs.getInt(PaymentHistory.Column.AMOUNT));
                paymentAccountDTO.setAcnt_pay_num(rs.getInt(Product.Column.NUM));
                paymentAccountDTO.setProduct_name(rs.getString(Product.Column.NAME));
                paymentAccountDTOList.add(paymentAccountDTO);
            }
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return paymentAccountDTOList;
    }

    @Override
    public Object getOne(Long id){
        Object object =null;
        return object;
    }
    public List<Object> getOneList() {
        List<Object> paymentAccountDTOList = new ArrayList<>();

        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        ResultSet rs = null;

        String sql = "SELECT " + AccountingBook.Column.NUM + ", " +
                AccountingBook.Column.PRODUCT_COUNT + ", " +
                AccountingBook.Column.PAYMENT_NUM + ", " +
                User.Column.NUM + ", " +
                User.Column.ID + ", " +
                PaymentHistory.Column.DATE + ", " +
                PaymentHistory.Column.STATUS + ", " +
                PaymentHistory.Column.AMOUNT + ", " +
                Product.Column.NUM + ", " +
                Product.Column.NAME +
                " FROM " + AccountingBook.Table.TABLE_NAME +
                " INNER JOIN " + PaymentHistory.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.NUM + " = " + PaymentHistory.Column.NUM +
                " INNER JOIN " + User.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.USER_NUM + " = " + User.Column.NUM +
                " INNER JOIN " + Product.Table.TABLE_NAME +
                " ON " + AccountingBook.Column.PRODUCT_NUM + " = " + Product.Column.NUM +
                " WHERE " + User.Column.NUM +" = ? " +
                " ORDER BY " + AccountingBook.Column.NUM +" ASC";
        try {
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1, SystemUser.getUser().getNum());
            rs = psmt.executeQuery();

            while (rs.next()) {
                PaymentAccountDTO paymentAccountDTO= new PaymentAccountDTO();
                paymentAccountDTO.setAcnt_num(rs.getInt(AccountingBook.Column.NUM));
                paymentAccountDTO.setAcnt_product_count(rs.getInt(AccountingBook.Column.PRODUCT_COUNT));
                paymentAccountDTO.setAcnt_pay_num(rs.getInt(AccountingBook.Column.PAYMENT_NUM));
                paymentAccountDTO.setCus_num(rs.getInt(User.Column.NUM));
                paymentAccountDTO.setCus_id(rs.getString(User.Column.ID));
                paymentAccountDTO.setPay_date(rs.getTimestamp(PaymentHistory.Column.DATE));
                paymentAccountDTO.setPay_satus(rs.getInt(PaymentHistory.Column.STATUS));
                paymentAccountDTO.setPay_amount(rs.getInt(PaymentHistory.Column.AMOUNT));
                paymentAccountDTO.setAcnt_pay_num(rs.getInt(Product.Column.NUM));
                paymentAccountDTO.setProduct_name(rs.getString(Product.Column.NAME));
                paymentAccountDTOList.add(paymentAccountDTO);
            }
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return paymentAccountDTOList;
    }

    @Override
    public Object getOne(String id) {
        return null;
    }

    @Override
    public List<Object> searchKeyword(int num, String keyword) {
        List<Object> objectList = new ArrayList<>();



        return objectList;
    }
}
