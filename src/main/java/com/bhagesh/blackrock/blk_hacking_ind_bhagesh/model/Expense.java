package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Expense {
    private LocalDateTime date;
    private double amount;
}