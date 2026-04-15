package com.example.it210_session08_bai03.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDTO {

    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút tối thiểu là 50,000 VNĐ")
    @MultipleOf(value = 10000, message = "Số tiền rút phải là bội số của 10,000 VNĐ")
    private Long withdrawAmount;

    private String bankId;

    public WithdrawRequestDTO() {
    }

    public WithdrawRequestDTO(Long withdrawAmount, String bankId) {
        this.withdrawAmount = withdrawAmount;
        this.bankId = bankId;
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }
}
