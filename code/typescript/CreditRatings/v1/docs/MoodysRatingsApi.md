# creditratings.MoodysRatingsApi

All URIs are relative to *https://api.factset.com/content/credit-ratings/v1*

Method | HTTP request | Description
------------- | ------------- | -------------
[**listMoodysRatings**](MoodysRatingsApi.md#listMoodysRatings) | **GET** /moodys-ratings | Get Moody&#39;s ratings for requested entities at specified level(s).
[**listMoodysRatingsForList**](MoodysRatingsApi.md#listMoodysRatingsForList) | **POST** /moodys-ratings | Get Moody&#39;s ratings for a large list of entity IDs.



## listMoodysRatings

> RatingsResponse listMoodysRatings(ids, level, opts)

Get Moody&#39;s ratings for requested entities at specified level(s).

Retrieve rating information at the specified level for the requested entity or entities.  Successful results are returned in &#x60;data&#x60;. Identifiers that cannot be processed are returned in the top-level &#x60;errors&#x60; array, with &#x60;source.parameter&#x60; set to the position of the identifier in &#x60;ids&#x60; (for example &#x60;ids[1]&#x60;). Pagination applies to &#x60;data&#x60; only.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```javascript
const { ApiClient, MoodysRatingsApi } = require('@factset/sdk-creditratings');
const { ConfidentialClient } = require('@factset/sdk-utils');

const apiClient = ApiClient.instance;

// Examples for each supported authentication method are below,
// choose one that satisfies your use case.

// (Preferred) OAuth 2.0: FactSetOAuth2
// See https://github.com/FactSet/enterprise-sdk#oauth-20
// for information on how to create the app-config.json file
//
// The confidential client instance should be reused in production environments.
// See https://github.com/FactSet/enterprise-sdk-utils-typescript#authentication
// for more information on using the ConfidentialClient class
apiClient.factsetOauth2Client = new ConfidentialClient('/path/to/app-config.json');

// Basic authentication: FactSetApiKey
// See https://github.com/FactSet/enterprise-sdk#api-key
// for information how to create an API key
// const FactSetApiKey = apiClient.authentications['FactSetApiKey'];
// FactSetApiKey.username = 'USERNAME-SERIAL';
// FactSetApiKey.password = 'API-KEY';

const apiInstance = new MoodysRatingsApi();
const ids = ["09KR14-E"]; // [String] | Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example `AAPL-US`), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at `level=ISSUER` only; for `ISSUE` and `MUNICIPAL` they return an item with `rating` set to `null`. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at `ISSUER` level they return the rating of the security's immediate issuer. <p><strong>IDs limit</strong> = 100 per request.</p> <p>Make note, <strong>GET</strong> Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.</p>
const level = ["ISSUER"]; // [String] | Comma-separated list of rating levels to return (for example `ISSUER,ISSUE`).    * `ISSUER`: Moody's rating of the issuing entity. Accepts any identifier type.   * `ISSUE`: rating of the individual security. Requires a security identifier.   * `MUNICIPAL`: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with `rating` and other rating fields set to `null`. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in `errors`.
const opts = {
  'fields': [new creditratings.RatingFieldsEnum()], // [RatingFieldsEnum] | A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate 
  'startDate': new Date("2013-10-20"), // Date | The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned.
  'endDate': new Date("2013-10-20"), // Date | The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned.
  'paginationLimit': 20, // Number | Maximum number of successful ratings in `data` to return per page. Identifiers in `errors` do not count toward this limit.
  'paginationOffset': 0 // Number | Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in `data` only.
};

// Call api endpoint
apiInstance.listMoodysRatings(ids, level, opts).then(
  data => {

    console.log('API called successfully. Returned data:');
    console.log(data);
  },
  error => {
    console.error(error);
  },
);

```


### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ids** | [**[String]**](String.md)| Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; &lt;p&gt;Make note, &lt;strong&gt;GET&lt;/strong&gt; Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.&lt;/p&gt; | 
 **level** | [**[String]**](String.md)| Comma-separated list of rating levels to return (for example &#x60;ISSUER,ISSUE&#x60;).    * &#x60;ISSUER&#x60;: Moody&#39;s rating of the issuing entity. Accepts any identifier type.   * &#x60;ISSUE&#x60;: rating of the individual security. Requires a security identifier.   * &#x60;MUNICIPAL&#x60;: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with &#x60;rating&#x60; and other rating fields set to &#x60;null&#x60;. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in &#x60;errors&#x60;. | 
 **fields** | [**[RatingFieldsEnum]**](RatingFieldsEnum.md)| A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  | [optional] 
 **startDate** | **Date**| The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. | [optional] 
 **endDate** | **Date**| The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. | [optional] 
 **paginationLimit** | **Number**| Maximum number of successful ratings in &#x60;data&#x60; to return per page. Identifiers in &#x60;errors&#x60; do not count toward this limit. | [optional] [default to 20]
 **paginationOffset** | **Number**| Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in &#x60;data&#x60; only. | [optional] [default to 0]

### Return type

[**RatingsResponse**](RatingsResponse.md)

### Authorization

[FactSetApiKey](../README.md#FactSetApiKey), [FactSetOAuth2](../README.md#FactSetOAuth2)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


## listMoodysRatingsForList

> RatingsResponse listMoodysRatingsForList(ratingsRequest)

Get Moody&#39;s ratings for a large list of entity IDs.

Retrieve rating information at the specified level for a large list of entity IDs.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```javascript
const { ApiClient, MoodysRatingsApi } = require('@factset/sdk-creditratings');
const { ConfidentialClient } = require('@factset/sdk-utils');

const apiClient = ApiClient.instance;

// Examples for each supported authentication method are below,
// choose one that satisfies your use case.

// (Preferred) OAuth 2.0: FactSetOAuth2
// See https://github.com/FactSet/enterprise-sdk#oauth-20
// for information on how to create the app-config.json file
//
// The confidential client instance should be reused in production environments.
// See https://github.com/FactSet/enterprise-sdk-utils-typescript#authentication
// for more information on using the ConfidentialClient class
apiClient.factsetOauth2Client = new ConfidentialClient('/path/to/app-config.json');

// Basic authentication: FactSetApiKey
// See https://github.com/FactSet/enterprise-sdk#api-key
// for information how to create an API key
// const FactSetApiKey = apiClient.authentications['FactSetApiKey'];
// FactSetApiKey.username = 'USERNAME-SERIAL';
// FactSetApiKey.password = 'API-KEY';

const apiInstance = new MoodysRatingsApi();
const ratingsRequest = new creditratings.RatingsRequest(); // RatingsRequest | The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve.

// Call api endpoint
apiInstance.listMoodysRatingsForList(ratingsRequest).then(
  data => {

    console.log('API called successfully. Returned data:');
    console.log(data);
  },
  error => {
    console.error(error);
  },
);

```


### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ratingsRequest** | [**RatingsRequest**](RatingsRequest.md)| The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve. | 

### Return type

[**RatingsResponse**](RatingsResponse.md)

### Authorization

[FactSetApiKey](../README.md#FactSetApiKey), [FactSetOAuth2](../README.md#FactSetOAuth2)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

