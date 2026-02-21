package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Transaction {
    private LocalDateTime date;
    private double amount;
    private double ceiling;
    private double remanent;
}