# RatingsRequestData

Request payload containing the list of entity identifiers and optional filter parameters

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ids** | [**Ids**](Ids.md) |  | 
**level** | [**RatingLevels**](RatingLevels.md) |  | 
**fields** | [**RatingFields**](RatingFields.md) |  | [optional] 
**start_date** | **date** | The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. | [optional] 
**end_date** | **date** | The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


