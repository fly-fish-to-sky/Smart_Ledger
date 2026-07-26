package com.example.smart_ledger.mapper;

import com.example.smart_ledger.entity.Transaction;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface TransactionMapper {
    // 新增流水，新增payer、receiver字段
    @Insert("INSERT INTO transaction(user_id, amount, type, create_time, payer, receiver) " +
            "VALUES(#{userId}, #{amount}, #{type},#{createTime}, #{payer}, #{receiver})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertTransaction(Transaction transaction);

    @Select("SELECT t.*, u.username FROM transaction t LEFT JOIN user u ON t.user_id = u.id WHERE t.user_id = #{userId}")
    List<Transaction> selectByUserId(Integer userId);

    @Select("SELECT * FROM transaction WHERE id = #{id}")
    Transaction selectById(Integer id);

    @Delete("DELETE FROM `transaction` WHERE id=#{id}")
    void deleteById(Integer id);

    @Update("UPDATE `transaction` SET type=#{type} WHERE id=#{transId}")
    void updateType(@Param("type")String type,@Param("transId")Integer transId);
}