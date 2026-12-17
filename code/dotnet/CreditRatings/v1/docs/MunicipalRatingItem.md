# FactSet.SDK.CreditRatings.Model.MunicipalRatingItem
Municipal level rating information. Works with CUSIP, ISIN, or SEDOL. Outlook fields are not available at this level.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Level** | **string** | The rating level of this item. | 
**Source** | **string** | The provider of the rating data. | [optional] 
**Rating** | **string** | The assigned rating code. | [optional] 
**RatingDate** | **DateTime?** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**RatingDirection** | **RatingDirectionItem** |  | [optional] 
**WatchList** | **WatchlistItem** |  | [optional] 
**WatchListDate** | **DateTime?** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

