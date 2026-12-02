
# Event Based Billing Segment Exception

## Structure

`EventBasedBillingSegmentException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Errors` | [`EventBasedBillingSegmentErrorDetails`](../../doc/models/event-based-billing-segment-error-details.md) | Required | - | EventBasedBillingSegmentErrorDetails getErrors() | setErrors(EventBasedBillingSegmentErrorDetails errors) |

## Example

```java
try {
    // make the API call
} catch (EventBasedBillingSegmentException e) {
    e.printStackTrace();
} catch (ApiException e) {
    e.printStackTrace();
}
```

