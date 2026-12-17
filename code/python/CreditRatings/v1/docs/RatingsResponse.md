# RatingsResponse

Response containing an array of ratings for successfully processed identifiers, plus errors for identifiers that could not be processed.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**data** | [**[Ratings]**](Ratings.md) | Array of Ratings Objects for successfully processed identifiers | [optional] 
**errors** | [**[RatingsError]**](RatingsError.md) | Array of errors for identifiers that could not be processed. Empty or omitted when all identifiers succeed. | [optional] 
**meta** | [**ResponseMeta**](ResponseMeta.md) |  | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


