package com.salma.service_a.controller;

import com.salma.service_a.model.Transaction;
import com.salma.service_a.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
 @Validated

public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
   
  @PostMapping("/transactions")
public ResponseEntity<String> addTransaction(@Valid @RequestBody Transaction transaction) {

    boolean added = transactionService.addTransaction(transaction);

    if (added) {
        return ResponseEntity
                .status(201)
                .body("Transaction added successfully");
    }

    return ResponseEntity
            .badRequest()
            .body("Business rule violation");
}
    @GetMapping("/transactions")
public ResponseEntity<List<Transaction>> getAllTransactions() {

    return ResponseEntity.ok(transactionService.getAllTransactions());

}

    @GetMapping("/transactions/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable String id) {
        Transaction transaction = transactionService.getTransactionById(id);
        if (transaction != null) {
            return ResponseEntity.ok(transaction);
        }
        return ResponseEntity.notFound().build();
    }
   @PutMapping("/transactions/{id}")
public ResponseEntity<String> updateTransaction(
        @PathVariable String id,
        @Valid @RequestBody Transaction updatedTransaction) {

    boolean updated = transactionService.updateTransaction(id, updatedTransaction);

    if (updated) {
        return ResponseEntity.ok("Transaction updated successfully");
    }

    return ResponseEntity.notFound().build();
}
   @DeleteMapping("/transactions/{id}")
public ResponseEntity<String> deleteTransaction(@PathVariable String id) {

    boolean deleted = transactionService.deleteTransaction(id);

    if (deleted) {
        return ResponseEntity.ok("Transaction deleted successfully");
    }

    return ResponseEntity.notFound().build();
}
}

