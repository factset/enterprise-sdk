

# RatingItem

Rating information for one level. The `level` property identifies which of the three level schemas applies.

## anyOf schemas
* [IssueRatingItem](IssueRatingItem.md)
* [IssuerRatingItem](IssuerRatingItem.md)
* [MunicipalRatingItem](MunicipalRatingItem.md)

## Example
```java
// Import classes:
import com.factset.sdk.CreditRatings.models.RatingItem;
import com.factset.sdk.CreditRatings.models.IssueRatingItem;
import com.factset.sdk.CreditRatings.models.IssuerRatingItem;
import com.factset.sdk.CreditRatings.models.MunicipalRatingItem;

public class Example {
    public static void main(String[] args) {
        RatingItem exampleRatingItem = new RatingItem();

        // create a new IssueRatingItem
        IssueRatingItem exampleIssueRatingItem = new IssueRatingItem();
        // set RatingItem to IssueRatingItem
        exampleRatingItem.setActualInstance(exampleIssueRatingItem);
        // to get back the IssueRatingItem set earlier
        IssueRatingItem testIssueRatingItem = (IssueRatingItem) exampleRatingItem.getActualInstance();

        // create a new IssuerRatingItem
        IssuerRatingItem exampleIssuerRatingItem = new IssuerRatingItem();
        // set RatingItem to IssuerRatingItem
        exampleRatingItem.setActualInstance(exampleIssuerRatingItem);
        // to get back the IssuerRatingItem set earlier
        IssuerRatingItem testIssuerRatingItem = (IssuerRatingItem) exampleRatingItem.getActualInstance();

        // create a new MunicipalRatingItem
        MunicipalRatingItem exampleMunicipalRatingItem = new MunicipalRatingItem();
        // set RatingItem to MunicipalRatingItem
        exampleRatingItem.setActualInstance(exampleMunicipalRatingItem);
        // to get back the MunicipalRatingItem set earlier
        MunicipalRatingItem testMunicipalRatingItem = (MunicipalRatingItem) exampleRatingItem.getActualInstance();
    }
}
```


