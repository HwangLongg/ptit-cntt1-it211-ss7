package org.example.b5.service;


import org.example.b5.exception.HighRiskException;
import org.example.b5.exception.InvalidAddressException;
import org.example.b5.exception.InvalidAmountException;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public String performTransaction(
            String walletAddress,
            double amount
    ) {

        if (amount < 0) {
            throw new InvalidAmountException(
                    "Số tiền không được âm"
            );
        }

        if (
                walletAddress == null ||
                        walletAddress.length() < 5
        ) {
            throw new InvalidAddressException(
                    "Địa chỉ ví không hợp lệ"
            );
        }

        if (amount > 10000) {
            throw new HighRiskException(
                    "Giao dịch vượt ngưỡng 10,000 USD"
            );
        }

        return "Giao dịch thành công";
    }

}