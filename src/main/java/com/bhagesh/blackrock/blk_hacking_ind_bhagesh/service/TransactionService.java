package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.ParseTransactionsResponse;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Expense;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Transaction;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.util.FinancialUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    public ParseTransactionsResponse parse(List<Expense> expenses) {

        List<Transaction> transactions = new ArrayList<>();

        double totalAmount = 0;
        double totalCeiling = 0;
        double totalRemanent = 0;

        for (Expense expense : expenses) {

            double ceiling = FinancialUtils.calculateCeiling(expense.getAmount());
            double remanent = ceiling - expense.getAmount();

            Transaction tx = new Transaction();
            tx.setDate(expense.getDate());
            tx.setAmount(expense.getAmount());
            tx.setCeiling(ceiling);
            tx.setRemanent(remanent);

            transactions.add(tx);

            totalAmount += expense.getAmount();
            totalCeiling += ceiling;
            totalRemanent += remanent;
        }

        return new ParseTransactionsResponse(
                transactions,
                totalAmount,
                totalCeiling,
                totalRemanent
        );
    }
}