package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.ParseTransactionsResponse;
import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.model.Expense;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransactionServiceTest {

    private final TransactionService transactionService = new TransactionService();

    @Test
    void shouldCalculateCeilingAndRemanentCorrectly() {

        // Arrange
        Expense e1 = new Expense();
        e1.setDate(LocalDateTime.of(2023, 10, 12, 20, 15));
        e1.setAmount(250);

        Expense e2 = new Expense();
        e2.setDate(LocalDateTime.of(2023, 2, 28, 15, 49));
        e2.setAmount(375);

        List<Expense> expenses = List.of(e1, e2);

        // Act
        ParseTransactionsResponse response =
                transactionService.parse(expenses);

        // Assert
        assertEquals(2, response.getTransactions().size());

        assertEquals(300, response.getTransactions().get(0).getCeiling());
        assertEquals(50, response.getTransactions().get(0).getRemanent());

        assertEquals(400, response.getTransactions().get(1).getCeiling());
        assertEquals(25, response.getTransactions().get(1).getRemanent());

        assertEquals(625, response.getTotalAmount());
        assertEquals(700, response.getTotalCeiling());
        assertEquals(75, response.getTotalRemanent());
    }
}