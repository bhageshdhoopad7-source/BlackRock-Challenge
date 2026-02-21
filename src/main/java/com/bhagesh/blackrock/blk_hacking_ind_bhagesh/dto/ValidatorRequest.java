package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Transaction;
import lombok.Data;
import java.util.List;

@Data
public class ValidatorRequest {
    private double wage;
    private List<Transaction> transactions;
}