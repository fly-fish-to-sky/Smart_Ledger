package com.example.smart_ledger.controller;

import com.example.smart_ledger.dto.Transaction.UpdateTransactionRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.smart_ledger.entity.Transaction;
import com.example.smart_ledger.service.api.TransactionService;
import java.util.List;
import com.example.smart_ledger.dto.Transaction.AddTransactionRequest;

@RestController
@RequestMapping("/transaction")

public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService){
        this.transactionService=transactionService;
    }

    @GetMapping("/addtransaction")
    public String addTransaction(AddTransactionRequest dto){
        try{
            transactionService.addTransaction(dto);
            return "添加流水成功";
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }

    @GetMapping("/findTransactions")
    public String findtransactions(String username){
        try{
            List<Transaction>record=transactionService.findtransactions(username);
            return "查询成功，该用户所有交易为:\n"+record;
        }
        catch (RuntimeException e){
            return "查询失败，报错信息:"+e.getMessage();
        }
    }

    @GetMapping("/deleteTransaction")
    public String deleteTransaction(Integer transId){
        try {
            transactionService.deleteTransaction(transId);
            return "删除成功";
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }

    @GetMapping("/updateType")
    public String updateType(UpdateTransactionRequest dto){
        try{
            transactionService.updateType(dto);
            return "修改成功";
        }
        catch (RuntimeException e){
            return e.getMessage();
        }
    }
}
