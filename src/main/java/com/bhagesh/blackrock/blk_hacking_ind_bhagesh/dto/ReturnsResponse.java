package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto;

import lombok.Data;
import java.util.List;

@Data
public class ReturnsResponse {
    private double transactionsTotalAmount;
    private double transactionsTotalCeiling;
    private List<ReturnsByDate> savingsByDates;
}