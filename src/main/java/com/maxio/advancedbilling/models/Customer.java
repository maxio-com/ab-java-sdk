/*
 * AdvancedBilling
 *
 * This file was automatically generated for Maxio by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.maxio.advancedbilling.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.maxio.advancedbilling.DateTimeHelper;
import io.apimatic.core.types.BaseModel;
import io.apimatic.core.types.OptionalNullable;
import java.time.ZonedDateTime;

/**
 * This is a model class for Customer type.
 */
public class Customer
        extends BaseModel {
    private String firstName;
    private String lastName;
    private String email;
    private OptionalNullable<String> ccEmails;
    private OptionalNullable<String> organization;
    private OptionalNullable<String> reference;
    private Integer id;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
    private OptionalNullable<String> address;
    private OptionalNullable<String> address2;
    private OptionalNullable<String> city;
    private OptionalNullable<String> state;
    private OptionalNullable<String> stateName;
    private OptionalNullable<String> zip;
    private OptionalNullable<String> country;
    private OptionalNullable<String> countryName;
    private OptionalNullable<String> phone;
    private OptionalNullable<Boolean> verified;
    private OptionalNullable<ZonedDateTime> portalCustomerCreatedAt;
    private OptionalNullable<ZonedDateTime> portalInviteLastSentAt;
    private OptionalNullable<ZonedDateTime> portalInviteLastAcceptedAt;
    private Boolean taxExempt;
    private Boolean surcharging;
    private OptionalNullable<String> vatNumber;
    private OptionalNullable<String> vatCountry;
    private OptionalNullable<EntityIdentifierKind> entityIdentifierKind;
    private OptionalNullable<String> entityIdentifierValue;
    private OptionalNullable<Integer> parentId;
    private OptionalNullable<String> locale;
    private OptionalNullable<String> defaultSubscriptionGroupUid;
    private OptionalNullable<String> salesforceId;
    private OptionalNullable<String> taxExemptReason;
    private OptionalNullable<Integer> defaultAutoRenewalProfileId;
    private OptionalNullable<String> maxioid;
    private OptionalNullable<Integer> brandingThemeId;
    private OptionalNullable<String> electronicAddressKind;
    private OptionalNullable<String> electronicAddressValue;
    private OptionalNullable<String> autopayEnrollment;

    /**
     * Default constructor.
     */
    public Customer() {
    }

    /**
     * Initialization constructor.
     * @param  firstName  String value for firstName.
     * @param  lastName  String value for lastName.
     * @param  email  String value for email.
     * @param  ccEmails  String value for ccEmails.
     * @param  organization  String value for organization.
     * @param  reference  String value for reference.
     * @param  id  Integer value for id.
     * @param  createdAt  ZonedDateTime value for createdAt.
     * @param  updatedAt  ZonedDateTime value for updatedAt.
     * @param  address  String value for address.
     * @param  address2  String value for address2.
     * @param  city  String value for city.
     * @param  state  String value for state.
     * @param  stateName  String value for stateName.
     * @param  zip  String value for zip.
     * @param  country  String value for country.
     * @param  countryName  String value for countryName.
     * @param  phone  String value for phone.
     * @param  verified  Boolean value for verified.
     * @param  portalCustomerCreatedAt  ZonedDateTime value for portalCustomerCreatedAt.
     * @param  portalInviteLastSentAt  ZonedDateTime value for portalInviteLastSentAt.
     * @param  portalInviteLastAcceptedAt  ZonedDateTime value for portalInviteLastAcceptedAt.
     * @param  taxExempt  Boolean value for taxExempt.
     * @param  surcharging  Boolean value for surcharging.
     * @param  vatNumber  String value for vatNumber.
     * @param  vatCountry  String value for vatCountry.
     * @param  entityIdentifierKind  EntityIdentifierKind value for entityIdentifierKind.
     * @param  entityIdentifierValue  String value for entityIdentifierValue.
     * @param  parentId  Integer value for parentId.
     * @param  locale  String value for locale.
     * @param  defaultSubscriptionGroupUid  String value for defaultSubscriptionGroupUid.
     * @param  salesforceId  String value for salesforceId.
     * @param  taxExemptReason  String value for taxExemptReason.
     * @param  defaultAutoRenewalProfileId  Integer value for defaultAutoRenewalProfileId.
     * @param  maxioid  String value for maxioid.
     * @param  brandingThemeId  Integer value for brandingThemeId.
     * @param  electronicAddressKind  String value for electronicAddressKind.
     * @param  electronicAddressValue  String value for electronicAddressValue.
     * @param  autopayEnrollment  String value for autopayEnrollment.
     */
    public Customer(
            String firstName,
            String lastName,
            String email,
            String ccEmails,
            String organization,
            String reference,
            Integer id,
            ZonedDateTime createdAt,
            ZonedDateTime updatedAt,
            String address,
            String address2,
            String city,
            String state,
            String stateName,
            String zip,
            String country,
            String countryName,
            String phone,
            Boolean verified,
            ZonedDateTime portalCustomerCreatedAt,
            ZonedDateTime portalInviteLastSentAt,
            ZonedDateTime portalInviteLastAcceptedAt,
            Boolean taxExempt,
            Boolean surcharging,
            String vatNumber,
            String vatCountry,
            EntityIdentifierKind entityIdentifierKind,
            String entityIdentifierValue,
            Integer parentId,
            String locale,
            String defaultSubscriptionGroupUid,
            String salesforceId,
            String taxExemptReason,
            Integer defaultAutoRenewalProfileId,
            String maxioid,
            Integer brandingThemeId,
            String electronicAddressKind,
            String electronicAddressValue,
            String autopayEnrollment) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.ccEmails = OptionalNullable.of(ccEmails);
        this.organization = OptionalNullable.of(organization);
        this.reference = OptionalNullable.of(reference);
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.address = OptionalNullable.of(address);
        this.address2 = OptionalNullable.of(address2);
        this.city = OptionalNullable.of(city);
        this.state = OptionalNullable.of(state);
        this.stateName = OptionalNullable.of(stateName);
        this.zip = OptionalNullable.of(zip);
        this.country = OptionalNullable.of(country);
        this.countryName = OptionalNullable.of(countryName);
        this.phone = OptionalNullable.of(phone);
        this.verified = OptionalNullable.of(verified);
        this.portalCustomerCreatedAt = OptionalNullable.of(portalCustomerCreatedAt);
        this.portalInviteLastSentAt = OptionalNullable.of(portalInviteLastSentAt);
        this.portalInviteLastAcceptedAt = OptionalNullable.of(portalInviteLastAcceptedAt);
        this.taxExempt = taxExempt;
        this.surcharging = surcharging;
        this.vatNumber = OptionalNullable.of(vatNumber);
        this.vatCountry = OptionalNullable.of(vatCountry);
        this.entityIdentifierKind = OptionalNullable.of(entityIdentifierKind);
        this.entityIdentifierValue = OptionalNullable.of(entityIdentifierValue);
        this.parentId = OptionalNullable.of(parentId);
        this.locale = OptionalNullable.of(locale);
        this.defaultSubscriptionGroupUid = OptionalNullable.of(defaultSubscriptionGroupUid);
        this.salesforceId = OptionalNullable.of(salesforceId);
        this.taxExemptReason = OptionalNullable.of(taxExemptReason);
        this.defaultAutoRenewalProfileId = OptionalNullable.of(defaultAutoRenewalProfileId);
        this.maxioid = OptionalNullable.of(maxioid);
        this.brandingThemeId = OptionalNullable.of(brandingThemeId);
        this.electronicAddressKind = OptionalNullable.of(electronicAddressKind);
        this.electronicAddressValue = OptionalNullable.of(electronicAddressValue);
        this.autopayEnrollment = OptionalNullable.of(autopayEnrollment);
    }

    /**
     * Initialization constructor.
     * @param  firstName  String value for firstName.
     * @param  lastName  String value for lastName.
     * @param  email  String value for email.
     * @param  ccEmails  String value for ccEmails.
     * @param  organization  String value for organization.
     * @param  reference  String value for reference.
     * @param  id  Integer value for id.
     * @param  createdAt  ZonedDateTime value for createdAt.
     * @param  updatedAt  ZonedDateTime value for updatedAt.
     * @param  address  String value for address.
     * @param  address2  String value for address2.
     * @param  city  String value for city.
     * @param  state  String value for state.
     * @param  stateName  String value for stateName.
     * @param  zip  String value for zip.
     * @param  country  String value for country.
     * @param  countryName  String value for countryName.
     * @param  phone  String value for phone.
     * @param  verified  Boolean value for verified.
     * @param  portalCustomerCreatedAt  ZonedDateTime value for portalCustomerCreatedAt.
     * @param  portalInviteLastSentAt  ZonedDateTime value for portalInviteLastSentAt.
     * @param  portalInviteLastAcceptedAt  ZonedDateTime value for portalInviteLastAcceptedAt.
     * @param  taxExempt  Boolean value for taxExempt.
     * @param  surcharging  Boolean value for surcharging.
     * @param  vatNumber  String value for vatNumber.
     * @param  vatCountry  String value for vatCountry.
     * @param  entityIdentifierKind  EntityIdentifierKind value for entityIdentifierKind.
     * @param  entityIdentifierValue  String value for entityIdentifierValue.
     * @param  parentId  Integer value for parentId.
     * @param  locale  String value for locale.
     * @param  defaultSubscriptionGroupUid  String value for defaultSubscriptionGroupUid.
     * @param  salesforceId  String value for salesforceId.
     * @param  taxExemptReason  String value for taxExemptReason.
     * @param  defaultAutoRenewalProfileId  Integer value for defaultAutoRenewalProfileId.
     * @param  maxioid  String value for maxioid.
     * @param  brandingThemeId  Integer value for brandingThemeId.
     * @param  electronicAddressKind  String value for electronicAddressKind.
     * @param  electronicAddressValue  String value for electronicAddressValue.
     * @param  autopayEnrollment  String value for autopayEnrollment.
     */

    protected Customer(String firstName, String lastName, String email,
            OptionalNullable<String> ccEmails, OptionalNullable<String> organization,
            OptionalNullable<String> reference, Integer id, ZonedDateTime createdAt,
            ZonedDateTime updatedAt, OptionalNullable<String> address,
            OptionalNullable<String> address2, OptionalNullable<String> city,
            OptionalNullable<String> state, OptionalNullable<String> stateName,
            OptionalNullable<String> zip, OptionalNullable<String> country,
            OptionalNullable<String> countryName, OptionalNullable<String> phone,
            OptionalNullable<Boolean> verified,
            OptionalNullable<ZonedDateTime> portalCustomerCreatedAt,
            OptionalNullable<ZonedDateTime> portalInviteLastSentAt,
            OptionalNullable<ZonedDateTime> portalInviteLastAcceptedAt, Boolean taxExempt,
            Boolean surcharging, OptionalNullable<String> vatNumber,
            OptionalNullable<String> vatCountry,
            OptionalNullable<EntityIdentifierKind> entityIdentifierKind,
            OptionalNullable<String> entityIdentifierValue, OptionalNullable<Integer> parentId,
            OptionalNullable<String> locale, OptionalNullable<String> defaultSubscriptionGroupUid,
            OptionalNullable<String> salesforceId, OptionalNullable<String> taxExemptReason,
            OptionalNullable<Integer> defaultAutoRenewalProfileId, OptionalNullable<String> maxioid,
            OptionalNullable<Integer> brandingThemeId,
            OptionalNullable<String> electronicAddressKind,
            OptionalNullable<String> electronicAddressValue,
            OptionalNullable<String> autopayEnrollment) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.ccEmails = ccEmails;
        this.organization = organization;
        this.reference = reference;
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.address = address;
        this.address2 = address2;
        this.city = city;
        this.state = state;
        this.stateName = stateName;
        this.zip = zip;
        this.country = country;
        this.countryName = countryName;
        this.phone = phone;
        this.verified = verified;
        this.portalCustomerCreatedAt = portalCustomerCreatedAt;
        this.portalInviteLastSentAt = portalInviteLastSentAt;
        this.portalInviteLastAcceptedAt = portalInviteLastAcceptedAt;
        this.taxExempt = taxExempt;
        this.surcharging = surcharging;
        this.vatNumber = vatNumber;
        this.vatCountry = vatCountry;
        this.entityIdentifierKind = entityIdentifierKind;
        this.entityIdentifierValue = entityIdentifierValue;
        this.parentId = parentId;
        this.locale = locale;
        this.defaultSubscriptionGroupUid = defaultSubscriptionGroupUid;
        this.salesforceId = salesforceId;
        this.taxExemptReason = taxExemptReason;
        this.defaultAutoRenewalProfileId = defaultAutoRenewalProfileId;
        this.maxioid = maxioid;
        this.brandingThemeId = brandingThemeId;
        this.electronicAddressKind = electronicAddressKind;
        this.electronicAddressValue = electronicAddressValue;
        this.autopayEnrollment = autopayEnrollment;
    }

    /**
     * Getter for FirstName.
     * The first name of the customer
     * @return Returns the String
     */
    @JsonGetter("first_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFirstName() {
        return firstName;
    }

    /**
     * Setter for FirstName.
     * The first name of the customer
     * @param firstName Value for String
     */
    @JsonSetter("first_name")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Getter for LastName.
     * The last name of the customer
     * @return Returns the String
     */
    @JsonGetter("last_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLastName() {
        return lastName;
    }

    /**
     * Setter for LastName.
     * The last name of the customer
     * @param lastName Value for String
     */
    @JsonSetter("last_name")
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Getter for Email.
     * The email address of the customer
     * @return Returns the String
     */
    @JsonGetter("email")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getEmail() {
        return email;
    }

    /**
     * Setter for Email.
     * The email address of the customer
     * @param email Value for String
     */
    @JsonSetter("email")
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Internal Getter for CcEmails.
     * “A comma-separated list of emails that should be cc’d on all customer communications (e.g.,
     * “joe{@literal @}example.com, sue{@literal @}example.com”)”
     * @return Returns the Internal String
     */
    @JsonGetter("cc_emails")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetCcEmails() {
        return this.ccEmails;
    }

    /**
     * Getter for CcEmails.
     * “A comma-separated list of emails that should be cc’d on all customer communications (e.g.,
     * “joe{@literal @}example.com, sue{@literal @}example.com”)”
     * @return Returns the String
     */
    public String getCcEmails() {
        return OptionalNullable.getFrom(ccEmails);
    }

    /**
     * Setter for CcEmails.
     * “A comma-separated list of emails that should be cc’d on all customer communications (e.g.,
     * “joe{@literal @}example.com, sue{@literal @}example.com”)”
     * @param ccEmails Value for String
     */
    @JsonSetter("cc_emails")
    public void setCcEmails(String ccEmails) {
        this.ccEmails = OptionalNullable.of(ccEmails);
    }

    /**
     * UnSetter for CcEmails.
     * “A comma-separated list of emails that should be cc’d on all customer communications (e.g.,
     * “joe{@literal @}example.com, sue{@literal @}example.com”)”
     */
    public void unsetCcEmails() {
        ccEmails = null;
    }

    /**
     * Internal Getter for Organization.
     * The organization of the customer. If no value, `null` or empty string is provided,
     * `organization` will be populated with the customer's first and last name, separated with a
     * space.
     * @return Returns the Internal String
     */
    @JsonGetter("organization")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetOrganization() {
        return this.organization;
    }

    /**
     * Getter for Organization.
     * The organization of the customer. If no value, `null` or empty string is provided,
     * `organization` will be populated with the customer's first and last name, separated with a
     * space.
     * @return Returns the String
     */
    public String getOrganization() {
        return OptionalNullable.getFrom(organization);
    }

    /**
     * Setter for Organization.
     * The organization of the customer. If no value, `null` or empty string is provided,
     * `organization` will be populated with the customer's first and last name, separated with a
     * space.
     * @param organization Value for String
     */
    @JsonSetter("organization")
    public void setOrganization(String organization) {
        this.organization = OptionalNullable.of(organization);
    }

    /**
     * UnSetter for Organization.
     * The organization of the customer. If no value, `null` or empty string is provided,
     * `organization` will be populated with the customer's first and last name, separated with a
     * space.
     */
    public void unsetOrganization() {
        organization = null;
    }

    /**
     * Internal Getter for Reference.
     * The unique identifier used within your own application for this customer
     * @return Returns the Internal String
     */
    @JsonGetter("reference")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetReference() {
        return this.reference;
    }

    /**
     * Getter for Reference.
     * The unique identifier used within your own application for this customer
     * @return Returns the String
     */
    public String getReference() {
        return OptionalNullable.getFrom(reference);
    }

    /**
     * Setter for Reference.
     * The unique identifier used within your own application for this customer
     * @param reference Value for String
     */
    @JsonSetter("reference")
    public void setReference(String reference) {
        this.reference = OptionalNullable.of(reference);
    }

    /**
     * UnSetter for Reference.
     * The unique identifier used within your own application for this customer
     */
    public void unsetReference() {
        reference = null;
    }

    /**
     * Getter for Id.
     * The customer ID in Chargify
     * @return Returns the Integer
     */
    @JsonGetter("id")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getId() {
        return id;
    }

    /**
     * Setter for Id.
     * The customer ID in Chargify
     * @param id Value for Integer
     */
    @JsonSetter("id")
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Getter for CreatedAt.
     * The timestamp in which the customer object was created in Chargify
     * @return Returns the ZonedDateTime
     */
    @JsonGetter("created_at")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = DateTimeHelper.Rfc8601DateTimeSerializer.class)
    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Setter for CreatedAt.
     * The timestamp in which the customer object was created in Chargify
     * @param createdAt Value for ZonedDateTime
     */
    @JsonSetter("created_at")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Getter for UpdatedAt.
     * The timestamp in which the customer object was last edited
     * @return Returns the ZonedDateTime
     */
    @JsonGetter("updated_at")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = DateTimeHelper.Rfc8601DateTimeSerializer.class)
    public ZonedDateTime getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Setter for UpdatedAt.
     * The timestamp in which the customer object was last edited
     * @param updatedAt Value for ZonedDateTime
     */
    @JsonSetter("updated_at")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    public void setUpdatedAt(ZonedDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Internal Getter for Address.
     * The customer’s shipping street address (e.g., “123 Main St.”)
     * @return Returns the Internal String
     */
    @JsonGetter("address")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetAddress() {
        return this.address;
    }

    /**
     * Getter for Address.
     * The customer’s shipping street address (e.g., “123 Main St.”)
     * @return Returns the String
     */
    public String getAddress() {
        return OptionalNullable.getFrom(address);
    }

    /**
     * Setter for Address.
     * The customer’s shipping street address (e.g., “123 Main St.”)
     * @param address Value for String
     */
    @JsonSetter("address")
    public void setAddress(String address) {
        this.address = OptionalNullable.of(address);
    }

    /**
     * UnSetter for Address.
     * The customer’s shipping street address (e.g., “123 Main St.”)
     */
    public void unsetAddress() {
        address = null;
    }

    /**
     * Internal Getter for Address2.
     * Second line of the customer’s shipping address e.g., “Apt. 100”
     * @return Returns the Internal String
     */
    @JsonGetter("address_2")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetAddress2() {
        return this.address2;
    }

    /**
     * Getter for Address2.
     * Second line of the customer’s shipping address e.g., “Apt. 100”
     * @return Returns the String
     */
    public String getAddress2() {
        return OptionalNullable.getFrom(address2);
    }

    /**
     * Setter for Address2.
     * Second line of the customer’s shipping address e.g., “Apt. 100”
     * @param address2 Value for String
     */
    @JsonSetter("address_2")
    public void setAddress2(String address2) {
        this.address2 = OptionalNullable.of(address2);
    }

    /**
     * UnSetter for Address2.
     * Second line of the customer’s shipping address e.g., “Apt. 100”
     */
    public void unsetAddress2() {
        address2 = null;
    }

    /**
     * Internal Getter for City.
     * The customer’s shipping address city (e.g., “Boston”)
     * @return Returns the Internal String
     */
    @JsonGetter("city")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetCity() {
        return this.city;
    }

    /**
     * Getter for City.
     * The customer’s shipping address city (e.g., “Boston”)
     * @return Returns the String
     */
    public String getCity() {
        return OptionalNullable.getFrom(city);
    }

    /**
     * Setter for City.
     * The customer’s shipping address city (e.g., “Boston”)
     * @param city Value for String
     */
    @JsonSetter("city")
    public void setCity(String city) {
        this.city = OptionalNullable.of(city);
    }

    /**
     * UnSetter for City.
     * The customer’s shipping address city (e.g., “Boston”)
     */
    public void unsetCity() {
        city = null;
    }

    /**
     * Internal Getter for State.
     * The customer’s shipping address state (e.g., “MA”)
     * @return Returns the Internal String
     */
    @JsonGetter("state")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetState() {
        return this.state;
    }

    /**
     * Getter for State.
     * The customer’s shipping address state (e.g., “MA”)
     * @return Returns the String
     */
    public String getState() {
        return OptionalNullable.getFrom(state);
    }

    /**
     * Setter for State.
     * The customer’s shipping address state (e.g., “MA”)
     * @param state Value for String
     */
    @JsonSetter("state")
    public void setState(String state) {
        this.state = OptionalNullable.of(state);
    }

    /**
     * UnSetter for State.
     * The customer’s shipping address state (e.g., “MA”)
     */
    public void unsetState() {
        state = null;
    }

    /**
     * Internal Getter for StateName.
     * The customer's full name of state
     * @return Returns the Internal String
     */
    @JsonGetter("state_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetStateName() {
        return this.stateName;
    }

    /**
     * Getter for StateName.
     * The customer's full name of state
     * @return Returns the String
     */
    public String getStateName() {
        return OptionalNullable.getFrom(stateName);
    }

    /**
     * Setter for StateName.
     * The customer's full name of state
     * @param stateName Value for String
     */
    @JsonSetter("state_name")
    public void setStateName(String stateName) {
        this.stateName = OptionalNullable.of(stateName);
    }

    /**
     * UnSetter for StateName.
     * The customer's full name of state
     */
    public void unsetStateName() {
        stateName = null;
    }

    /**
     * Internal Getter for Zip.
     * The customer’s shipping address zip code (e.g., “12345”)
     * @return Returns the Internal String
     */
    @JsonGetter("zip")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetZip() {
        return this.zip;
    }

    /**
     * Getter for Zip.
     * The customer’s shipping address zip code (e.g., “12345”)
     * @return Returns the String
     */
    public String getZip() {
        return OptionalNullable.getFrom(zip);
    }

    /**
     * Setter for Zip.
     * The customer’s shipping address zip code (e.g., “12345”)
     * @param zip Value for String
     */
    @JsonSetter("zip")
    public void setZip(String zip) {
        this.zip = OptionalNullable.of(zip);
    }

    /**
     * UnSetter for Zip.
     * The customer’s shipping address zip code (e.g., “12345”)
     */
    public void unsetZip() {
        zip = null;
    }

    /**
     * Internal Getter for Country.
     * The customer shipping address country
     * @return Returns the Internal String
     */
    @JsonGetter("country")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetCountry() {
        return this.country;
    }

    /**
     * Getter for Country.
     * The customer shipping address country
     * @return Returns the String
     */
    public String getCountry() {
        return OptionalNullable.getFrom(country);
    }

    /**
     * Setter for Country.
     * The customer shipping address country
     * @param country Value for String
     */
    @JsonSetter("country")
    public void setCountry(String country) {
        this.country = OptionalNullable.of(country);
    }

    /**
     * UnSetter for Country.
     * The customer shipping address country
     */
    public void unsetCountry() {
        country = null;
    }

    /**
     * Internal Getter for CountryName.
     * The customer's full name of country
     * @return Returns the Internal String
     */
    @JsonGetter("country_name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetCountryName() {
        return this.countryName;
    }

    /**
     * Getter for CountryName.
     * The customer's full name of country
     * @return Returns the String
     */
    public String getCountryName() {
        return OptionalNullable.getFrom(countryName);
    }

    /**
     * Setter for CountryName.
     * The customer's full name of country
     * @param countryName Value for String
     */
    @JsonSetter("country_name")
    public void setCountryName(String countryName) {
        this.countryName = OptionalNullable.of(countryName);
    }

    /**
     * UnSetter for CountryName.
     * The customer's full name of country
     */
    public void unsetCountryName() {
        countryName = null;
    }

    /**
     * Internal Getter for Phone.
     * The phone number of the customer
     * @return Returns the Internal String
     */
    @JsonGetter("phone")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetPhone() {
        return this.phone;
    }

    /**
     * Getter for Phone.
     * The phone number of the customer
     * @return Returns the String
     */
    public String getPhone() {
        return OptionalNullable.getFrom(phone);
    }

    /**
     * Setter for Phone.
     * The phone number of the customer
     * @param phone Value for String
     */
    @JsonSetter("phone")
    public void setPhone(String phone) {
        this.phone = OptionalNullable.of(phone);
    }

    /**
     * UnSetter for Phone.
     * The phone number of the customer
     */
    public void unsetPhone() {
        phone = null;
    }

    /**
     * Internal Getter for Verified.
     * Is the customer verified to use ACH as a payment method.
     * @return Returns the Internal Boolean
     */
    @JsonGetter("verified")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<Boolean> internalGetVerified() {
        return this.verified;
    }

    /**
     * Getter for Verified.
     * Is the customer verified to use ACH as a payment method.
     * @return Returns the Boolean
     */
    public Boolean getVerified() {
        return OptionalNullable.getFrom(verified);
    }

    /**
     * Setter for Verified.
     * Is the customer verified to use ACH as a payment method.
     * @param verified Value for Boolean
     */
    @JsonSetter("verified")
    public void setVerified(Boolean verified) {
        this.verified = OptionalNullable.of(verified);
    }

    /**
     * UnSetter for Verified.
     * Is the customer verified to use ACH as a payment method.
     */
    public void unsetVerified() {
        verified = null;
    }

    /**
     * Internal Getter for PortalCustomerCreatedAt.
     * The timestamp of when the Billing Portal entry was created at for the customer
     * @return Returns the Internal ZonedDateTime
     */
    @JsonGetter("portal_customer_created_at")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.ZonedRfc8601DateTimeSerializer.class)
    protected OptionalNullable<ZonedDateTime> internalGetPortalCustomerCreatedAt() {
        return this.portalCustomerCreatedAt;
    }

    /**
     * Getter for PortalCustomerCreatedAt.
     * The timestamp of when the Billing Portal entry was created at for the customer
     * @return Returns the ZonedDateTime
     */
    public ZonedDateTime getPortalCustomerCreatedAt() {
        return OptionalNullable.getFrom(portalCustomerCreatedAt);
    }

    /**
     * Setter for PortalCustomerCreatedAt.
     * The timestamp of when the Billing Portal entry was created at for the customer
     * @param portalCustomerCreatedAt Value for ZonedDateTime
     */
    @JsonSetter("portal_customer_created_at")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    public void setPortalCustomerCreatedAt(ZonedDateTime portalCustomerCreatedAt) {
        this.portalCustomerCreatedAt = OptionalNullable.of(portalCustomerCreatedAt);
    }

    /**
     * UnSetter for PortalCustomerCreatedAt.
     * The timestamp of when the Billing Portal entry was created at for the customer
     */
    public void unsetPortalCustomerCreatedAt() {
        portalCustomerCreatedAt = null;
    }

    /**
     * Internal Getter for PortalInviteLastSentAt.
     * The timestamp of when the Billing Portal invite was last sent at
     * @return Returns the Internal ZonedDateTime
     */
    @JsonGetter("portal_invite_last_sent_at")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.ZonedRfc8601DateTimeSerializer.class)
    protected OptionalNullable<ZonedDateTime> internalGetPortalInviteLastSentAt() {
        return this.portalInviteLastSentAt;
    }

    /**
     * Getter for PortalInviteLastSentAt.
     * The timestamp of when the Billing Portal invite was last sent at
     * @return Returns the ZonedDateTime
     */
    public ZonedDateTime getPortalInviteLastSentAt() {
        return OptionalNullable.getFrom(portalInviteLastSentAt);
    }

    /**
     * Setter for PortalInviteLastSentAt.
     * The timestamp of when the Billing Portal invite was last sent at
     * @param portalInviteLastSentAt Value for ZonedDateTime
     */
    @JsonSetter("portal_invite_last_sent_at")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    public void setPortalInviteLastSentAt(ZonedDateTime portalInviteLastSentAt) {
        this.portalInviteLastSentAt = OptionalNullable.of(portalInviteLastSentAt);
    }

    /**
     * UnSetter for PortalInviteLastSentAt.
     * The timestamp of when the Billing Portal invite was last sent at
     */
    public void unsetPortalInviteLastSentAt() {
        portalInviteLastSentAt = null;
    }

    /**
     * Internal Getter for PortalInviteLastAcceptedAt.
     * The timestamp of when the Billing Portal invite was last accepted
     * @return Returns the Internal ZonedDateTime
     */
    @JsonGetter("portal_invite_last_accepted_at")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.ZonedRfc8601DateTimeSerializer.class)
    protected OptionalNullable<ZonedDateTime> internalGetPortalInviteLastAcceptedAt() {
        return this.portalInviteLastAcceptedAt;
    }

    /**
     * Getter for PortalInviteLastAcceptedAt.
     * The timestamp of when the Billing Portal invite was last accepted
     * @return Returns the ZonedDateTime
     */
    public ZonedDateTime getPortalInviteLastAcceptedAt() {
        return OptionalNullable.getFrom(portalInviteLastAcceptedAt);
    }

    /**
     * Setter for PortalInviteLastAcceptedAt.
     * The timestamp of when the Billing Portal invite was last accepted
     * @param portalInviteLastAcceptedAt Value for ZonedDateTime
     */
    @JsonSetter("portal_invite_last_accepted_at")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    public void setPortalInviteLastAcceptedAt(ZonedDateTime portalInviteLastAcceptedAt) {
        this.portalInviteLastAcceptedAt = OptionalNullable.of(portalInviteLastAcceptedAt);
    }

    /**
     * UnSetter for PortalInviteLastAcceptedAt.
     * The timestamp of when the Billing Portal invite was last accepted
     */
    public void unsetPortalInviteLastAcceptedAt() {
        portalInviteLastAcceptedAt = null;
    }

    /**
     * Getter for TaxExempt.
     * The tax exempt status for the customer. Acceptable values are true or 1 for true and false or
     * 0 for false.
     * @return Returns the Boolean
     */
    @JsonGetter("tax_exempt")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getTaxExempt() {
        return taxExempt;
    }

    /**
     * Setter for TaxExempt.
     * The tax exempt status for the customer. Acceptable values are true or 1 for true and false or
     * 0 for false.
     * @param taxExempt Value for Boolean
     */
    @JsonSetter("tax_exempt")
    public void setTaxExempt(Boolean taxExempt) {
        this.taxExempt = taxExempt;
    }

    /**
     * Getter for Surcharging.
     * Whether surcharging is enabled for the customer. Only included on sites where surcharging
     * control is enabled.
     * @return Returns the Boolean
     */
    @JsonGetter("surcharging")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getSurcharging() {
        return surcharging;
    }

    /**
     * Setter for Surcharging.
     * Whether surcharging is enabled for the customer. Only included on sites where surcharging
     * control is enabled.
     * @param surcharging Value for Boolean
     */
    @JsonSetter("surcharging")
    public void setSurcharging(Boolean surcharging) {
        this.surcharging = surcharging;
    }

    /**
     * Internal Getter for VatNumber.
     * The VAT business identification number for the customer. This number is used to determine VAT
     * tax opt out rules. It is not validated when added or updated on a customer record. Instead,
     * it is validated via VIES before calculating taxes. Only valid business identification numbers
     * will allow for VAT opt out. When the customer holds an entity identifier, this field returns
     * that identifier's value, whatever its kind.
     * @return Returns the Internal String
     */
    @JsonGetter("vat_number")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetVatNumber() {
        return this.vatNumber;
    }

    /**
     * Getter for VatNumber.
     * The VAT business identification number for the customer. This number is used to determine VAT
     * tax opt out rules. It is not validated when added or updated on a customer record. Instead,
     * it is validated via VIES before calculating taxes. Only valid business identification numbers
     * will allow for VAT opt out. When the customer holds an entity identifier, this field returns
     * that identifier's value, whatever its kind.
     * @return Returns the String
     */
    public String getVatNumber() {
        return OptionalNullable.getFrom(vatNumber);
    }

    /**
     * Setter for VatNumber.
     * The VAT business identification number for the customer. This number is used to determine VAT
     * tax opt out rules. It is not validated when added or updated on a customer record. Instead,
     * it is validated via VIES before calculating taxes. Only valid business identification numbers
     * will allow for VAT opt out. When the customer holds an entity identifier, this field returns
     * that identifier's value, whatever its kind.
     * @param vatNumber Value for String
     */
    @JsonSetter("vat_number")
    public void setVatNumber(String vatNumber) {
        this.vatNumber = OptionalNullable.of(vatNumber);
    }

    /**
     * UnSetter for VatNumber.
     * The VAT business identification number for the customer. This number is used to determine VAT
     * tax opt out rules. It is not validated when added or updated on a customer record. Instead,
     * it is validated via VIES before calculating taxes. Only valid business identification numbers
     * will allow for VAT opt out. When the customer holds an entity identifier, this field returns
     * that identifier's value, whatever its kind.
     */
    public void unsetVatNumber() {
        vatNumber = null;
    }

    /**
     * Internal Getter for VatCountry.
     * The two-letter ISO 3166-1 country code that qualifies the customer's VAT number. Set to
     * `null` when an identifier is stored through `entity_identifier_kind` for a kind that is not
     * tied to a VAT country, meaning `company_reg`, `gln`, `duns`, or `lei`.
     * @return Returns the Internal String
     */
    @JsonGetter("vat_country")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetVatCountry() {
        return this.vatCountry;
    }

    /**
     * Getter for VatCountry.
     * The two-letter ISO 3166-1 country code that qualifies the customer's VAT number. Set to
     * `null` when an identifier is stored through `entity_identifier_kind` for a kind that is not
     * tied to a VAT country, meaning `company_reg`, `gln`, `duns`, or `lei`.
     * @return Returns the String
     */
    public String getVatCountry() {
        return OptionalNullable.getFrom(vatCountry);
    }

    /**
     * Setter for VatCountry.
     * The two-letter ISO 3166-1 country code that qualifies the customer's VAT number. Set to
     * `null` when an identifier is stored through `entity_identifier_kind` for a kind that is not
     * tied to a VAT country, meaning `company_reg`, `gln`, `duns`, or `lei`.
     * @param vatCountry Value for String
     */
    @JsonSetter("vat_country")
    public void setVatCountry(String vatCountry) {
        this.vatCountry = OptionalNullable.of(vatCountry);
    }

    /**
     * UnSetter for VatCountry.
     * The two-letter ISO 3166-1 country code that qualifies the customer's VAT number. Set to
     * `null` when an identifier is stored through `entity_identifier_kind` for a kind that is not
     * tied to a VAT country, meaning `company_reg`, `gln`, `duns`, or `lei`.
     */
    public void unsetVatCountry() {
        vatCountry = null;
    }

    /**
     * Internal Getter for EntityIdentifierKind.
     * The kind of tax or business identifier held by the customer. Returned as `null` when the
     * customer has no entity identifier, including a legacy customer whose `vat_number` predates
     * entity identifiers.
     * @return Returns the Internal EntityIdentifierKind
     */
    @JsonGetter("entity_identifier_kind")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<EntityIdentifierKind> internalGetEntityIdentifierKind() {
        return this.entityIdentifierKind;
    }

    /**
     * Getter for EntityIdentifierKind.
     * The kind of tax or business identifier held by the customer. Returned as `null` when the
     * customer has no entity identifier, including a legacy customer whose `vat_number` predates
     * entity identifiers.
     * @return Returns the EntityIdentifierKind
     */
    public EntityIdentifierKind getEntityIdentifierKind() {
        return OptionalNullable.getFrom(entityIdentifierKind);
    }

    /**
     * Setter for EntityIdentifierKind.
     * The kind of tax or business identifier held by the customer. Returned as `null` when the
     * customer has no entity identifier, including a legacy customer whose `vat_number` predates
     * entity identifiers.
     * @param entityIdentifierKind Value for EntityIdentifierKind
     */
    @JsonSetter("entity_identifier_kind")
    public void setEntityIdentifierKind(EntityIdentifierKind entityIdentifierKind) {
        this.entityIdentifierKind = OptionalNullable.of(entityIdentifierKind);
    }

    /**
     * UnSetter for EntityIdentifierKind.
     * The kind of tax or business identifier held by the customer. Returned as `null` when the
     * customer has no entity identifier, including a legacy customer whose `vat_number` predates
     * entity identifiers.
     */
    public void unsetEntityIdentifierKind() {
        entityIdentifierKind = null;
    }

    /**
     * Internal Getter for EntityIdentifierValue.
     * The value of the customer's tax or business identifier. Returned as `null` when the customer
     * has no entity identifier.
     * @return Returns the Internal String
     */
    @JsonGetter("entity_identifier_value")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetEntityIdentifierValue() {
        return this.entityIdentifierValue;
    }

    /**
     * Getter for EntityIdentifierValue.
     * The value of the customer's tax or business identifier. Returned as `null` when the customer
     * has no entity identifier.
     * @return Returns the String
     */
    public String getEntityIdentifierValue() {
        return OptionalNullable.getFrom(entityIdentifierValue);
    }

    /**
     * Setter for EntityIdentifierValue.
     * The value of the customer's tax or business identifier. Returned as `null` when the customer
     * has no entity identifier.
     * @param entityIdentifierValue Value for String
     */
    @JsonSetter("entity_identifier_value")
    public void setEntityIdentifierValue(String entityIdentifierValue) {
        this.entityIdentifierValue = OptionalNullable.of(entityIdentifierValue);
    }

    /**
     * UnSetter for EntityIdentifierValue.
     * The value of the customer's tax or business identifier. Returned as `null` when the customer
     * has no entity identifier.
     */
    public void unsetEntityIdentifierValue() {
        entityIdentifierValue = null;
    }

    /**
     * Internal Getter for ParentId.
     * The parent ID in Chargify if applicable. Parent is another Customer object.
     * @return Returns the Internal Integer
     */
    @JsonGetter("parent_id")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<Integer> internalGetParentId() {
        return this.parentId;
    }

    /**
     * Getter for ParentId.
     * The parent ID in Chargify if applicable. Parent is another Customer object.
     * @return Returns the Integer
     */
    public Integer getParentId() {
        return OptionalNullable.getFrom(parentId);
    }

    /**
     * Setter for ParentId.
     * The parent ID in Chargify if applicable. Parent is another Customer object.
     * @param parentId Value for Integer
     */
    @JsonSetter("parent_id")
    public void setParentId(Integer parentId) {
        this.parentId = OptionalNullable.of(parentId);
    }

    /**
     * UnSetter for ParentId.
     * The parent ID in Chargify if applicable. Parent is another Customer object.
     */
    public void unsetParentId() {
        parentId = null;
    }

    /**
     * Internal Getter for Locale.
     * The locale for the customer to identify language-region
     * @return Returns the Internal String
     */
    @JsonGetter("locale")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetLocale() {
        return this.locale;
    }

    /**
     * Getter for Locale.
     * The locale for the customer to identify language-region
     * @return Returns the String
     */
    public String getLocale() {
        return OptionalNullable.getFrom(locale);
    }

    /**
     * Setter for Locale.
     * The locale for the customer to identify language-region
     * @param locale Value for String
     */
    @JsonSetter("locale")
    public void setLocale(String locale) {
        this.locale = OptionalNullable.of(locale);
    }

    /**
     * UnSetter for Locale.
     * The locale for the customer to identify language-region
     */
    public void unsetLocale() {
        locale = null;
    }

    /**
     * Internal Getter for DefaultSubscriptionGroupUid.
     * @return Returns the Internal String
     */
    @JsonGetter("default_subscription_group_uid")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetDefaultSubscriptionGroupUid() {
        return this.defaultSubscriptionGroupUid;
    }

    /**
     * Getter for DefaultSubscriptionGroupUid.
     * @return Returns the String
     */
    public String getDefaultSubscriptionGroupUid() {
        return OptionalNullable.getFrom(defaultSubscriptionGroupUid);
    }

    /**
     * Setter for DefaultSubscriptionGroupUid.
     * @param defaultSubscriptionGroupUid Value for String
     */
    @JsonSetter("default_subscription_group_uid")
    public void setDefaultSubscriptionGroupUid(String defaultSubscriptionGroupUid) {
        this.defaultSubscriptionGroupUid = OptionalNullable.of(defaultSubscriptionGroupUid);
    }

    /**
     * UnSetter for DefaultSubscriptionGroupUid.
     */
    public void unsetDefaultSubscriptionGroupUid() {
        defaultSubscriptionGroupUid = null;
    }

    /**
     * Internal Getter for SalesforceId.
     * The Salesforce ID for the customer
     * @return Returns the Internal String
     */
    @JsonGetter("salesforce_id")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetSalesforceId() {
        return this.salesforceId;
    }

    /**
     * Getter for SalesforceId.
     * The Salesforce ID for the customer
     * @return Returns the String
     */
    public String getSalesforceId() {
        return OptionalNullable.getFrom(salesforceId);
    }

    /**
     * Setter for SalesforceId.
     * The Salesforce ID for the customer
     * @param salesforceId Value for String
     */
    @JsonSetter("salesforce_id")
    public void setSalesforceId(String salesforceId) {
        this.salesforceId = OptionalNullable.of(salesforceId);
    }

    /**
     * UnSetter for SalesforceId.
     * The Salesforce ID for the customer
     */
    public void unsetSalesforceId() {
        salesforceId = null;
    }

    /**
     * Internal Getter for TaxExemptReason.
     * The Tax Exemption Reason Code for the customer
     * @return Returns the Internal String
     */
    @JsonGetter("tax_exempt_reason")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetTaxExemptReason() {
        return this.taxExemptReason;
    }

    /**
     * Getter for TaxExemptReason.
     * The Tax Exemption Reason Code for the customer
     * @return Returns the String
     */
    public String getTaxExemptReason() {
        return OptionalNullable.getFrom(taxExemptReason);
    }

    /**
     * Setter for TaxExemptReason.
     * The Tax Exemption Reason Code for the customer
     * @param taxExemptReason Value for String
     */
    @JsonSetter("tax_exempt_reason")
    public void setTaxExemptReason(String taxExemptReason) {
        this.taxExemptReason = OptionalNullable.of(taxExemptReason);
    }

    /**
     * UnSetter for TaxExemptReason.
     * The Tax Exemption Reason Code for the customer
     */
    public void unsetTaxExemptReason() {
        taxExemptReason = null;
    }

    /**
     * Internal Getter for DefaultAutoRenewalProfileId.
     * The default auto-renewal profile ID for the customer
     * @return Returns the Internal Integer
     */
    @JsonGetter("default_auto_renewal_profile_id")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<Integer> internalGetDefaultAutoRenewalProfileId() {
        return this.defaultAutoRenewalProfileId;
    }

    /**
     * Getter for DefaultAutoRenewalProfileId.
     * The default auto-renewal profile ID for the customer
     * @return Returns the Integer
     */
    public Integer getDefaultAutoRenewalProfileId() {
        return OptionalNullable.getFrom(defaultAutoRenewalProfileId);
    }

    /**
     * Setter for DefaultAutoRenewalProfileId.
     * The default auto-renewal profile ID for the customer
     * @param defaultAutoRenewalProfileId Value for Integer
     */
    @JsonSetter("default_auto_renewal_profile_id")
    public void setDefaultAutoRenewalProfileId(Integer defaultAutoRenewalProfileId) {
        this.defaultAutoRenewalProfileId = OptionalNullable.of(defaultAutoRenewalProfileId);
    }

    /**
     * UnSetter for DefaultAutoRenewalProfileId.
     * The default auto-renewal profile ID for the customer
     */
    public void unsetDefaultAutoRenewalProfileId() {
        defaultAutoRenewalProfileId = null;
    }

    /**
     * Internal Getter for Maxioid.
     * The Maxio-generated unique identifier for the customer.
     * @return Returns the Internal String
     */
    @JsonGetter("maxioid")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetMaxioid() {
        return this.maxioid;
    }

    /**
     * Getter for Maxioid.
     * The Maxio-generated unique identifier for the customer.
     * @return Returns the String
     */
    public String getMaxioid() {
        return OptionalNullable.getFrom(maxioid);
    }

    /**
     * Setter for Maxioid.
     * The Maxio-generated unique identifier for the customer.
     * @param maxioid Value for String
     */
    @JsonSetter("maxioid")
    public void setMaxioid(String maxioid) {
        this.maxioid = OptionalNullable.of(maxioid);
    }

    /**
     * UnSetter for Maxioid.
     * The Maxio-generated unique identifier for the customer.
     */
    public void unsetMaxioid() {
        maxioid = null;
    }

    /**
     * Internal Getter for BrandingThemeId.
     * The ID of the Branding Theme assigned to this customer as the customer's default Branding
     * Theme. This customer-level Branding Theme is used when a subscription does not have its own
     * subscription-level Branding Theme. Available only when Branding Themes are enabled for the
     * site.
     * @return Returns the Internal Integer
     */
    @JsonGetter("branding_theme_id")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<Integer> internalGetBrandingThemeId() {
        return this.brandingThemeId;
    }

    /**
     * Getter for BrandingThemeId.
     * The ID of the Branding Theme assigned to this customer as the customer's default Branding
     * Theme. This customer-level Branding Theme is used when a subscription does not have its own
     * subscription-level Branding Theme. Available only when Branding Themes are enabled for the
     * site.
     * @return Returns the Integer
     */
    public Integer getBrandingThemeId() {
        return OptionalNullable.getFrom(brandingThemeId);
    }

    /**
     * Setter for BrandingThemeId.
     * The ID of the Branding Theme assigned to this customer as the customer's default Branding
     * Theme. This customer-level Branding Theme is used when a subscription does not have its own
     * subscription-level Branding Theme. Available only when Branding Themes are enabled for the
     * site.
     * @param brandingThemeId Value for Integer
     */
    @JsonSetter("branding_theme_id")
    public void setBrandingThemeId(Integer brandingThemeId) {
        this.brandingThemeId = OptionalNullable.of(brandingThemeId);
    }

    /**
     * UnSetter for BrandingThemeId.
     * The ID of the Branding Theme assigned to this customer as the customer's default Branding
     * Theme. This customer-level Branding Theme is used when a subscription does not have its own
     * subscription-level Branding Theme. Available only when Branding Themes are enabled for the
     * site.
     */
    public void unsetBrandingThemeId() {
        brandingThemeId = null;
    }

    /**
     * Internal Getter for ElectronicAddressKind.
     * The kind of electronic address held by the customer, such as `ovt_fi` or
     * `addressing_line_fr`. Returned as `null` when the customer has no electronic address.
     * @return Returns the Internal String
     */
    @JsonGetter("electronic_address_kind")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetElectronicAddressKind() {
        return this.electronicAddressKind;
    }

    /**
     * Getter for ElectronicAddressKind.
     * The kind of electronic address held by the customer, such as `ovt_fi` or
     * `addressing_line_fr`. Returned as `null` when the customer has no electronic address.
     * @return Returns the String
     */
    public String getElectronicAddressKind() {
        return OptionalNullable.getFrom(electronicAddressKind);
    }

    /**
     * Setter for ElectronicAddressKind.
     * The kind of electronic address held by the customer, such as `ovt_fi` or
     * `addressing_line_fr`. Returned as `null` when the customer has no electronic address.
     * @param electronicAddressKind Value for String
     */
    @JsonSetter("electronic_address_kind")
    public void setElectronicAddressKind(String electronicAddressKind) {
        this.electronicAddressKind = OptionalNullable.of(electronicAddressKind);
    }

    /**
     * UnSetter for ElectronicAddressKind.
     * The kind of electronic address held by the customer, such as `ovt_fi` or
     * `addressing_line_fr`. Returned as `null` when the customer has no electronic address.
     */
    public void unsetElectronicAddressKind() {
        electronicAddressKind = null;
    }

    /**
     * Internal Getter for ElectronicAddressValue.
     * The customer's electronic address identifier value. Returned as `null` when the customer has
     * no electronic address.
     * @return Returns the Internal String
     */
    @JsonGetter("electronic_address_value")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetElectronicAddressValue() {
        return this.electronicAddressValue;
    }

    /**
     * Getter for ElectronicAddressValue.
     * The customer's electronic address identifier value. Returned as `null` when the customer has
     * no electronic address.
     * @return Returns the String
     */
    public String getElectronicAddressValue() {
        return OptionalNullable.getFrom(electronicAddressValue);
    }

    /**
     * Setter for ElectronicAddressValue.
     * The customer's electronic address identifier value. Returned as `null` when the customer has
     * no electronic address.
     * @param electronicAddressValue Value for String
     */
    @JsonSetter("electronic_address_value")
    public void setElectronicAddressValue(String electronicAddressValue) {
        this.electronicAddressValue = OptionalNullable.of(electronicAddressValue);
    }

    /**
     * UnSetter for ElectronicAddressValue.
     * The customer's electronic address identifier value. Returned as `null` when the customer has
     * no electronic address.
     */
    public void unsetElectronicAddressValue() {
        electronicAddressValue = null;
    }

    /**
     * Internal Getter for AutopayEnrollment.
     * The customer's autopay enrollment mode: `disabled`, `manual_enroll`, or `auto_enroll`.
     * Returned as `null` when no mode is set. This field is omitted on sites without
     * invoice-centric billing.
     * @return Returns the Internal String
     */
    @JsonGetter("autopay_enrollment")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonSerialize(using = OptionalNullable.Serializer.class)
    protected OptionalNullable<String> internalGetAutopayEnrollment() {
        return this.autopayEnrollment;
    }

    /**
     * Getter for AutopayEnrollment.
     * The customer's autopay enrollment mode: `disabled`, `manual_enroll`, or `auto_enroll`.
     * Returned as `null` when no mode is set. This field is omitted on sites without
     * invoice-centric billing.
     * @return Returns the String
     */
    public String getAutopayEnrollment() {
        return OptionalNullable.getFrom(autopayEnrollment);
    }

    /**
     * Setter for AutopayEnrollment.
     * The customer's autopay enrollment mode: `disabled`, `manual_enroll`, or `auto_enroll`.
     * Returned as `null` when no mode is set. This field is omitted on sites without
     * invoice-centric billing.
     * @param autopayEnrollment Value for String
     */
    @JsonSetter("autopay_enrollment")
    public void setAutopayEnrollment(String autopayEnrollment) {
        this.autopayEnrollment = OptionalNullable.of(autopayEnrollment);
    }

    /**
     * UnSetter for AutopayEnrollment.
     * The customer's autopay enrollment mode: `disabled`, `manual_enroll`, or `auto_enroll`.
     * Returned as `null` when no mode is set. This field is omitted on sites without
     * invoice-centric billing.
     */
    public void unsetAutopayEnrollment() {
        autopayEnrollment = null;
    }

    /**
     * Converts this Customer into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Customer [" + "firstName=" + firstName + ", lastName=" + lastName + ", email="
                + email + ", ccEmails=" + ccEmails + ", organization=" + organization
                + ", reference=" + reference + ", id=" + id + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt + ", address=" + address + ", address2=" + address2
                + ", city=" + city + ", state=" + state + ", stateName=" + stateName + ", zip="
                + zip + ", country=" + country + ", countryName=" + countryName + ", phone=" + phone
                + ", verified=" + verified + ", portalCustomerCreatedAt=" + portalCustomerCreatedAt
                + ", portalInviteLastSentAt=" + portalInviteLastSentAt
                + ", portalInviteLastAcceptedAt=" + portalInviteLastAcceptedAt + ", taxExempt="
                + taxExempt + ", surcharging=" + surcharging + ", vatNumber=" + vatNumber
                + ", vatCountry=" + vatCountry + ", entityIdentifierKind=" + entityIdentifierKind
                + ", entityIdentifierValue=" + entityIdentifierValue + ", parentId=" + parentId
                + ", locale=" + locale + ", defaultSubscriptionGroupUid="
                + defaultSubscriptionGroupUid + ", salesforceId=" + salesforceId
                + ", taxExemptReason=" + taxExemptReason + ", defaultAutoRenewalProfileId="
                + defaultAutoRenewalProfileId + ", maxioid=" + maxioid + ", brandingThemeId="
                + brandingThemeId + ", electronicAddressKind=" + electronicAddressKind
                + ", electronicAddressValue=" + electronicAddressValue + ", autopayEnrollment="
                + autopayEnrollment + ", additionalProperties=" + getAdditionalProperties() + "]";
    }

    /**
     * Builds a new {@link Customer.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Customer.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .firstName(getFirstName())
                .lastName(getLastName())
                .email(getEmail())
                .id(getId())
                .createdAt(getCreatedAt())
                .updatedAt(getUpdatedAt())
                .taxExempt(getTaxExempt())
                .surcharging(getSurcharging());
        builder.ccEmails = internalGetCcEmails();
        builder.organization = internalGetOrganization();
        builder.reference = internalGetReference();
        builder.address = internalGetAddress();
        builder.address2 = internalGetAddress2();
        builder.city = internalGetCity();
        builder.state = internalGetState();
        builder.stateName = internalGetStateName();
        builder.zip = internalGetZip();
        builder.country = internalGetCountry();
        builder.countryName = internalGetCountryName();
        builder.phone = internalGetPhone();
        builder.verified = internalGetVerified();
        builder.portalCustomerCreatedAt = internalGetPortalCustomerCreatedAt();
        builder.portalInviteLastSentAt = internalGetPortalInviteLastSentAt();
        builder.portalInviteLastAcceptedAt = internalGetPortalInviteLastAcceptedAt();
        builder.vatNumber = internalGetVatNumber();
        builder.vatCountry = internalGetVatCountry();
        builder.entityIdentifierKind = internalGetEntityIdentifierKind();
        builder.entityIdentifierValue = internalGetEntityIdentifierValue();
        builder.parentId = internalGetParentId();
        builder.locale = internalGetLocale();
        builder.defaultSubscriptionGroupUid = internalGetDefaultSubscriptionGroupUid();
        builder.salesforceId = internalGetSalesforceId();
        builder.taxExemptReason = internalGetTaxExemptReason();
        builder.defaultAutoRenewalProfileId = internalGetDefaultAutoRenewalProfileId();
        builder.maxioid = internalGetMaxioid();
        builder.brandingThemeId = internalGetBrandingThemeId();
        builder.electronicAddressKind = internalGetElectronicAddressKind();
        builder.electronicAddressValue = internalGetElectronicAddressValue();
        builder.autopayEnrollment = internalGetAutopayEnrollment();
        return builder;
    }

    /**
     * Class to build instances of {@link Customer}.
     */
    public static class Builder {
        private String firstName;
        private String lastName;
        private String email;
        private OptionalNullable<String> ccEmails;
        private OptionalNullable<String> organization;
        private OptionalNullable<String> reference;
        private Integer id;
        private ZonedDateTime createdAt;
        private ZonedDateTime updatedAt;
        private OptionalNullable<String> address;
        private OptionalNullable<String> address2;
        private OptionalNullable<String> city;
        private OptionalNullable<String> state;
        private OptionalNullable<String> stateName;
        private OptionalNullable<String> zip;
        private OptionalNullable<String> country;
        private OptionalNullable<String> countryName;
        private OptionalNullable<String> phone;
        private OptionalNullable<Boolean> verified;
        private OptionalNullable<ZonedDateTime> portalCustomerCreatedAt;
        private OptionalNullable<ZonedDateTime> portalInviteLastSentAt;
        private OptionalNullable<ZonedDateTime> portalInviteLastAcceptedAt;
        private Boolean taxExempt;
        private Boolean surcharging;
        private OptionalNullable<String> vatNumber;
        private OptionalNullable<String> vatCountry;
        private OptionalNullable<EntityIdentifierKind> entityIdentifierKind;
        private OptionalNullable<String> entityIdentifierValue;
        private OptionalNullable<Integer> parentId;
        private OptionalNullable<String> locale;
        private OptionalNullable<String> defaultSubscriptionGroupUid;
        private OptionalNullable<String> salesforceId;
        private OptionalNullable<String> taxExemptReason;
        private OptionalNullable<Integer> defaultAutoRenewalProfileId;
        private OptionalNullable<String> maxioid;
        private OptionalNullable<Integer> brandingThemeId;
        private OptionalNullable<String> electronicAddressKind;
        private OptionalNullable<String> electronicAddressValue;
        private OptionalNullable<String> autopayEnrollment;



        /**
         * Setter for firstName.
         * @param  firstName  String value for firstName.
         * @return Builder
         */
        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * Setter for lastName.
         * @param  lastName  String value for lastName.
         * @return Builder
         */
        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        /**
         * Setter for email.
         * @param  email  String value for email.
         * @return Builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * Setter for ccEmails.
         * @param  ccEmails  String value for ccEmails.
         * @return Builder
         */
        public Builder ccEmails(String ccEmails) {
            this.ccEmails = OptionalNullable.of(ccEmails);
            return this;
        }

        /**
         * UnSetter for ccEmails.
         * @return Builder
         */
        public Builder unsetCcEmails() {
            ccEmails = null;
            return this;
        }

        /**
         * Setter for organization.
         * @param  organization  String value for organization.
         * @return Builder
         */
        public Builder organization(String organization) {
            this.organization = OptionalNullable.of(organization);
            return this;
        }

        /**
         * UnSetter for organization.
         * @return Builder
         */
        public Builder unsetOrganization() {
            organization = null;
            return this;
        }

        /**
         * Setter for reference.
         * @param  reference  String value for reference.
         * @return Builder
         */
        public Builder reference(String reference) {
            this.reference = OptionalNullable.of(reference);
            return this;
        }

        /**
         * UnSetter for reference.
         * @return Builder
         */
        public Builder unsetReference() {
            reference = null;
            return this;
        }

        /**
         * Setter for id.
         * @param  id  Integer value for id.
         * @return Builder
         */
        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        /**
         * Setter for createdAt.
         * @param  createdAt  ZonedDateTime value for createdAt.
         * @return Builder
         */
        public Builder createdAt(ZonedDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Setter for updatedAt.
         * @param  updatedAt  ZonedDateTime value for updatedAt.
         * @return Builder
         */
        public Builder updatedAt(ZonedDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * Setter for address.
         * @param  address  String value for address.
         * @return Builder
         */
        public Builder address(String address) {
            this.address = OptionalNullable.of(address);
            return this;
        }

        /**
         * UnSetter for address.
         * @return Builder
         */
        public Builder unsetAddress() {
            address = null;
            return this;
        }

        /**
         * Setter for address2.
         * @param  address2  String value for address2.
         * @return Builder
         */
        public Builder address2(String address2) {
            this.address2 = OptionalNullable.of(address2);
            return this;
        }

        /**
         * UnSetter for address2.
         * @return Builder
         */
        public Builder unsetAddress2() {
            address2 = null;
            return this;
        }

        /**
         * Setter for city.
         * @param  city  String value for city.
         * @return Builder
         */
        public Builder city(String city) {
            this.city = OptionalNullable.of(city);
            return this;
        }

        /**
         * UnSetter for city.
         * @return Builder
         */
        public Builder unsetCity() {
            city = null;
            return this;
        }

        /**
         * Setter for state.
         * @param  state  String value for state.
         * @return Builder
         */
        public Builder state(String state) {
            this.state = OptionalNullable.of(state);
            return this;
        }

        /**
         * UnSetter for state.
         * @return Builder
         */
        public Builder unsetState() {
            state = null;
            return this;
        }

        /**
         * Setter for stateName.
         * @param  stateName  String value for stateName.
         * @return Builder
         */
        public Builder stateName(String stateName) {
            this.stateName = OptionalNullable.of(stateName);
            return this;
        }

        /**
         * UnSetter for stateName.
         * @return Builder
         */
        public Builder unsetStateName() {
            stateName = null;
            return this;
        }

        /**
         * Setter for zip.
         * @param  zip  String value for zip.
         * @return Builder
         */
        public Builder zip(String zip) {
            this.zip = OptionalNullable.of(zip);
            return this;
        }

        /**
         * UnSetter for zip.
         * @return Builder
         */
        public Builder unsetZip() {
            zip = null;
            return this;
        }

        /**
         * Setter for country.
         * @param  country  String value for country.
         * @return Builder
         */
        public Builder country(String country) {
            this.country = OptionalNullable.of(country);
            return this;
        }

        /**
         * UnSetter for country.
         * @return Builder
         */
        public Builder unsetCountry() {
            country = null;
            return this;
        }

        /**
         * Setter for countryName.
         * @param  countryName  String value for countryName.
         * @return Builder
         */
        public Builder countryName(String countryName) {
            this.countryName = OptionalNullable.of(countryName);
            return this;
        }

        /**
         * UnSetter for countryName.
         * @return Builder
         */
        public Builder unsetCountryName() {
            countryName = null;
            return this;
        }

        /**
         * Setter for phone.
         * @param  phone  String value for phone.
         * @return Builder
         */
        public Builder phone(String phone) {
            this.phone = OptionalNullable.of(phone);
            return this;
        }

        /**
         * UnSetter for phone.
         * @return Builder
         */
        public Builder unsetPhone() {
            phone = null;
            return this;
        }

        /**
         * Setter for verified.
         * @param  verified  Boolean value for verified.
         * @return Builder
         */
        public Builder verified(Boolean verified) {
            this.verified = OptionalNullable.of(verified);
            return this;
        }

        /**
         * UnSetter for verified.
         * @return Builder
         */
        public Builder unsetVerified() {
            verified = null;
            return this;
        }

        /**
         * Setter for portalCustomerCreatedAt.
         * @param  portalCustomerCreatedAt  ZonedDateTime value for portalCustomerCreatedAt.
         * @return Builder
         */
        public Builder portalCustomerCreatedAt(ZonedDateTime portalCustomerCreatedAt) {
            this.portalCustomerCreatedAt = OptionalNullable.of(portalCustomerCreatedAt);
            return this;
        }

        /**
         * UnSetter for portalCustomerCreatedAt.
         * @return Builder
         */
        public Builder unsetPortalCustomerCreatedAt() {
            portalCustomerCreatedAt = null;
            return this;
        }

        /**
         * Setter for portalInviteLastSentAt.
         * @param  portalInviteLastSentAt  ZonedDateTime value for portalInviteLastSentAt.
         * @return Builder
         */
        public Builder portalInviteLastSentAt(ZonedDateTime portalInviteLastSentAt) {
            this.portalInviteLastSentAt = OptionalNullable.of(portalInviteLastSentAt);
            return this;
        }

        /**
         * UnSetter for portalInviteLastSentAt.
         * @return Builder
         */
        public Builder unsetPortalInviteLastSentAt() {
            portalInviteLastSentAt = null;
            return this;
        }

        /**
         * Setter for portalInviteLastAcceptedAt.
         * @param  portalInviteLastAcceptedAt  ZonedDateTime value for portalInviteLastAcceptedAt.
         * @return Builder
         */
        public Builder portalInviteLastAcceptedAt(ZonedDateTime portalInviteLastAcceptedAt) {
            this.portalInviteLastAcceptedAt = OptionalNullable.of(portalInviteLastAcceptedAt);
            return this;
        }

        /**
         * UnSetter for portalInviteLastAcceptedAt.
         * @return Builder
         */
        public Builder unsetPortalInviteLastAcceptedAt() {
            portalInviteLastAcceptedAt = null;
            return this;
        }

        /**
         * Setter for taxExempt.
         * @param  taxExempt  Boolean value for taxExempt.
         * @return Builder
         */
        public Builder taxExempt(Boolean taxExempt) {
            this.taxExempt = taxExempt;
            return this;
        }

        /**
         * Setter for surcharging.
         * @param  surcharging  Boolean value for surcharging.
         * @return Builder
         */
        public Builder surcharging(Boolean surcharging) {
            this.surcharging = surcharging;
            return this;
        }

        /**
         * Setter for vatNumber.
         * @param  vatNumber  String value for vatNumber.
         * @return Builder
         */
        public Builder vatNumber(String vatNumber) {
            this.vatNumber = OptionalNullable.of(vatNumber);
            return this;
        }

        /**
         * UnSetter for vatNumber.
         * @return Builder
         */
        public Builder unsetVatNumber() {
            vatNumber = null;
            return this;
        }

        /**
         * Setter for vatCountry.
         * @param  vatCountry  String value for vatCountry.
         * @return Builder
         */
        public Builder vatCountry(String vatCountry) {
            this.vatCountry = OptionalNullable.of(vatCountry);
            return this;
        }

        /**
         * UnSetter for vatCountry.
         * @return Builder
         */
        public Builder unsetVatCountry() {
            vatCountry = null;
            return this;
        }

        /**
         * Setter for entityIdentifierKind.
         * @param  entityIdentifierKind  EntityIdentifierKind value for entityIdentifierKind.
         * @return Builder
         */
        public Builder entityIdentifierKind(EntityIdentifierKind entityIdentifierKind) {
            this.entityIdentifierKind = OptionalNullable.of(entityIdentifierKind);
            return this;
        }

        /**
         * UnSetter for entityIdentifierKind.
         * @return Builder
         */
        public Builder unsetEntityIdentifierKind() {
            entityIdentifierKind = null;
            return this;
        }

        /**
         * Setter for entityIdentifierValue.
         * @param  entityIdentifierValue  String value for entityIdentifierValue.
         * @return Builder
         */
        public Builder entityIdentifierValue(String entityIdentifierValue) {
            this.entityIdentifierValue = OptionalNullable.of(entityIdentifierValue);
            return this;
        }

        /**
         * UnSetter for entityIdentifierValue.
         * @return Builder
         */
        public Builder unsetEntityIdentifierValue() {
            entityIdentifierValue = null;
            return this;
        }

        /**
         * Setter for parentId.
         * @param  parentId  Integer value for parentId.
         * @return Builder
         */
        public Builder parentId(Integer parentId) {
            this.parentId = OptionalNullable.of(parentId);
            return this;
        }

        /**
         * UnSetter for parentId.
         * @return Builder
         */
        public Builder unsetParentId() {
            parentId = null;
            return this;
        }

        /**
         * Setter for locale.
         * @param  locale  String value for locale.
         * @return Builder
         */
        public Builder locale(String locale) {
            this.locale = OptionalNullable.of(locale);
            return this;
        }

        /**
         * UnSetter for locale.
         * @return Builder
         */
        public Builder unsetLocale() {
            locale = null;
            return this;
        }

        /**
         * Setter for defaultSubscriptionGroupUid.
         * @param  defaultSubscriptionGroupUid  String value for defaultSubscriptionGroupUid.
         * @return Builder
         */
        public Builder defaultSubscriptionGroupUid(String defaultSubscriptionGroupUid) {
            this.defaultSubscriptionGroupUid = OptionalNullable.of(defaultSubscriptionGroupUid);
            return this;
        }

        /**
         * UnSetter for defaultSubscriptionGroupUid.
         * @return Builder
         */
        public Builder unsetDefaultSubscriptionGroupUid() {
            defaultSubscriptionGroupUid = null;
            return this;
        }

        /**
         * Setter for salesforceId.
         * @param  salesforceId  String value for salesforceId.
         * @return Builder
         */
        public Builder salesforceId(String salesforceId) {
            this.salesforceId = OptionalNullable.of(salesforceId);
            return this;
        }

        /**
         * UnSetter for salesforceId.
         * @return Builder
         */
        public Builder unsetSalesforceId() {
            salesforceId = null;
            return this;
        }

        /**
         * Setter for taxExemptReason.
         * @param  taxExemptReason  String value for taxExemptReason.
         * @return Builder
         */
        public Builder taxExemptReason(String taxExemptReason) {
            this.taxExemptReason = OptionalNullable.of(taxExemptReason);
            return this;
        }

        /**
         * UnSetter for taxExemptReason.
         * @return Builder
         */
        public Builder unsetTaxExemptReason() {
            taxExemptReason = null;
            return this;
        }

        /**
         * Setter for defaultAutoRenewalProfileId.
         * @param  defaultAutoRenewalProfileId  Integer value for defaultAutoRenewalProfileId.
         * @return Builder
         */
        public Builder defaultAutoRenewalProfileId(Integer defaultAutoRenewalProfileId) {
            this.defaultAutoRenewalProfileId = OptionalNullable.of(defaultAutoRenewalProfileId);
            return this;
        }

        /**
         * UnSetter for defaultAutoRenewalProfileId.
         * @return Builder
         */
        public Builder unsetDefaultAutoRenewalProfileId() {
            defaultAutoRenewalProfileId = null;
            return this;
        }

        /**
         * Setter for maxioid.
         * @param  maxioid  String value for maxioid.
         * @return Builder
         */
        public Builder maxioid(String maxioid) {
            this.maxioid = OptionalNullable.of(maxioid);
            return this;
        }

        /**
         * UnSetter for maxioid.
         * @return Builder
         */
        public Builder unsetMaxioid() {
            maxioid = null;
            return this;
        }

        /**
         * Setter for brandingThemeId.
         * @param  brandingThemeId  Integer value for brandingThemeId.
         * @return Builder
         */
        public Builder brandingThemeId(Integer brandingThemeId) {
            this.brandingThemeId = OptionalNullable.of(brandingThemeId);
            return this;
        }

        /**
         * UnSetter for brandingThemeId.
         * @return Builder
         */
        public Builder unsetBrandingThemeId() {
            brandingThemeId = null;
            return this;
        }

        /**
         * Setter for electronicAddressKind.
         * @param  electronicAddressKind  String value for electronicAddressKind.
         * @return Builder
         */
        public Builder electronicAddressKind(String electronicAddressKind) {
            this.electronicAddressKind = OptionalNullable.of(electronicAddressKind);
            return this;
        }

        /**
         * UnSetter for electronicAddressKind.
         * @return Builder
         */
        public Builder unsetElectronicAddressKind() {
            electronicAddressKind = null;
            return this;
        }

        /**
         * Setter for electronicAddressValue.
         * @param  electronicAddressValue  String value for electronicAddressValue.
         * @return Builder
         */
        public Builder electronicAddressValue(String electronicAddressValue) {
            this.electronicAddressValue = OptionalNullable.of(electronicAddressValue);
            return this;
        }

        /**
         * UnSetter for electronicAddressValue.
         * @return Builder
         */
        public Builder unsetElectronicAddressValue() {
            electronicAddressValue = null;
            return this;
        }

        /**
         * Setter for autopayEnrollment.
         * @param  autopayEnrollment  String value for autopayEnrollment.
         * @return Builder
         */
        public Builder autopayEnrollment(String autopayEnrollment) {
            this.autopayEnrollment = OptionalNullable.of(autopayEnrollment);
            return this;
        }

        /**
         * UnSetter for autopayEnrollment.
         * @return Builder
         */
        public Builder unsetAutopayEnrollment() {
            autopayEnrollment = null;
            return this;
        }

        /**
         * Builds a new {@link Customer} object using the set fields.
         * @return {@link Customer}
         */
        public Customer build() {
            return new Customer(firstName, lastName, email, ccEmails, organization, reference, id,
                    createdAt, updatedAt, address, address2, city, state, stateName, zip, country,
                    countryName, phone, verified, portalCustomerCreatedAt, portalInviteLastSentAt,
                    portalInviteLastAcceptedAt, taxExempt, surcharging, vatNumber, vatCountry,
                    entityIdentifierKind, entityIdentifierValue, parentId, locale,
                    defaultSubscriptionGroupUid, salesforceId, taxExemptReason,
                    defaultAutoRenewalProfileId, maxioid, brandingThemeId, electronicAddressKind,
                    electronicAddressValue, autopayEnrollment);
        }
    }
}
