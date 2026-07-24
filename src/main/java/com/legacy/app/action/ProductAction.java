package com.legacy.app.action;

import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.legacy.app.form.ProductForm;

public class ProductAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        ProductForm productForm = (ProductForm) form;
        String query = productForm != null ? productForm.getSearchQuery() : null;
        
        // Mock list of database products
        List<String> products = new ArrayList<String>();
        products.add("Legacy Enterprise Server Java EE Edition");
        products.add("Advanced Struts Modernizer Book");
        products.add("EJB 2.1 deployment descriptors manual");
        products.add("Modern Spring Boot 3.x Cookbook");
        
        List<String> filteredProducts = new ArrayList<String>();
        if (query != null && !query.trim().isEmpty()) {
            for (String p : products) {
                if (p.toLowerCase().contains(query.toLowerCase())) {
                    filteredProducts.add(p);
                }
            }
        } else {
            filteredProducts = products;
        }

        request.setAttribute("products", filteredProducts);
        return mapping.findForward("list");
    }
}
