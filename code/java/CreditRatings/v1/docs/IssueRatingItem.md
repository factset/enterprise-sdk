

# IssueRatingItem

Issue (security) level rating information. Works with CUSIP, ISIN, or SEDOL.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**level** | [**LevelEnum**](#LevelEnum) | The rating level of this item. | 
**source** | [**SourceEnum**](#SourceEnum) | The provider of the rating data. |  [optional]
**rating** | **String** | The assigned rating code. |  [optional]
**ratingDate** | **LocalDate** | The date the rating was assigned in YYYY-MM-DD format. |  [optional]
**ratingDirection** | **RatingDirectionItem** |  |  [optional]
**outlook** | **OutlookItem** |  |  [optional]
**outlookDate** | **LocalDate** | The date the outlook was assigned in YYYY-MM-DD format. |  [optional]
**watchList** | **WatchlistItem** |  |  [optional]
**watchListDate** | **LocalDate** | The date the watch list status was assigned in YYYY-MM-DD format. |  [optional]



## Enum: LevelEnum

Name | Value
---- | -----
ISSUE | &quot;ISSUE&quot;



## Enum: SourceEnum

Name | Value
---- | -----
MOODY_S | &quot;Moody&#39;s&quot;


## Implemented Interfaces

* Serializable


