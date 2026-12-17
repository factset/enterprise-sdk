# MunicipalRatingItem

Municipal level rating information. Works with CUSIP, ISIN, or SEDOL. Outlook fields are not available at this level.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**level** | **str** | The rating level of this item. | defaults to "MUNICIPAL"
**source** | **str** | The provider of the rating data. | [optional]  if omitted the server will use the default value of "Moody's"
**rating** | **str, none_type** | The assigned rating code. | [optional] 
**rating_date** | **date, none_type** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**rating_direction** | [**RatingDirectionItem**](RatingDirectionItem.md) |  | [optional] 
**watch_list** | [**WatchlistItem**](WatchlistItem.md) |  | [optional] 
**watch_list_date** | **date, none_type** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


