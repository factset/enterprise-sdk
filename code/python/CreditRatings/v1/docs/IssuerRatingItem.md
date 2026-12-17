# IssuerRatingItem

Issuer level rating information. Works with any ID type; security identifiers roll up to the rating of the immediate issuer.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**level** | **str** | The rating level of this item. Use it to select the matching item when multiple levels are requested. | defaults to "ISSUER"
**source** | **str** | The provider of the rating data. | [optional]  if omitted the server will use the default value of "Moody's"
**rating** | **str, none_type** | The assigned rating code. Null when no rating is available. | [optional] 
**rating_date** | **date, none_type** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**rating_direction** | [**RatingDirectionItem**](RatingDirectionItem.md) |  | [optional] 
**outlook** | [**OutlookItem**](OutlookItem.md) |  | [optional] 
**outlook_date** | **date, none_type** | The date the outlook was assigned in YYYY-MM-DD format. | [optional] 
**watch_list** | [**WatchlistItem**](WatchlistItem.md) |  | [optional] 
**watch_list_date** | **date, none_type** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


