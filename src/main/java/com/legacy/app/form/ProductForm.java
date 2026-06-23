package com.legacy.app.form;

import org.apache.struts.action.ActionForm;

public class ProductForm extends ActionForm {
    private String searchQuery;
    private String categoryFilter;

    public String getSearchQuery() {
        return searchQuery;
    }

    public void setSearchQuery(String searchQuery) {
        this.searchQuery = searchQuery;
    }

    public String getCategoryFilter() {
        return categoryFilter;
    }

    public void setCategoryFilter(String categoryFilter) {
        this.categoryFilter = categoryFilter;
    }
}
