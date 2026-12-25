package com.top.fastcourier;

public class Order {
    private int number;
    private String clientName;
    private String phone;
    private String address;
    private double price;
    private String paymentType;
    private boolean isCompleted; // выполнен заказ

    public Order(int number, String clientName, String phone, String address, double price, String paymentType) {
        this.number = number;
        this.clientName = clientName;
        this.phone = phone;
        this.address = address;
        this.price = price;
        this.paymentType = paymentType;
        this.isCompleted = false;
    }

    //Геттеры для получения данных
    public int getNumber() {return number;}
    public String getClientName() {return clientName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public double getPrice() {return price; }
    public String getPaymentType() { return paymentType; }
    public boolean isCompleted() { return isCompleted;}

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}
