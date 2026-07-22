package com.feepayerapp.model;

public class Transaction {
    private String rollNo;
    private double amount;
    private String paymentMode;
    private String txnDate;

    public Transaction(String rollNo, double amount, String paymentMode, String txnDate) {
        this.rollNo = rollNo;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.txnDate = txnDate;
    }

    public String getRollNo() { return rollNo; }
    public double getAmount() { return amount; }
    public String getPaymentMode() { return paymentMode; }
    public String getTxnDate() { return txnDate; }
}
