# FactSet.SDK.CreditRatings.Api.MoodysRatingsApi

All URIs are relative to *https://api.factset.com/content/credit-ratings/v1*

Method | HTTP request | Description
------------- | ------------- | -------------
[**ListMoodysRatings**](MoodysRatingsApi.md#listmoodysratings) | **GET** /moodys-ratings | Get Moody&#39;s ratings for requested entities at specified level(s).
[**ListMoodysRatingsForList**](MoodysRatingsApi.md#listmoodysratingsforlist) | **POST** /moodys-ratings | Get Moody&#39;s ratings for a large list of entity IDs.



<a name="listmoodysratings"></a>
# **ListMoodysRatings**
> RatingsResponse ListMoodysRatings (List<string> ids, List<string> level, List<RatingFieldsEnum> fields = null, DateTime? startDate = null, DateTime? endDate = null, int? paginationLimit = null, int? paginationOffset = null)

Get Moody's ratings for requested entities at specified level(s).

Retrieve rating information at the specified level for the requested entity or entities.  Successful results are returned in `data`. Identifiers that cannot be processed are returned in the top-level `errors` array, with `source.parameter` set to the position of the identifier in `ids` (for example `ids[1]`). Pagination applies to `data` only.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```csharp
using System;
using System.Threading.Tasks;
using FactSet.SDK.Utils.Authentication;
using FactSet.SDK.CreditRatings.Api;
using FactSet.SDK.CreditRatings.Client;
using FactSet.SDK.CreditRatings.Model;

namespace Example
{
    public class ListMoodysRatingsExample
    {
        public static async Task Main()
        {
            var config = new FactSet.SDK.CreditRatings.Client.Configuration();

            // Examples for each supported authentication method are below,
            // choose one that satisfies your use case.

            /* (Preferred) OAuth 2.0: FactSetOAuth2 */
            // See https://github.com/FactSet/enterprise-sdk#oauth-20
            // for information on how to create the app-config.json file
            //
            // The confidential client instance should be reused in production environments.
            // See https://github.com/FactSet/enterprise-sdk-utils-dotnet#authentication
            // for more information on using the ConfidentialClient class
            ConfidentialClient confidentialClient = await ConfidentialClient.CreateAsync("/path/to/app-config.json");
            config.OAuth2Client = confidentialClient;

            /* Basic authentication: FactSetApiKey */
            // See https://github.com/FactSet/enterprise-sdk#api-key
            // for information how to create an API key
            // config.Username = "USERNAME-SERIAL";
            // config.Password = "API-KEY";

            var apiInstance = new MoodysRatingsApi(config);

            var ids = new List<string>(); // List<string> | Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example `AAPL-US`), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at `level=ISSUER` only; for `ISSUE` and `MUNICIPAL` they return an item with `rating` set to `null`. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at `ISSUER` level they return the rating of the security's immediate issuer. <p><strong>IDs limit</strong> = 100 per request.</p> <p>Make note, <strong>GET</strong> Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.</p>
            var level = new List<string>(); // List<string> | Comma-separated list of rating levels to return (for example `ISSUER,ISSUE`).    * `ISSUER`: Moody's rating of the issuing entity. Accepts any identifier type.   * `ISSUE`: rating of the individual security. Requires a security identifier.   * `MUNICIPAL`: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with `rating` and other rating fields set to `null`. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in `errors`.
            var fields = new List<RatingFieldsEnum>(); // List<RatingFieldsEnum> | A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  (optional) 
            var startDate = DateTime.Parse("2013-10-20");  // DateTime? | The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. (optional) 
            var endDate = DateTime.Parse("2013-10-20");  // DateTime? | The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. (optional) 
            var paginationLimit = 20;  // int? | Maximum number of successful ratings in `data` to return per page. Identifiers in `errors` do not count toward this limit. (optional)  (default to 20)
            var paginationOffset = 0;  // int? | Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in `data` only. (optional)  (default to 0)

            try
            {
                // Get Moody's ratings for requested entities at specified level(s).
                RatingsResponse result = apiInstance.ListMoodysRatings(ids, level, fields, startDate, endDate, paginationLimit, paginationOffset);
                Console.WriteLine(result.ToJson());
            }
            catch (ApiException  e)
            {
                Console.WriteLine("Exception when calling MoodysRatingsApi.ListMoodysRatings: " + e.Message );
                Console.WriteLine("Status Code: "+ e.ErrorCode);
                Console.WriteLine(e.StackTrace);
            }
        }
    }
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ids** | [**List&lt;string&gt;**](string.md)| Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; &lt;p&gt;Make note, &lt;strong&gt;GET&lt;/strong&gt; Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.&lt;/p&gt; | 
 **level** | [**List&lt;string&gt;**](string.md)| Comma-separated list of rating levels to return (for example &#x60;ISSUER,ISSUE&#x60;).    * &#x60;ISSUER&#x60;: Moody&#39;s rating of the issuing entity. Accepts any identifier type.   * &#x60;ISSUE&#x60;: rating of the individual security. Requires a security identifier.   * &#x60;MUNICIPAL&#x60;: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with &#x60;rating&#x60; and other rating fields set to &#x60;null&#x60;. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in &#x60;errors&#x60;. | 
 **fields** | [**List&lt;RatingFieldsEnum&gt;**](RatingFieldsEnum.md)| A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  | [optional] 
 **startDate** | **DateTime?**| The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. | [optional] 
 **endDate** | **DateTime?**| The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. | [optional] 
 **paginationLimit** | **int?**| Maximum number of successful ratings in &#x60;data&#x60; to return per page. Identifiers in &#x60;errors&#x60; do not count toward this limit. | [optional] [default to 20]
 **paginationOffset** | **int?**| Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in &#x60;data&#x60; only. | [optional] [default to 0]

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
| **200** | Successful response containing ratings for the requested entities at the specified level. |  -  |
| **400** | Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. |  -  |
| **401** | Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. |  -  |
| **403** | The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. |  -  |
| **404** | The requested endpoint was not found. |  -  |
| **406** | Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. |  -  |
| **422** | Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  |  -  |
| **429** | Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. |  -  |
| **500** | Internal Server Error. |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)


<a name="listmoodysratingsforlist"></a>
# **ListMoodysRatingsForList**
> RatingsResponse ListMoodysRatingsForList (RatingsRequest ratingsRequest)

Get Moody's ratings for a large list of entity IDs.

Retrieve rating information at the specified level for a large list of entity IDs.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 

### Example

> [!IMPORTANT]
> The parameter variables defined below are just examples and may potentially contain non valid values. Please replace them with valid values.

#### Example Code

```csharp
using System;
using System.Threading.Tasks;
using FactSet.SDK.Utils.Authentication;
using FactSet.SDK.CreditRatings.Api;
using FactSet.SDK.CreditRatings.Client;
using FactSet.SDK.CreditRatings.Model;

namespace Example
{
    public class ListMoodysRatingsForListExample
    {
        public static async Task Main()
        {
            var config = new FactSet.SDK.CreditRatings.Client.Configuration();

            // Examples for each supported authentication method are below,
            // choose one that satisfies your use case.

            /* (Preferred) OAuth 2.0: FactSetOAuth2 */
            // See https://github.com/FactSet/enterprise-sdk#oauth-20
            // for information on how to create the app-config.json file
            //
            // The confidential client instance should be reused in production environments.
            // See https://github.com/FactSet/enterprise-sdk-utils-dotnet#authentication
            // for more information on using the ConfidentialClient class
            ConfidentialClient confidentialClient = await ConfidentialClient.CreateAsync("/path/to/app-config.json");
            config.OAuth2Client = confidentialClient;

            /* Basic authentication: FactSetApiKey */
            // See https://github.com/FactSet/enterprise-sdk#api-key
            // for information how to create an API key
            // config.Username = "USERNAME-SERIAL";
            // config.Password = "API-KEY";

            var apiInstance = new MoodysRatingsApi(config);

            var ratingsRequest = new RatingsRequest(); // RatingsRequest | The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve.

            try
            {
                // Get Moody's ratings for a large list of entity IDs.
                RatingsResponse result = apiInstance.ListMoodysRatingsForList(ratingsRequest);
                Console.WriteLine(result.ToJson());
            }
            catch (ApiException  e)
            {
                Console.WriteLine("Exception when calling MoodysRatingsApi.ListMoodysRatingsForList: " + e.Message );
                Console.WriteLine("Status Code: "+ e.ErrorCode);
                Console.WriteLine(e.StackTrace);
            }
        }
    }
}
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


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful response containing ratings for the large list of entity IDs at the specified level. |  -  |
| **400** | Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. |  -  |
| **401** | Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. |  -  |
| **403** | The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. |  -  |
| **404** | The requested endpoint was not found. |  -  |
| **406** | Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. |  -  |
| **415** | Unsupported Media Type. This error may be returned when the caller sends a resource in a format that is not accepted by the server. This can be fixed by ensuring that Content-Type header is set to the correct value. In this instance, \&quot;application/json\&quot; would be the appropriate value. |  -  |
| **422** | Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  |  -  |
| **429** | Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. |  -  |
| **500** | Internal Server Error. |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)


