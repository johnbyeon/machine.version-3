package DAO;

import DTO.CreditCardDTO;
import dbConnection.MysqlConnection;
import Entity.CreditCard;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CreditCardDAO implements CrudInterface{
    @Override
    public int insert(Object object) {
        CreditCard obj = (CreditCard) object;
        int result = 0;

        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        // 쿼리 작성
        String sql;

        sql = "INSERT INTO " + CreditCard.Table.TABLE_NAME + "(" +
                CreditCard.Column.CARD_NUM + ", " +
                CreditCard.Column.USER_NUM + ", " +
                CreditCard.Column.USE_STATUS + ") " +
                " VALUES (?,?,?)";
        try {
            psmt = conn.prepareStatement(sql);
            psmt.setString(1, obj.getCardNum());
            psmt.setInt(2, obj.getCusNum());
            psmt.setInt(3, obj.getUseStatus());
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
        CreditCard obj = (CreditCard) object;
        int result = 0;

//		System.out.println("DAO insert");
        // 전달된 telBook DB에 저장

        Connection conn = MysqlConnection.getConnection();
        // 쿼리 실어보낼 아이
        PreparedStatement psmt = null;
        // 쿼리 작성
        String sql = "UPDATE " + CreditCard.Table.TABLE_NAME +
                " SET " + CreditCard.Column.USE_STATUS + " = ?, " +
                CreditCard.Column.BALANCE + " = ? " +
                " WHERE " + CreditCard.Column.NUM + " = ?";
        try {
            psmt = conn.prepareStatement(sql);
            psmt.setInt(1, obj.getUseStatus());
            psmt.setInt(2, obj.getCardBalance());
            psmt.setInt(3, obj.getNum());
            result = psmt.executeUpdate();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return result;
    }
    @Override
    public int delete(Long num) {
        int result = 0;

        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        String sql = "DELETE FROM " + CreditCard.Table.TABLE_NAME +
                " WHERE " + CreditCard.Column.NUM + " = ?";

        try {
            psmt = conn.prepareCall(sql);
            psmt.setLong(1, num);
            result = psmt.executeUpdate();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return result;
    }

    @Override
    public List<Object> getListAll() {
        //System.out.println("DAO getListAll");

        // RecordSet을 하나씩 읽어서 담을 TelBook entity 리스트 선언
        List<Object> creditCardDTOList = new ArrayList<>();

        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        ResultSet rs = null;

        String sql = "SELECT " + CreditCard.Column.NUM + ", " +
                CreditCard.Column.USER_NUM + ", " +
                CreditCard.Column.CARD_NUM + ", " +
                CreditCard.Column.BALANCE + ", " +
                CreditCard.Column.FIRST_DATE + ", " +
                CreditCard.Column.USE_STATUS +
                " FROM " + CreditCard.Table.TABLE_NAME + " ORDER BY " + CreditCard.Column.USER_NUM;
        try {
            psmt = conn.prepareStatement(sql);
            rs = psmt.executeQuery();

            while (rs.next()) {
                CreditCardDTO creditCardDTO = new CreditCardDTO();
                creditCardDTO.setNum(rs.getInt(CreditCard.Column.NUM));
                creditCardDTO.setCusNum(rs.getInt(CreditCard.Column.USER_NUM));
                creditCardDTO.setCardNum(rs.getString(CreditCard.Column.CARD_NUM));
                creditCardDTO.setCardBalance(rs.getInt(CreditCard.Column.BALANCE));
                creditCardDTO.setFirstDate(rs.getTimestamp(CreditCard.Column.FIRST_DATE));
                creditCardDTO.setUseStatus(rs.getInt(CreditCard.Column.USE_STATUS));
                creditCardDTOList.add(creditCardDTO);
            }
            rs.close();
            psmt.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return creditCardDTOList;
    }

    @Override
    public Object getOne(Long num) {
        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM " + CreditCard.Table.TABLE_NAME +
                " WHERE " + CreditCard.Column.NUM + " = ?";
        CreditCardDTO creditCardDTO = null;

        try {
            psmt = conn.prepareStatement(sql);
            psmt.setLong(1, num);

            rs = psmt.executeQuery();
            // 갖고온 데이터를 TelBook에 담아서 리턴
            while (rs.next()) {
                creditCardDTO = new CreditCardDTO();
                creditCardDTO.setNum(rs.getInt(CreditCard.Column.NUM));
                creditCardDTO.setCusNum(rs.getInt(CreditCard.Column.USER_NUM));
                creditCardDTO.setCardNum(rs.getString(CreditCard.Column.CARD_NUM));
                creditCardDTO.setCardBalance(rs.getInt(CreditCard.Column.BALANCE));
                creditCardDTO.setFirstDate(rs.getTimestamp(CreditCard.Column.FIRST_DATE));
                creditCardDTO.setUseStatus(rs.getInt(CreditCard.Column.USE_STATUS));
            }
            rs.close();
            psmt.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return creditCardDTO;
    }

    @Override
    public Object getOne(String Card) {
        Connection conn = MysqlConnection.getConnection();
        PreparedStatement psmt = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM " + CreditCard.Table.TABLE_NAME +
                " WHERE " + CreditCard.Column.CARD_NUM + " = ?";
        CreditCardDTO creditCardDTO = null;

        try {
            psmt = conn.prepareStatement(sql);
            psmt.setString(1, Card);

            rs = psmt.executeQuery();
            // 갖고온 데이터를 TelBook에 담아서 리턴
            while (rs.next()) {
                creditCardDTO = new CreditCardDTO();
                creditCardDTO.setNum(rs.getInt(CreditCard.Column.NUM));
                creditCardDTO.setCusNum(rs.getInt(CreditCard.Column.USER_NUM));
                creditCardDTO.setCardNum(rs.getString(CreditCard.Column.CARD_NUM));
                creditCardDTO.setCardBalance(rs.getInt(CreditCard.Column.BALANCE));
                creditCardDTO.setFirstDate(rs.getTimestamp(CreditCard.Column.FIRST_DATE));
                creditCardDTO.setUseStatus(rs.getInt(CreditCard.Column.USE_STATUS));
            }
            rs.close();
            psmt.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return creditCardDTO;
    }

    @Override
    public List<Object> searchKeyword(int num, String keyword) {
        List<Object> objectList = new ArrayList<>();



        return objectList;
    }

}
