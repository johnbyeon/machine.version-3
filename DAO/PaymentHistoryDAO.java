package DAO;

import DTO.PaymentHistoryDTO;
import dbConnection.MysqlConnection;
import Entity.PaymentHistory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class PaymentHistoryDAO implements CrudInterface{
    @Override
    public int insert(Object object) {
        PaymentHistory obj = PaymentHistoryDTO.fromDto((PaymentHistoryDTO) object);
        int result = 0;

        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        // 쿼리 작성
        String sql;

        sql = "INSERT INTO " + PaymentHistory.Table.TABLE_NAME + "(" +
                PaymentHistory.Column.CREDIT_NUM + ", " +
                PaymentHistory.Column.STATUS + ", " +
                PaymentHistory.Column.AMOUNT + ", " +
                PaymentHistory.Column.BALANCE + ") " +
                " VALUES (?,?,?,?) ";
        try {
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1, obj.getCreNum());
            psmt.setInt(2, obj.getStatus());
            psmt.setInt(3, obj.getAmount());
            psmt.setInt(4, obj.getBalance());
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
        return Collections.emptyList();
    }

    @Override
    public Object getOne(Long num) {
        return null;
    }
    public int getLastone(){
        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        ResultSet rs = null;
        PaymentHistory paymentHistory = null;


        String sql = "SELECT " + PaymentHistory.Column.NUM +
                " FROM " + PaymentHistory.Table.TABLE_NAME +
                " ORDER BY " + PaymentHistory.Column.NUM + " DESC "+
                " LIMIT 1";
        try {
            psmt = conn.prepareStatement(sql);
            rs = psmt.executeQuery();

            while (rs.next()) {
                paymentHistory = new PaymentHistory();
                paymentHistory.setNum(rs.getInt(PaymentHistory.Column.NUM));
            }
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        if (paymentHistory== null)
            return 0;
        else
            return paymentHistory.getNum();
    }
    @Override
    public Object getOne(String id) {
        return null;
    }

    @Override
    public List<Object> searchKeyword(int searchNum, String keyword) {
        return Collections.emptyList();
    }
}
