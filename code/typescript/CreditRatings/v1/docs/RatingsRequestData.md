# creditratings.RatingsRequestData

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ids** | **[String]** | Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; | 
**level** | **[String]** | One or more rating levels to retrieve. Multiple levels can be selected at once. | 
**fields** | [**[RatingFieldsEnum]**](RatingFieldsEnum.md) | A specific set of attributes to return in the response. If omitted, all fields are returned.  | [optional] 
**startDate** | **Date** | The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. | [optional] 
**endDate** | **Date** | The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. | [optional] 



## Enum: [LevelEnum]


* `ISSUER` (value: `"ISSUER"`)

* `ISSUE` (value: `"ISSUE"`)

* `MUNICIPAL` (value: `"MUNICIPAL"`)




