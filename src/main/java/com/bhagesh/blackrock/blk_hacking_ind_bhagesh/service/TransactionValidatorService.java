package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.InvalidTransaction;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.ValidatorResponse;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TransactionValidatorService {

    public ValidatorResponse validate(double wage, List<Transaction> transactions) {

        List<Transaction> valid = new ArrayList<>();
        List<InvalidTransaction> invalid = new ArrayList<>();
        Set<LocalDateTime> seenDates = new HashSet<>();

        for (Transaction tx : transactions) {

            if (tx.getAmount() < 0) {
                invalid.add(buildInvalid(tx, "Amount cannot be negative"));
                continue;
            }

            if (!seenDates.add(tx.getDate())) {
                invalid.add(buildInvalid(tx, "Duplicate timestamp"));
                continue;
            }

            valid.add(tx);
        }

        ValidatorResponse response = new ValidatorResponse();
        response.setValid(valid);
        response.setInvalid(invalid);
        return response;
    }

    private InvalidTransaction buildInvalid(Transaction tx, String message) {
        InvalidTransaction invalid = new InvalidTransaction();
        invalid.setDate(tx.getDate());
        invalid.setAmount(tx.getAmount());
        invalid.setCeiling(tx.getCeiling());
        invalid.setRemanent(tx.getRemanent());
        invalid.setMessage(message);
        return invalid;
    }
}