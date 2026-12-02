
# Segment Price Point Error Details

Price-point validation error details for segment writes.

## Structure

`SegmentPricePointErrorDetails`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `PricePoint` | `List<String>` | Required | - | List<String> getPricePoint() | setPricePoint(List<String> pricePoint) |

## Example

```java
import com.maxio.advancedbilling.models.SegmentPricePointErrorDetails;
import java.util.Arrays;

SegmentPricePointErrorDetails segmentPricePointErrorDetails = new SegmentPricePointErrorDetails.Builder(
    Arrays.asList(
        "price_point2"
    )
)
.build();
```

