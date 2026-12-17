# FactSet.SDK.CreditRatings.Model.RatingItem
Rating information for one level. The `level` property identifies which of the three level schemas applies.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Level** | **string** | The rating level of this item. | 
**Source** | **string** | The provider of the rating data. | [optional] 
**Rating** | **string** | The assigned rating code. | [optional] 
**RatingDate** | **DateTime?** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**RatingDirection** | **RatingDirectionItem** |  | [optional] 
**Outlook** | **OutlookItem** |  | [optional] 
**OutlookDate** | **DateTime?** | The date the outlook was assigned in YYYY-MM-DD format. | [optional] 
**WatchList** | **WatchlistItem** |  | [optional] 
**WatchListDate** | **DateTime?** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

