/*
 * AdvancedBilling
 *
 * This file was automatically generated for Maxio by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.maxio.advancedbilling.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import io.apimatic.core.types.BaseModel;
import java.util.List;
import java.util.Map;

/**
 * This is a model class for EventBasedBillingSegmentErrorDetails type.
 */
public class EventBasedBillingSegmentErrorDetails
        extends BaseModel {
    private Map<String, Object> segments;
    private List<String> pricePoint;

    /**
     * Default constructor.
     */
    public EventBasedBillingSegmentErrorDetails() {
    }

    /**
     * Initialization constructor.
     * @param  segments  Map of String, value for segments.
     * @param  pricePoint  List of String value for pricePoint.
     */
    public EventBasedBillingSegmentErrorDetails(
            Map<String, Object> segments,
            List<String> pricePoint) {
        this.segments = segments;
        this.pricePoint = pricePoint;
    }

    /**
     * Getter for Segments.
     * The key of the object would be a number (an index in the request array) where the error
     * occurred. In the value object, the key represents the field and the value is an array with
     * error messages. In most cases, this object would contain just one key.
     * @return Returns the Map of String, Object
     */
    @JsonGetter("segments")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Map<String, Object> getSegments() {
        return segments;
    }

    /**
     * Setter for Segments.
     * The key of the object would be a number (an index in the request array) where the error
     * occurred. In the value object, the key represents the field and the value is an array with
     * error messages. In most cases, this object would contain just one key.
     * @param segments Value for Map of String, Object
     */
    @JsonSetter("segments")
    public void setSegments(Map<String, Object> segments) {
        this.segments = segments;
    }

    /**
     * Getter for PricePoint.
     * @return Returns the List of String
     */
    @JsonGetter("price_point")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<String> getPricePoint() {
        return pricePoint;
    }

    /**
     * Setter for PricePoint.
     * @param pricePoint Value for List of String
     */
    @JsonSetter("price_point")
    public void setPricePoint(List<String> pricePoint) {
        this.pricePoint = pricePoint;
    }

    /**
     * Converts this EventBasedBillingSegmentErrorDetails into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "EventBasedBillingSegmentErrorDetails [" + "segments=" + segments + ", pricePoint="
                + pricePoint + ", additionalProperties=" + getAdditionalProperties() + "]";
    }

    /**
     * Builds a new {@link EventBasedBillingSegmentErrorDetails.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link EventBasedBillingSegmentErrorDetails.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .segments(getSegments())
                .pricePoint(getPricePoint());
        return builder;
    }

    /**
     * Class to build instances of {@link EventBasedBillingSegmentErrorDetails}.
     */
    public static class Builder {
        private Map<String, Object> segments;
        private List<String> pricePoint;



        /**
         * Setter for segments.
         * @param  segments  Map of String, value for segments.
         * @return Builder
         */
        public Builder segments(Map<String, Object> segments) {
            this.segments = segments;
            return this;
        }

        /**
         * Setter for pricePoint.
         * @param  pricePoint  List of String value for pricePoint.
         * @return Builder
         */
        public Builder pricePoint(List<String> pricePoint) {
            this.pricePoint = pricePoint;
            return this;
        }

        /**
         * Builds a new {@link EventBasedBillingSegmentErrorDetails} object using the set fields.
         * @return {@link EventBasedBillingSegmentErrorDetails}
         */
        public EventBasedBillingSegmentErrorDetails build() {
            return new EventBasedBillingSegmentErrorDetails(segments, pricePoint);
        }
    }
}
