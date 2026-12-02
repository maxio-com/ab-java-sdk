/*
 * AdvancedBilling
 *
 * This file was automatically generated for Maxio by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.maxio.advancedbilling.controllers;

import com.maxio.advancedbilling.ApiHelper;
import com.maxio.advancedbilling.Server;
import com.maxio.advancedbilling.exceptions.ApiException;
import com.maxio.advancedbilling.exceptions.EventBasedBillingListSegmentsErrorsException;
import com.maxio.advancedbilling.exceptions.EventBasedBillingSegmentException;
import com.maxio.advancedbilling.exceptions.EventBasedBillingSegmentWriteErrorResponseException;
import com.maxio.advancedbilling.exceptions.SegmentPricePointErrorsException;
import com.maxio.advancedbilling.http.request.HttpMethod;
import com.maxio.advancedbilling.models.BulkCreateSegments;
import com.maxio.advancedbilling.models.BulkUpdateSegments;
import com.maxio.advancedbilling.models.CreateSegmentRequest;
import com.maxio.advancedbilling.models.ListSegmentsForPricePointInput;
import com.maxio.advancedbilling.models.ListSegmentsResponse;
import com.maxio.advancedbilling.models.SegmentResponse;
import com.maxio.advancedbilling.models.UpdateSegmentRequest;
import io.apimatic.core.ApiCall;
import io.apimatic.core.ErrorCase;
import io.apimatic.core.GlobalConfiguration;
import io.apimatic.coreinterfaces.http.request.ArraySerializationFormat;
import java.io.IOException;

/**
 * This class lists all the endpoints of the groups.
 */
public final class EventsBasedBillingSegmentsController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public EventsBasedBillingSegmentsController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Creates a new segment for a component with a segmented metric. It allows you to specify
     * properties to bill upon and prices for each Segment. You can only pass as many
     * "property_values" as the related Metric has segmenting properties defined. You may specify
     * component and/or price point by using either the numeric ID or the `handle:gold` syntax. ##
     * Custom Price Points This endpoint changes segments on catalog price points only. If the price
     * point is a subscription's custom price point, the request returns `422 Unprocessable Entity`
     * with a `price_point` error such as "Segments on a subscription's custom price point can't be
     * changed here. Set them with custom_price on the subscription or component endpoints.", and
     * nothing is saved. To change a subscription's segment rates, send `custom_price.segments` to
     * [Update Subscription]($e/Subscriptions/updateSubscription).
     * @param  componentId  Required parameter: ID or Handle for the Component
     * @param  pricePointId  Required parameter: ID or Handle for the Price Point belonging to the
     *         Component
     * @param  body  Optional parameter:
     * @return    Returns the SegmentResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public SegmentResponse createSegment(
            final String componentId,
            final String pricePointId,
            final CreateSegmentRequest body) throws ApiException, IOException {
        return prepareCreateSegmentRequest(componentId, pricePointId, body).execute();
    }

    /**
     * Builds the ApiCall object for createSegment.
     */
    private ApiCall<SegmentResponse, ApiException> prepareCreateSegmentRequest(
            final String componentId,
            final String pricePointId,
            final CreateSegmentRequest body) {
        return new ApiCall.Builder<SegmentResponse, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments.json")
                        .bodyParam(param -> param.value(body).isRequired(false))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .templateParam(param -> param.key("component_id").value(componentId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(pricePointId)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.POST))
                .responseHandler(responseHandler -> responseHandler
                        .deserializer(
                                response -> ApiHelper.deserialize(response, SegmentResponse.class))
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new EventBasedBillingSegmentWriteErrorResponseException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Lists segments created for a given price point, in order of creation. You can pass `page` and
     * `per_page` parameters in order to access all of the segments. By default it will return `30`
     * records. You can set `per_page` to `200` at most. You may specify component and/or price
     * point by using either the numeric ID or the `handle:gold` syntax. ## Subscription Segment
     * Rates This endpoint also returns the segments of a subscription's custom price point,
     * including segment rates set through `custom_price.segments` on [Create
     * Subscription]($e/Subscriptions/createSubscription) or [Update
     * Subscription]($e/Subscriptions/updateSubscription). Use the subscription component's
     * `price_point_id`, available from [Read Subscription
     * Component]($e/Subscription%20Components/readSubscriptionComponent).
     * @param  input  ListSegmentsForPricePointInput object containing request parameters
     * @return    Returns the ListSegmentsResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ListSegmentsResponse listSegmentsForPricePoint(
            final ListSegmentsForPricePointInput input) throws ApiException, IOException {
        return prepareListSegmentsForPricePointRequest(input).execute();
    }

    /**
     * Builds the ApiCall object for listSegmentsForPricePoint.
     */
    private ApiCall<ListSegmentsResponse, ApiException> prepareListSegmentsForPricePointRequest(
            final ListSegmentsForPricePointInput input) {
        return new ApiCall.Builder<ListSegmentsResponse, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments.json")
                        .queryParam(param -> param.key("page")
                                .value(input.getPage()).isRequired(false))
                        .queryParam(param -> param.key("per_page")
                                .value(input.getPerPage()).isRequired(false))
                        .queryParam(param -> param.key("filter")
                                .value(input.getFilter()).isRequired(false))
                        .queryParam(param -> param.key("currency_prices")
                                .value(input.getCurrencyPrices()).isRequired(false))
                        .templateParam(param -> param.key("component_id").value(input.getComponentId())
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(input.getPricePointId())
                                .shouldEncode(true))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .deserializer(
                                response -> ApiHelper.deserialize(response, ListSegmentsResponse.class))
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new EventBasedBillingListSegmentsErrorsException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Updates a single segment for a component with a segmented metric. You can also update the
     * pricing for the segment. You can specify component and/or price point by using either the
     * numeric ID or the `handle:gold` syntax. ## Custom Price Points This endpoint changes segments
     * on catalog price points only. If the segment belongs to a subscription's custom price point,
     * or the `price_point_id` in the URL names one, the request returns `422 Unprocessable Entity`
     * with a `price_point` error such as "Segments on a subscription's custom price point can't be
     * changed here. Set them with custom_price on the subscription or component endpoints.", and
     * nothing is saved. To change a subscription's segment rates, send `custom_price.segments` to
     * [Update Subscription]($e/Subscriptions/updateSubscription).
     * @param  componentId  Required parameter: ID or Handle of the Component
     * @param  pricePointId  Required parameter: ID or Handle of the Price Point belonging to the
     *         Component
     * @param  id  Required parameter: The ID of the Segment
     * @param  body  Optional parameter:
     * @return    Returns the SegmentResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public SegmentResponse updateSegment(
            final String componentId,
            final String pricePointId,
            final double id,
            final UpdateSegmentRequest body) throws ApiException, IOException {
        return prepareUpdateSegmentRequest(componentId, pricePointId, id, body).execute();
    }

    /**
     * Builds the ApiCall object for updateSegment.
     */
    private ApiCall<SegmentResponse, ApiException> prepareUpdateSegmentRequest(
            final String componentId,
            final String pricePointId,
            final double id,
            final UpdateSegmentRequest body) {
        return new ApiCall.Builder<SegmentResponse, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments/{id}.json")
                        .bodyParam(param -> param.value(body).isRequired(false))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .templateParam(param -> param.key("component_id").value(componentId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(pricePointId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("id").value(id).isRequired(false)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.PUT))
                .responseHandler(responseHandler -> responseHandler
                        .deserializer(
                                response -> ApiHelper.deserialize(response, SegmentResponse.class))
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new EventBasedBillingSegmentWriteErrorResponseException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Deletes a segment with the specified ID. You may specify component and/or price point by
     * using either the numeric ID or the `handle:gold` syntax. ## Custom Price Points This endpoint
     * changes segments on catalog price points only. If the segment belongs to a subscription's
     * custom price point, the request returns `422 Unprocessable Entity` with a `price_point` error
     * such as "Segments on a subscription's custom price point can't be changed here. Set them with
     * custom_price on the subscription or component endpoints.", and nothing is saved. The check
     * uses the segment's own price point, whichever `price_point_id` the URL names. To change a
     * subscription's segment rates, send `custom_price.segments` to [Update
     * Subscription]($e/Subscriptions/updateSubscription).
     * @param  componentId  Required parameter: ID or Handle of the Component
     * @param  pricePointId  Required parameter: ID or Handle of the Price Point belonging to the
     *         Component
     * @param  id  Required parameter: The ID of the Segment
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public void deleteSegment(
            final String componentId,
            final String pricePointId,
            final double id) throws ApiException, IOException {
        prepareDeleteSegmentRequest(componentId, pricePointId, id).execute();
    }

    /**
     * Builds the ApiCall object for deleteSegment.
     */
    private ApiCall<Void, ApiException> prepareDeleteSegmentRequest(
            final String componentId,
            final String pricePointId,
            final double id) {
        return new ApiCall.Builder<Void, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments/{id}.json")
                        .templateParam(param -> param.key("component_id").value(componentId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(pricePointId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("id").value(id).isRequired(false)
                                .shouldEncode(true))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.DELETE))
                .responseHandler(responseHandler -> responseHandler
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new SegmentPricePointErrorsException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Creates multiple segments in one request. The array of segments can contain up to `2000`
     * records. If any of the records contain an error the whole request would fail and none of the
     * requested segments get created. The error response contains a message for only the one
     * segment that failed validation, with the corresponding index in the array. You may specify
     * component and/or price point by using either the numeric ID or the `handle:gold` syntax. ##
     * Custom Price Points This endpoint changes segments on catalog price points only. If the price
     * point is a subscription's custom price point, the request returns `422 Unprocessable Entity`
     * with a `price_point` error such as "Segments on a subscription's custom price point can't be
     * changed here. Set them with custom_price on the subscription or component endpoints.", and
     * nothing is saved. To change a subscription's segment rates, send `custom_price.segments` to
     * [Update Subscription]($e/Subscriptions/updateSubscription).
     * @param  componentId  Required parameter: ID or Handle for the Component
     * @param  pricePointId  Required parameter: ID or Handle for the Price Point belonging to the
     *         Component
     * @param  body  Optional parameter:
     * @return    Returns the ListSegmentsResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ListSegmentsResponse bulkCreateSegments(
            final String componentId,
            final String pricePointId,
            final BulkCreateSegments body) throws ApiException, IOException {
        return prepareBulkCreateSegmentsRequest(componentId, pricePointId, body).execute();
    }

    /**
     * Builds the ApiCall object for bulkCreateSegments.
     */
    private ApiCall<ListSegmentsResponse, ApiException> prepareBulkCreateSegmentsRequest(
            final String componentId,
            final String pricePointId,
            final BulkCreateSegments body) {
        return new ApiCall.Builder<ListSegmentsResponse, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments/bulk.json")
                        .bodyParam(param -> param.value(body).isRequired(false))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .templateParam(param -> param.key("component_id").value(componentId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(pricePointId)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.POST))
                .responseHandler(responseHandler -> responseHandler
                        .deserializer(
                                response -> ApiHelper.deserialize(response, ListSegmentsResponse.class))
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new EventBasedBillingSegmentException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Updates multiple segments in one request. The array of segments can contain up to `1000`
     * records. If any of the records contain an error the whole request would fail and none of the
     * requested segments get updated. The error response contains a message for only the one
     * segment that failed validation, with the corresponding index in the array. You may specify
     * component and/or price point by using either the numeric ID or the `handle:gold` syntax. ##
     * Custom Price Points This endpoint changes segments on catalog price points only. If the price
     * point is a subscription's custom price point, the request returns `422 Unprocessable Entity`
     * with a `price_point` error such as "Segments on a subscription's custom price point can't be
     * changed here. Set them with custom_price on the subscription or component endpoints.", and
     * nothing is saved. To change a subscription's segment rates, send `custom_price.segments` to
     * [Update Subscription]($e/Subscriptions/updateSubscription).
     * @param  componentId  Required parameter: ID or Handle for the Component
     * @param  pricePointId  Required parameter: ID or Handle for the Price Point belonging to the
     *         Component
     * @param  body  Optional parameter:
     * @return    Returns the ListSegmentsResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ListSegmentsResponse bulkUpdateSegments(
            final String componentId,
            final String pricePointId,
            final BulkUpdateSegments body) throws ApiException, IOException {
        return prepareBulkUpdateSegmentsRequest(componentId, pricePointId, body).execute();
    }

    /**
     * Builds the ApiCall object for bulkUpdateSegments.
     */
    private ApiCall<ListSegmentsResponse, ApiException> prepareBulkUpdateSegmentsRequest(
            final String componentId,
            final String pricePointId,
            final BulkUpdateSegments body) {
        return new ApiCall.Builder<ListSegmentsResponse, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.PRODUCTION.value())
                        .path("/components/{component_id}/price_points/{price_point_id}/segments/bulk.json")
                        .bodyParam(param -> param.value(body).isRequired(false))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .templateParam(param -> param.key("component_id").value(componentId)
                                .shouldEncode(true))
                        .templateParam(param -> param.key("price_point_id").value(pricePointId)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("BasicAuth"))
                        .arraySerializationFormat(ArraySerializationFormat.CSV)
                        .httpMethod(HttpMethod.PUT))
                .responseHandler(responseHandler -> responseHandler
                        .deserializer(
                                response -> ApiHelper.deserialize(response, ListSegmentsResponse.class))
                        .nullify404(false)
                        .localErrorCase("404",
                                 ErrorCase.setTemplate("Not Found:'{$response.body}'",
                                (reason, context) -> new ApiException(reason, context)))
                        .localErrorCase("422",
                                 ErrorCase.setTemplate("HTTP Response Not OK. Status code: {$statusCode}. Response: '{$response.body}'.",
                                (reason, context) -> new EventBasedBillingSegmentException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }
}