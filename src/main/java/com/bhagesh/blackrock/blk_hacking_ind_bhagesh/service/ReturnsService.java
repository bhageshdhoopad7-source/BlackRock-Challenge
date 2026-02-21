package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.*;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ReturnsService {

    private static final double NPS_RATE = 0.0711;
    private static final double INDEX_RATE = 0.1449;

    public ReturnsResponse calculateNps(ReturnsRequest request) {
        return calculate(request, NPS_RATE, true);
    }

    public ReturnsResponse calculateIndex(ReturnsRequest request) {
        return calculate(request, INDEX_RATE, false);
    }

    private ReturnsResponse calculate(ReturnsRequest request,
                                      double rate,
                                      boolean isNps) {

        int years = request.getAge() < 60
                ? 60 - request.getAge()
                : 5;

        double inflation = request.getInflation();

        List<ReturnsByDate> results = new ArrayList<>();

        for (KPeriod k : request.getK()) {

            double sum = 0;

            for (Transaction tx : request.getTransactions()) {
                if (isWithin(tx.getDate(), k.getStart(), k.getEnd())) {
                    sum += tx.getRemanent();
                }
            }

            double future = sum * Math.pow(1 + rate, years);
            double realValue = future / Math.pow(1 + inflation, years);

            double taxBenefit = 0;

            if (isNps) {
                double annualIncome = request.getWage() * 12;
                double maxEligible = Math.min(sum,
                        Math.min(annualIncome * 0.10, 200000));

                taxBenefit = calculateTax(annualIncome)
                        - calculateTax(annualIncome - maxEligible);
            }

            results.add(new ReturnsByDate(
                    k.getStart(),
                    k.getEnd(),
                    sum,
                    realValue - sum,
                    taxBenefit
            ));
        }

        ReturnsResponse response = new ReturnsResponse();
        response.setSavingsByDates(results);

        return response;
    }

    private boolean isWithin(LocalDateTime date,
                             LocalDateTime start,
                             LocalDateTime end) {
        return !date.isBefore(start) && !date.isAfter(end);
    }

    private double calculateTax(double income) {

        if (income <= 700000) return 0;

        double tax = 0;

        if (income > 1500000) {
            tax += (income - 1500000) * 0.30;
            income = 1500000;
        }
        if (income > 1200000) {
            tax += (income - 1200000) * 0.20;
            income = 1200000;
        }
        if (income > 1000000) {
            tax += (income - 1000000) * 0.15;
            income = 1000000;
        }
        if (income > 700000) {
            tax += (income - 700000) * 0.10;
        }

        return tax;
    }
}