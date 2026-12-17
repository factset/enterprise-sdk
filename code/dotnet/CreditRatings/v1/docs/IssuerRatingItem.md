# FactSet.SDK.CreditRatings.Model.IssuerRatingItem
Issuer level rating information. Works with any ID type; security identifiers roll up to the rating of the immediate issuer.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Level** | **string** | The rating level of this item. Use it to select the matching item when multiple levels are requested. | 
**Source** | **string** | The provider of the rating data. | [optional] 
**Rating** | **string** | The assigned rating code. Null when no rating is available. | [optional] 
**RatingDate** | **DateTime?** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**RatingDirection** | **RatingDirectionItem** |  | [optional] 
**Outlook** | **OutlookItem** |  | [optional] 
**OutlookDate** | **DateTime?** | The date the outlook was assigned in YYYY-MM-DD format. | [optional] 
**WatchList** | **WatchlistItem** |  | [optional] 
**WatchListDate** | **DateTime?** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

