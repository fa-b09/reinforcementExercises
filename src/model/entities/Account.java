/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.entities;

import model.exceptions.DomainException;

/**
 *
 * @author User
 */
public class Account {
    private Integer number;
    private String holder;
    private Double balance;
    private Double WithdrawLimit;
    
    public  Account(){
        
    }

    public Account(Integer number, String holder, Double balance, Double WithdrawLimit) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
        this.WithdrawLimit = WithdrawLimit;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Double getWithdrawLimit() {
        return WithdrawLimit;
    }

    public void setWithdrawLimit(Double WithdrawLimit) {
        this.WithdrawLimit = WithdrawLimit;
    }
    
    public void deposit(Double amount){
        this.balance+=amount;
    }
    public void withdraw(Double amount){
        this.balance-=amount;
    }
    public void validadeWhitdraw(Double amount){
    if(amount > getWithdrawLimit()){
        throw new DomainException("withdraw error: the amount exceeds withdraw limit");
    }
    if(getBalance() < amount ){
        throw new DomainException("Withdraw error: Not enough balance");
    }
    
    }
}
