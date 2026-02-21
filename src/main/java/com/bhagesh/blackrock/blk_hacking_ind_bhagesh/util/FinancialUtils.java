package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.util;

public class FinancialUtils {

    public static double calculateCeiling(double amount) {
        return Math.ceil(amount / 100.0) * 100;
    }

    public static double calculateRemanent(double amount) {
        return calculateCeiling(amount) - amount;
    }
}