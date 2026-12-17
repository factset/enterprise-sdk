# creditratings.IssuerRatingItem

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**level** | **String** | The rating level of this item. Use it to select the matching item when multiple levels are requested. | 
**source** | **String** | The provider of the rating data. | [optional] 
**rating** | **String** | The assigned rating code. Null when no rating is available. | [optional] 
**ratingDate** | **Date** | The date the rating was assigned in YYYY-MM-DD format. | [optional] 
**ratingDirection** | [**RatingDirectionItem**](RatingDirectionItem.md) |  | [optional] 
**outlook** | [**OutlookItem**](OutlookItem.md) |  | [optional] 
**outlookDate** | **Date** | The date the outlook was assigned in YYYY-MM-DD format. | [optional] 
**watchList** | [**WatchlistItem**](WatchlistItem.md) |  | [optional] 
**watchListDate** | **Date** | The date the watch list status was assigned in YYYY-MM-DD format. | [optional] 



## Enum: LevelEnum


* `ISSUER` (value: `"ISSUER"`)





## Enum: SourceEnum


* `Moody&#39;s` (value: `"Moody's"`)




