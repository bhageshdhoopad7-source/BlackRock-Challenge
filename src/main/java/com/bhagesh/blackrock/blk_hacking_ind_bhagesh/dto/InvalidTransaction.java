package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Transaction;
import lombok.Data;

@Data
public class InvalidTransaction extends Transaction {
    private String message;
}