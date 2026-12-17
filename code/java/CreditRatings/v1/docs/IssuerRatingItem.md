

# IssuerRatingItem

Issuer level rating information. Works with any ID type; security identifiers roll up to the rating of the immediate issuer.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**level** | [**LevelEnum**](#LevelEnum) | The rating level of this item. Use it to select the matching item when multiple levels are requested. | 
**source** | [**SourceEnum**](#SourceEnum) | The provider of the rating data. |  [optional]
**rating** | **String** | The assigned rating code. Null when no rating is available. |  [optional]
**ratingDate** | **LocalDate** | The date the rating was assigned in YYYY-MM-DD format. |  [optional]
**ratingDirection** | **RatingDirectionItem** |  |  [optional]
**outlook** | **OutlookItem** |  |  [optional]
**outlookDate** | **LocalDate** | The date the outlook was assigned in YYYY-MM-DD format. |  [optional]
**watchList** | **WatchlistItem** |  |  [optional]
**watchListDate** | **LocalDate** | The date the watch list status was assigned in YYYY-MM-DD format. |  [optional]



## Enum: LevelEnum

Name | Value
---- | -----
ISSUER | &quot;ISSUER&quot;



## Enum: SourceEnum

Name | Value
---- | -----
MOODY_S | &quot;Moody&#39;s&quot;


## Implemented Interfaces

* Serializable


