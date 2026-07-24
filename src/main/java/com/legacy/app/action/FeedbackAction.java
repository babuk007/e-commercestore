package com.legacy.app.action;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.legacy.app.form.FeedbackForm;

public class FeedbackAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        FeedbackForm feedbackForm = (FeedbackForm) form;
        String senderName = feedbackForm.getSenderName();
        String comments = feedbackForm.getComments();
        int rating = feedbackForm.getRating();

        System.out.println("New customer feedback received from: " + senderName);
        System.out.println("Rating: " + rating + " / 5. Comments: " + comments);

        // Simulation of storing review
        request.setAttribute("confirmedSender", senderName);
        request.setAttribute("feedbackReceived", "Thank you for rating our struts storefront.");

        return mapping.findForward("success");
    }
}
