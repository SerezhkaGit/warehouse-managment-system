package com.warehouse.model;

public class TaskItem {
    private Product product;
    private int quantity;
    private String address;
    private boolean isPicked = false;

    public TaskItem(Product product, int quantity, String adress) {
        this.product = product;
        this.quantity = quantity;
        this.address = adress;
    }

    public void setPicked(boolean isPicked) {
        this.isPicked = isPicked;
    }

    public boolean getPicked() {return isPicked;}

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
