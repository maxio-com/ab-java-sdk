/*
 * AdvancedBilling
 *
 * This file was automatically generated for Maxio by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.maxio.advancedbilling.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.maxio.advancedbilling.models.EventBasedBillingSegmentErrorDetails;
import io.apimatic.coreinterfaces.http.Context;

/**
 * This is a model class for EventBasedBillingSegmentException type.
 */
public class EventBasedBillingSegmentException extends ApiException {
    private static final long serialVersionUID = 89819017679454371L;
    private EventBasedBillingSegmentErrorDetails errors;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public EventBasedBillingSegmentException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Errors.
     * @return Returns the EventBasedBillingSegmentErrorDetails
     */
    @JsonGetter("errors")
    public EventBasedBillingSegmentErrorDetails getErrors() {
        return this.errors;
    }

    /**
     * Setter for Errors.
     * @param errors Value for EventBasedBillingSegmentErrorDetails
     */
    @JsonSetter("errors")
    private void setErrors(EventBasedBillingSegmentErrorDetails errors) {
        this.errors = errors;
    }

    /**
     * Converts this EventBasedBillingSegmentException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "EventBasedBillingSegmentException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", errors=" + errors + "]";
    }
}
