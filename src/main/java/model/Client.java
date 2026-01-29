/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import main.Payable;

/**
 *
 * @author israel
 */
public class Client extends Person implements Payable {

    private int memberId;
    private Amount balance;

    private final int MEMBER_ID = 456;
    private final Amount BALANCE = new Amount(50.00);

    public Client(String name) {
        super(name);
        this.memberId = MEMBER_ID;
        this.balance = BALANCE;
    }

    @Override
    public boolean pay(Amount amount) {
// ACABAR OVERRIDE
        balance.setValue(balance.getValue() - amount.getValue());

        if (balance.getValue() > amount.getValue()) {
            return true;
        } else {
            System.out.println("Saldo negativo: " + balance.getValue());
            return false;
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public Amount getBalance() {
        return balance;
    }

    public void setBalance(Amount balance) {
        this.balance = balance;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

}
