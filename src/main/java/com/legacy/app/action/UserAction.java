package com.legacy.app.action;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.legacy.app.form.UserForm;

public class UserAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        UserForm userForm = (UserForm) form;
        String username = userForm.getUsername();
        String email = userForm.getEmail();

        System.out.println("Processing registration for: " + username + " with email: " + email);

        // Simulation of database save
        if (username.contains("error")) {
            request.setAttribute("registrationError", "Username is already registered inside legacy DB.");
            return mapping.findForward("failure");
        }

        request.setAttribute("successMessage", "Account successfully created. Please login.");
        return mapping.findForward("success");
    }
}
