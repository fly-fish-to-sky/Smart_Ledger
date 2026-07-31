package com.example.smart_ledger.service.impl;

import com.example.smart_ledger.dto.Transaction.UpdateTransactionRequest;
import com.example.smart_ledger.service.api.TransactionService;
import com.example.smart_ledger.entity.Transaction;
import com.example.smart_ledger.mapper.TransactionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.smart_ledger.dto.Transaction.AddTransactionRequest;
import com.example.smart_ledger.mapper.UserMapper;
import com.example.smart_ledger.entity.User;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionMapper TransactionMapper;
    private final UserMapper UserMapper;

    public TransactionServiceImpl(TransactionMapper TransactionMapper,UserMapper UserMapper){
        this.UserMapper=UserMapper;
        this.TransactionMapper=TransactionMapper;
    }

    @Override
    public void addTransaction(AddTransactionRequest dto) {
        // 1.校验用户名，只查询一次用户
        String username = dto.getUsername();
        if (username == null || username.trim().isEmpty()) {
            throw new RuntimeException("请检查用户名输入");
        }
        User user = UserMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户名不存在");
        }

        Transaction transaction = new Transaction();
        transaction.setUserId(user.getId());

        // 2.校验付款人
        String payer = dto.getPayer();
        if (payer == null || payer.trim().isEmpty()) {
            throw new RuntimeException("检查付款人输入");
        }
        transaction.setPayer(payer);

        // 3.校验收款人
        String receiver = dto.getReceiver();
        if (receiver == null || receiver.trim().isEmpty()) {
            throw new RuntimeException("检查收款人输入");
        }
        transaction.setReceiver(receiver);

        // 4.校验交易类型
        String type = dto.getType();
        if (type == null || type.trim().isEmpty()) {
            throw new RuntimeException("请检查付款类型");
        }
        transaction.setType(type);

        // 5.校验金额
        BigDecimal amount = dto.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("金额不能为负数或空");
        }
        transaction.setAmount(amount);

        // 6.插入流水记录
        TransactionMapper.insertTransaction(transaction);

        // 7.同步更新用户总收入/总支出（修复字符串匹配bug）
        if ("收入".equals(type)) {
            UserMapper.addIncome(user.getId(), amount);
        } else {
            UserMapper.addExpend(user.getId(), amount);
        }
    }

    @Override
    public List<Transaction> findtransactions(String username){
        User user=UserMapper.selectByUsername(username);
        if(user==null){
            throw new RuntimeException("未查询到该用户");
        }
        Integer userid=user.getId();
        List<Transaction>recordList= TransactionMapper.selectByUserId(userid);
        if(recordList.isEmpty()){
            throw new RuntimeException("该用户尚未有流水");
        }
        return recordList;
    }

    @Override
    public void deleteTransaction(Integer transId){
        if(TransactionMapper.selectById(transId)==null){
            throw new RuntimeException("未查询到该id");
        }
        TransactionMapper.deleteById(transId);
    }

    @Override
    public void updateType(UpdateTransactionRequest dto){
        String username= dto.getUsername();
        User user=UserMapper.selectByUsername(username);
        if(username==null||user==null){
            throw new RuntimeException("检查用户输入");
        }
        if(dto.getPassword()==null||!user.getPassword().equals(dto.getPassword())){
            throw new RuntimeException("密码错误");
        }
        Integer transId=dto.getTransId();
        if(transId==null||TransactionMapper.selectById(transId)==null){
            throw new RuntimeException("检查流水输入");
        }
        String type= dto.getType();
        if(type==null||type.isBlank()){
            throw new RuntimeException("类型不能为空");
        }
        TransactionMapper.updateType(type, transId);
    }
}
