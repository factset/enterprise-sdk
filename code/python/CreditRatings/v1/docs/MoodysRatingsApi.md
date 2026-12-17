# fds.sdk.CreditRatings.MoodysRatingsApi

All URIs are relative to *https://api.factset.com/content/credit-ratings/v1*

Method | HTTP request | Description
------------- | ------------- | -------------
[**list_moodys_ratings**](MoodysRatingsApi.md#list_moodys_ratings) | **GET** /moodys-ratings | Get Moody&#39;s ratings for requested entities at specified level(s).
[**list_moodys_ratings_for_list**](MoodysRatingsApi.md#list_moodys_ratings_for_list) | **POST** /moodys-ratings | Get Moody&#39;s ratings for a large list of entity IDs.



# **list_moodys_ratings**
> RatingsResponse list_moodys_ratings(ids, level)

Get Moody's ratings for requested entities at specified level(s).

Retrieve rating information at the specified level for the requested entity or entities.  Successful results are returned in `data`. Identifiers that cannot be processed are returned in the top-level `errors` array, with `source.parameter` set to the position of the identifier in `ids` (for example `ids[1]`). Pagination applies to `data` only.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```python
from fds.sdk.utils.authentication import ConfidentialClient
import fds.sdk.CreditRatings
from fds.sdk.CreditRatings.api import moodys_ratings_api
from fds.sdk.CreditRatings.models import *
from dateutil.parser import parse as dateutil_parser
from pprint import pprint

# See configuration.py for a list of all supported configuration parameters.

# Examples for each supported authentication method are below,
# choose one that satisfies your use case.

# (Preferred) OAuth 2.0: FactSetOAuth2
# See https://github.com/FactSet/enterprise-sdk#oauth-20
# for information on how to create the app-config.json file
#
# The confidential client instance should be reused in production environments.
# See https://github.com/FactSet/enterprise-sdk-utils-python#authentication
# for more information on using the ConfidentialClient class
configuration = fds.sdk.CreditRatings.Configuration(
    fds_oauth_client=ConfidentialClient('/path/to/app-config.json')
)

# Basic authentication: FactSetApiKey
# See https://github.com/FactSet/enterprise-sdk#api-key
# for information how to create an API key
# configuration = fds.sdk.CreditRatings.Configuration(
#     username='USERNAME-SERIAL',
#     password='API-KEY'
# )

# Enter a context with an instance of the API client
with fds.sdk.CreditRatings.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = moodys_ratings_api.MoodysRatingsApi(api_client)

    # NOTE: The following variables are just an example and may contain invalid values. Please, replace these with valid values.
    ids = ["09KR14-E"] # [str] | Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example `AAPL-US`), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at `level=ISSUER` only; for `ISSUE` and `MUNICIPAL` they return an item with `rating` set to `null`. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at `ISSUER` level they return the rating of the security's immediate issuer. <p><strong>IDs limit</strong> = 100 per request.</p> <p>Make note, <strong>GET</strong> Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.</p>
    level = RatingLevels(["ISSUER"]) # RatingLevels | Comma-separated list of rating levels to return (for example `ISSUER,ISSUE`).    * `ISSUER`: Moody's rating of the issuing entity. Accepts any identifier type.   * `ISSUE`: rating of the individual security. Requires a security identifier.   * `MUNICIPAL`: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with `rating` and other rating fields set to `null`. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in `errors`.
    fields = RatingFields([
        RatingFieldsEnum("rating"),
    ]) # RatingFields | A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  (optional)
    start_date = dateutil_parser('Thu Jan 01 00:00:00 UTC 2026').date() # date | The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. (optional)
    end_date = dateutil_parser('Thu Oct 29 00:00:00 UTC 2026').date() # date | The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. (optional)
    pagination_limit = 20 # int | Maximum number of successful ratings in `data` to return per page. Identifiers in `errors` do not count toward this limit. (optional) if omitted the server will use the default value of 20
    pagination_offset = 0 # int | Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in `data` only. (optional) if omitted the server will use the default value of 0

    try:
        # Get Moody's ratings for requested entities at specified level(s).
        # example passing only required values which don't have defaults set
        # and optional values
        api_response = api_instance.list_moodys_ratings(ids, level, fields=fields, start_date=start_date, end_date=end_date, pagination_limit=pagination_limit, pagination_offset=pagination_offset)

        pprint(api_response)

    except fds.sdk.CreditRatings.ApiException as e:
        print("Exception when calling MoodysRatingsApi->list_moodys_ratings: %s\n" % e)
```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ids** | **[str]**| Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; &lt;p&gt;Make note, &lt;strong&gt;GET&lt;/strong&gt; Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.&lt;/p&gt; |
 **level** | **RatingLevels**| Comma-separated list of rating levels to return (for example &#x60;ISSUER,ISSUE&#x60;).    * &#x60;ISSUER&#x60;: Moody&#39;s rating of the issuing entity. Accepts any identifier type.   * &#x60;ISSUE&#x60;: rating of the individual security. Requires a security identifier.   * &#x60;MUNICIPAL&#x60;: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with &#x60;rating&#x60; and other rating fields set to &#x60;null&#x60;. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in &#x60;errors&#x60;. |
 **fields** | **RatingFields**| A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  | [optional]
 **start_date** | **date**| The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. | [optional]
 **end_date** | **date**| The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. | [optional]
 **pagination_limit** | **int**| Maximum number of successful ratings in &#x60;data&#x60; to return per page. Identifiers in &#x60;errors&#x60; do not count toward this limit. | [optional] if omitted the server will use the default value of 20
 **pagination_offset** | **int**| Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in &#x60;data&#x60; only. | [optional] if omitted the server will use the default value of 0

### Return type

[**RatingsResponse**](RatingsResponse.md)

### Authorization

[FactSetApiKey](../README.md#FactSetApiKey), [FactSetOAuth2](../README.md#FactSetOAuth2)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json


### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Successful response containing ratings for the requested entities at the specified level. |  -  |
**400** | Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. |  -  |
**401** | Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. |  -  |
**403** | The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. |  -  |
**404** | The requested endpoint was not found. |  -  |
**406** | Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. |  -  |
**422** | Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  |  -  |
**429** | Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. |  -  |
**500** | Internal Server Error. |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **list_moodys_ratings_for_list**
> RatingsResponse list_moodys_ratings_for_list(ratings_request)

Get Moody's ratings for a large list of entity IDs.

Retrieve rating information at the specified level for a large list of entity IDs.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```python
from fds.sdk.utils.authentication import ConfidentialClient
import fds.sdk.CreditRatings
from fds.sdk.CreditRatings.api import moodys_ratings_api
from fds.sdk.CreditRatings.models import *
from dateutil.parser import parse as dateutil_parser
from pprint import pprint

# See configuration.py for a list of all supported configuration parameters.

# Examples for each supported authentication method are below,
# choose one that satisfies your use case.

# (Preferred) OAuth 2.0: FactSetOAuth2
# See https://github.com/FactSet/enterprise-sdk#oauth-20
# for information on how to create the app-config.json file
#
# The confidential client instance should be reused in production environments.
# See https://github.com/FactSet/enterprise-sdk-utils-python#authentication
# for more information on using the ConfidentialClient class
configuration = fds.sdk.CreditRatings.Configuration(
    fds_oauth_client=ConfidentialClient('/path/to/app-config.json')
)

# Basic authentication: FactSetApiKey
# See https://github.com/FactSet/enterprise-sdk#api-key
# for information how to create an API key
# configuration = fds.sdk.CreditRatings.Configuration(
#     username='USERNAME-SERIAL',
#     password='API-KEY'
# )

# Enter a context with an instance of the API client
with fds.sdk.CreditRatings.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = moodys_ratings_api.MoodysRatingsApi(api_client)

    # NOTE: The following variables are just an example and may contain invalid values. Please, replace these with valid values.
    ratings_request = RatingsRequest(
        data=RatingsRequestData(
            ids=Ids(["912810QM9","917310GE5"]),
            level=RatingLevels(["ISSUER","ISSUE"]),
            fields=RatingFields([
                RatingFieldsEnum("rating"),
            ]),
            start_date=dateutil_parser('Thu Jan 01 00:00:00 UTC 2026').date(),
            end_date=dateutil_parser('Thu Oct 29 00:00:00 UTC 2026').date(),
        ),
        meta=RequestMeta(
            pagination=RequestPagination(
                limit=100,
                offset=0,
            ),
        ),
    ) # RatingsRequest | The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve.

    try:
        # Get Moody's ratings for a large list of entity IDs.
        # example passing only required values which don't have defaults set
        api_response = api_instance.list_moodys_ratings_for_list(ratings_request)

        pprint(api_response)

    except fds.sdk.CreditRatings.ApiException as e:
        print("Exception when calling MoodysRatingsApi->list_moodys_ratings_for_list: %s\n" % e)
```


### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ratings_request** | [**RatingsRequest**](RatingsRequest.md)| The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve. |

### Return type

[**RatingsResponse**](RatingsResponse.md)

### Authorization

[FactSetApiKey](../README.md#FactSetApiKey), [FactSetOAuth2](../README.md#FactSetOAuth2)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json


### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Successful response containing ratings for the large list of entity IDs at the specified level. |  -  |
**400** | Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. |  -  |
**401** | Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. |  -  |
**403** | The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. |  -  |
**404** | The requested endpoint was not found. |  -  |
**406** | Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. |  -  |
**415** | Unsupported Media Type. This error may be returned when the caller sends a resource in a format that is not accepted by the server. This can be fixed by ensuring that Content-Type header is set to the correct value. In this instance, \&quot;application/json\&quot; would be the appropriate value. |  -  |
**422** | Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  |  -  |
**429** | Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. |  -  |
**500** | Internal Server Error. |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

