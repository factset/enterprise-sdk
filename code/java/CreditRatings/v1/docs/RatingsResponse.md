

# RatingsResponse

Response containing an array of ratings for successfully processed identifiers, plus errors for identifiers that could not be processed.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**data** | [**java.util.List&lt;Ratings&gt;**](Ratings.md) | Array of Ratings Objects for successfully processed identifiers |  [optional]
**errors** | [**java.util.List&lt;RatingsError&gt;**](RatingsError.md) | Array of errors for identifiers that could not be processed. Empty or omitted when all identifiers succeed. |  [optional]
**meta** | [**ResponseMeta**](ResponseMeta.md) |  |  [optional]


## Implemented Interfaces

* Serializable


