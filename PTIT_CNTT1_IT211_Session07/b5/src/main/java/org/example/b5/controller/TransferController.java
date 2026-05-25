package org.example.b5.controller;
import org.example.b5.dto.TransferRequest;
import org.example.b5.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/transfers")
public class TransferController {
    private final TransactionService transactionService;
    @PostMapping
    public ResponseEntity<String> Transfer(@RequestBody TransferRequest transferRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.performTransaction(transferRequest.getAddress(),transferRequest.getAmount()));
    }
}
