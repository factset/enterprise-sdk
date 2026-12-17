# FactSet.SDK.CreditRatings.Model.RatingsResponse
Response containing an array of ratings for successfully processed identifiers, plus errors for identifiers that could not be processed.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Data** | [**List&lt;Ratings&gt;**](Ratings.md) | Array of Ratings Objects for successfully processed identifiers | [optional] 
**Errors** | [**List&lt;RatingsError&gt;**](RatingsError.md) | Array of errors for identifiers that could not be processed. Empty or omitted when all identifiers succeed. | [optional] 
**Meta** | [**ResponseMeta**](ResponseMeta.md) |  | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

