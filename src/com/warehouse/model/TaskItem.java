package com.warehouse.model;

public class TaskItem {
    private Product product;
    private int quantity;
    private String address;
    private boolean isPicked = false;
    private int actualQuantity;
    private ShortageReason reason;

    public TaskItem(Product product, int quantity, String address) {
        this.product = product;
        this.quantity = quantity;
        this.address = address;
        this.reason = ShortageReason.NONE;
    }

    public ShortageReason getReason() {
        return reason;
    }

    public void setReason(ShortageReason reason) {
        this.reason = reason;
    }

    public void setActualQuantity(int actualQuantity) {
        this.actualQuantity = actualQuantity;
    }

    public int getActualQuantity() {
        return actualQuantity;
    }

    public void setPicked(boolean isPicked) {
        this.isPicked = isPicked;
    }

    public boolean isPicked() {return isPicked;}

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getAdress() {
        return address;
    }
}
