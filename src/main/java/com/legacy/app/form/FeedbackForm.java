package com.legacy.app.form;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

public class FeedbackForm extends ActionForm {
    private String senderName;
    private String senderEmail;
    private int rating;
    private String comments;

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getSenderEmail() { return senderEmail; }
    public void setSenderEmail(String senderEmail) { this.senderEmail = senderEmail; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    @Override
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();
        if (senderName == null || senderName.trim().isEmpty()) {
            errors.add("senderName", new ActionMessage("error.senderName.required"));
        }
        if (senderEmail == null || senderEmail.trim().isEmpty() || !senderEmail.contains("@")) {
            errors.add("senderEmail", new ActionMessage("error.senderEmail.invalid"));
        }
        if (rating < 1 || rating > 5) {
            errors.add("rating", new ActionMessage("error.rating.invalid"));
        }
        return errors;
    }
}
