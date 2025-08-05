package DAO;

import DTO.AccountingBookDTO;
import dbConnection.MysqlConnection;
import Entity.AccountingBook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountingBookDAO implements CrudInterface {

    @Override
    public int insert(Object object) {
        AccountingBook obj = AccountingBookDTO.fromDto((AccountingBookDTO) object);
        int result = 0;

        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        // 쿼리 작성
        String sql;

        sql = "INSERT INTO " + AccountingBook.Table.TABLE_NAME + "(" +
                AccountingBook.Column.USER_NUM + ", " +
                AccountingBook.Column.PAYMENT_NUM + ", " +
                AccountingBook.Column.PRODUCT_NUM + ", " +
                AccountingBook.Column.PRODUCT_COUNT + ") " +
                " VALUES (?,?,?,?)";
        try {
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1, obj.getCusNum());
            psmt.setInt(2, obj.getPayNum());
            psmt.setInt(3, obj.getProductNum());
            psmt.setInt(4, obj.getProductCount());
            result = psmt.executeUpdate();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(result);
        return result;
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
        List<Object> objectList = new ArrayList<>();



        return objectList;
    }
    public int getLastone(){

        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        ResultSet rs = null;
        AccountingBook accountingBook = null;


        String sql = "SELECT " + AccountingBook.Column.NUM +
                " FROM " + AccountingBook.Table.TABLE_NAME +
                " ORDER BY " + AccountingBook.Column.NUM + " DESC "+
                " LIMIT 1";
        try {
            psmt = conn.prepareStatement(sql);
            rs = psmt.executeQuery();

            while (rs.next()) {
                accountingBook = new AccountingBook();
                accountingBook.setNum(rs.getInt(AccountingBook.Column.NUM));
            }
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        if (accountingBook== null)
            return 0;
        else
            return accountingBook.getNum();
    }
    @Override
    public Object getOne(Long id) {
        return null;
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
