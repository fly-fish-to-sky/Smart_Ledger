package com.example.smart_ledger.controller;

import com.example.smart_ledger.common.Result;
import com.example.smart_ledger.dto.Transaction.AddTransactionRequest;
import com.example.smart_ledger.dto.Transaction.UpdateTransactionRequest;
import com.example.smart_ledger.entity.Transaction;
import com.example.smart_ledger.service.api.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/addtransaction")
    public Result<Void> addTransaction(AddTransactionRequest dto) {
        transactionService.addTransaction(dto);
        return Result.success(null, "添加流水成功");
    }

    @GetMapping("/findTransactions")
    public Result<List<Transaction>> findtransactions(String username) {
        List<Transaction> record = transactionService.findtransactions(username);
        return Result.success(record, "查询成功");
    }

    @GetMapping("/deleteTransaction")
    public Result<Void> deleteTransaction(Integer transId) {
        transactionService.deleteTransaction(transId);
        return Result.success(null, "删除成功");
    }

    @GetMapping("/updateType")
    public Result<Void> updateType(UpdateTransactionRequest dto) {
        transactionService.updateType(dto);
        return Result.success(null, "修改成功");
    }
}