package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Expense;
import lombok.Data;
import java.util.List;

@Data
public class ParseTransactionsRequest {
    private List<Expense> expenses;
}