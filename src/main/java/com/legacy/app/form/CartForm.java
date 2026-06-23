package com.legacy.app.form;

import org.apache.struts.action.ActionForm;

public class CartForm extends ActionForm {
    private String itemId;
    private int quantity;
    private String updateMethod; // "add", "remove", "update"

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUpdateMethod() {
        return updateMethod;
    }

    public void setUpdateMethod(String updateMethod) {
        this.updateMethod = updateMethod;
    }
}
