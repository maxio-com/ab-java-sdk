/*
 * AdvancedBilling
 *
 * This file was automatically generated for Maxio by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.maxio.advancedbilling.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.maxio.advancedbilling.models.SegmentPricePointErrorDetails;
import io.apimatic.coreinterfaces.http.Context;

/**
 * This is a model class for SegmentPricePointErrorsException type.
 */
public class SegmentPricePointErrorsException extends ApiException {
    private static final long serialVersionUID = -45711899041673766L;
    private SegmentPricePointErrorDetails errors;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public SegmentPricePointErrorsException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Errors.
     * Price-point validation error details for segment writes.
     * @return Returns the SegmentPricePointErrorDetails
     */
    @JsonGetter("errors")
    public SegmentPricePointErrorDetails getErrors() {
        return this.errors;
    }

    /**
     * Setter for Errors.
     * Price-point validation error details for segment writes.
     * @param errors Value for SegmentPricePointErrorDetails
     */
    @JsonSetter("errors")
    private void setErrors(SegmentPricePointErrorDetails errors) {
        this.errors = errors;
    }

    /**
     * Converts this SegmentPricePointErrorsException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "SegmentPricePointErrorsException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", errors=" + errors + "]";
    }
}
