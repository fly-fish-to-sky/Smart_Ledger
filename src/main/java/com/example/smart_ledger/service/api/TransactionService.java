package com.example.smart_ledger.service.api;

import com.example.smart_ledger.dto.Transaction.UpdateTransactionRequest;
import com.example.smart_ledger.entity.Transaction;
import java.util.List;
import com.example.smart_ledger.dto.Transaction.AddTransactionRequest;

public interface TransactionService {
    void addTransaction(AddTransactionRequest dto);
    List<Transaction> findtransactions(String username);
    void deleteTransaction(Integer transId);
    void updateType(UpdateTransactionRequest dto);
}
