package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.controller;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.*;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/blackrock/challenge/v1")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final TransactionValidatorService validatorService;
    private final TemporalConstraintService temporalService;
    private final ReturnsService returnsService;
    private final PerformanceService performanceService;


    @PostMapping("/transactions:parse")
    public ParseTransactionsResponse parse(
            @RequestBody ParseTransactionsRequest request) {

        return transactionService.parse(request.getExpenses());
    }
    @PostMapping("/transactions:validator")
    public ValidatorResponse validate(
            @RequestBody ValidatorRequest request) {

        return validatorService.validate(
                request.getWage(),
                request.getTransactions()
        );
    }
    @PostMapping("/transactions:filter")
    public FilterResponse filter(
            @RequestBody FilterRequest request) {

        return temporalService.applyConstraints(request);
    }
    @PostMapping("/returns:nps")
    public ReturnsResponse nps(
            @RequestBody ReturnsRequest request) {

        return returnsService.calculateNps(request);
    }

    @PostMapping("/returns:index")
    public ReturnsResponse index(
            @RequestBody ReturnsRequest request) {

        return returnsService.calculateIndex(request);
    }
    @GetMapping("/performance")
    public PerformanceResponse performance() {
        return performanceService.getMetrics();
    }
}