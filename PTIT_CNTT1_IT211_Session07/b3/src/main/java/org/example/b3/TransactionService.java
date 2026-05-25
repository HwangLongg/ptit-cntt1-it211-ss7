package org.example.b3;

import org.example.b3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công với số tiền: " + amount;
    }
    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công " + amount + " tới " + toUser;
    }
    public String getBalance() {
        return "Số dư hiện tại của bạn là: 50,000,000 VND";
    }
}
