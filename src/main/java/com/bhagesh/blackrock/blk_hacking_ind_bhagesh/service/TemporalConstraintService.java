package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.*;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TemporalConstraintService {

    public FilterResponse applyConstraints(FilterRequest request) {

        List<Transaction> transactions = request.getTransactions();
        List<QPeriod> qPeriods = request.getQ();
        List<PPeriod> pPeriods = request.getP();
        List<KPeriod> kPeriods = request.getK();

        // STEP 2 & 3 — Apply q and p logic
        for (Transaction tx : transactions) {

            LocalDateTime date = tx.getDate();

            // ---- Q Period Logic (Override) ----
            QPeriod selectedQ = null;

            for (QPeriod q : qPeriods) {
                if (isWithin(date, q.getStart(), q.getEnd())) {

                    if (selectedQ == null ||
                            q.getStart().isAfter(selectedQ.getStart())) {
                        selectedQ = q;
                    }
                }
            }

            if (selectedQ != null) {
                tx.setRemanent(selectedQ.getFixed());
            }

            // ---- P Period Logic (Addition) ----
            double extraTotal = 0;

            for (PPeriod p : pPeriods) {
                if (isWithin(date, p.getStart(), p.getEnd())) {
                    extraTotal += p.getExtra();
                }
            }

            tx.setRemanent(tx.getRemanent() + extraTotal);
        }

        // STEP 4 — Group by K periods
        List<SavingsByDate> results = new ArrayList<>();

        for (KPeriod k : kPeriods) {

            double sum = 0;

            for (Transaction tx : transactions) {
                if (isWithin(tx.getDate(), k.getStart(), k.getEnd())) {
                    sum += tx.getRemanent();
                }
            }

            results.add(new SavingsByDate(
                    k.getStart(),
                    k.getEnd(),
                    sum
            ));
        }

        FilterResponse response = new FilterResponse();
        response.setSavingsByDates(results);

        return response;
    }

    private boolean isWithin(LocalDateTime date,
                             LocalDateTime start,
                             LocalDateTime end) {
        return !date.isBefore(start) && !date.isAfter(end);
    }
}