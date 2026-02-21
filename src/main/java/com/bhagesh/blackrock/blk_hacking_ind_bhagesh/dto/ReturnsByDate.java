package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReturnsByDate {
    private LocalDateTime start;
    private LocalDateTime end;
    private double amount;
    private double profit;
    private double taxBenefit;
}