package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Transaction;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class ParseTransactionsResponse {
    private List<Transaction> transactions;
    private double totalAmount;
    private double totalCeiling;
    private double totalRemanent;
}