package com.factset.sdk.CreditRatings.api;

import com.factset.sdk.CreditRatings.ApiException;
import com.factset.sdk.CreditRatings.ApiClient;
import com.factset.sdk.CreditRatings.ApiResponse;
import com.factset.sdk.CreditRatings.Configuration;
import com.factset.sdk.CreditRatings.Pair;

import jakarta.ws.rs.core.GenericType;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import com.factset.sdk.CreditRatings.models.ErrorResponse;
import java.time.LocalDate;
import com.factset.sdk.CreditRatings.models.RatingFieldsEnum;
import com.factset.sdk.CreditRatings.models.RatingsRequest;
import com.factset.sdk.CreditRatings.models.RatingsResponse;

@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen")

public class MoodysRatingsApi {
  private ApiClient apiClient;

  public MoodysRatingsApi() {
    this(Configuration.getDefaultApiClient());
  }

  public MoodysRatingsApi(ApiClient apiClient) {
    this.apiClient = apiClient;
  }
  
  private static final Map<Integer, GenericType> listMoodysRatingsResponseTypeMap = new HashMap<Integer, GenericType>();
  static {
    listMoodysRatingsResponseTypeMap.put(200, new GenericType<RatingsResponse>(){});
    listMoodysRatingsResponseTypeMap.put(400, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(401, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(403, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(404, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(406, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(422, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(429, new GenericType<ErrorResponse>(){});
    listMoodysRatingsResponseTypeMap.put(500, new GenericType<ErrorResponse>(){});
  }

  private static final Map<Integer, GenericType> listMoodysRatingsForListResponseTypeMap = new HashMap<Integer, GenericType>();
  static {
    listMoodysRatingsForListResponseTypeMap.put(200, new GenericType<RatingsResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(400, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(401, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(403, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(404, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(406, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(415, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(422, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(429, new GenericType<ErrorResponse>(){});
    listMoodysRatingsForListResponseTypeMap.put(500, new GenericType<ErrorResponse>(){});
  }

  


  /**
   * Get the API client
   *
   * @return API client
   */
  public ApiClient getApiClient() {
    return apiClient;
  }

  /**
   * Set the API client
   *
   * @param apiClient an instance of API client
   */
  public void setApiClient(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  /**
   * Get Moody&#39;s ratings for requested entities at specified level(s).
   * Retrieve rating information at the specified level for the requested entity or entities.  Successful results are returned in &#x60;data&#x60;. Identifiers that cannot be processed are returned in the top-level &#x60;errors&#x60; array, with &#x60;source.parameter&#x60; set to the position of the identifier in &#x60;ids&#x60; (for example &#x60;ids[1]&#x60;). Pagination applies to &#x60;data&#x60; only.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 
   * @param ids Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; &lt;p&gt;Make note, &lt;strong&gt;GET&lt;/strong&gt; Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.&lt;/p&gt; (required)
   * @param level Comma-separated list of rating levels to return (for example &#x60;ISSUER,ISSUE&#x60;).    * &#x60;ISSUER&#x60;: Moody&#39;s rating of the issuing entity. Accepts any identifier type.   * &#x60;ISSUE&#x60;: rating of the individual security. Requires a security identifier.   * &#x60;MUNICIPAL&#x60;: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with &#x60;rating&#x60; and other rating fields set to &#x60;null&#x60;. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in &#x60;errors&#x60;. (required)
   * @param fields A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  (optional)
   * @param startDate The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. (optional)
   * @param endDate The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. (optional)
   * @param paginationLimit Maximum number of successful ratings in &#x60;data&#x60; to return per page. Identifiers in &#x60;errors&#x60; do not count toward this limit. (optional, default to 20)
   * @param paginationOffset Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in &#x60;data&#x60; only. (optional, default to 0)
   * @return RatingsResponse
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table summary="Response Details" border="1">
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Successful response containing ratings for the requested entities at the specified level. </td><td>  -  </td></tr>
       <tr><td> 400 </td><td> Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. </td><td>  -  </td></tr>
       <tr><td> 401 </td><td> Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. </td><td>  -  </td></tr>
       <tr><td> 403 </td><td> The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. </td><td>  -  </td></tr>
       <tr><td> 404 </td><td> The requested endpoint was not found. </td><td>  -  </td></tr>
       <tr><td> 406 </td><td> Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. </td><td>  -  </td></tr>
       <tr><td> 422 </td><td> Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  </td><td>  -  </td></tr>
       <tr><td> 429 </td><td> Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. </td><td>  -  </td></tr>
       <tr><td> 500 </td><td> Internal Server Error. </td><td>  -  </td></tr>
     </table>
   */
  public RatingsResponse listMoodysRatings(java.util.List<String> ids, java.util.Set<String> level, java.util.Set<RatingFieldsEnum> fields, LocalDate startDate, LocalDate endDate, Integer paginationLimit, Integer paginationOffset) throws ApiException {
    return listMoodysRatingsWithHttpInfo(ids, level, fields, startDate, endDate, paginationLimit, paginationOffset).getData();
  }

  /**
   * Get Moody&#39;s ratings for requested entities at specified level(s).
   * Retrieve rating information at the specified level for the requested entity or entities.  Successful results are returned in &#x60;data&#x60;. Identifiers that cannot be processed are returned in the top-level &#x60;errors&#x60; array, with &#x60;source.parameter&#x60; set to the position of the identifier in &#x60;ids&#x60; (for example &#x60;ids[1]&#x60;). Pagination applies to &#x60;data&#x60; only.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 
   * @param ids Comma-separated list of identifiers to retrieve ratings for (maximum 100 per request). Accepted identifier types: FactSet entity IDs (-E), FactSet security IDs (-S), tickers (for example &#x60;AAPL-US&#x60;), CUSIP, SEDOL, and ISIN. Entity identifiers return ratings at &#x60;level&#x3D;ISSUER&#x60; only; for &#x60;ISSUE&#x60; and &#x60;MUNICIPAL&#x60; they return an item with &#x60;rating&#x60; set to &#x60;null&#x60;. Security identifiers (CUSIP, ISIN, SEDOL) are valid for all levels; at &#x60;ISSUER&#x60; level they return the rating of the security&#39;s immediate issuer. &lt;p&gt;&lt;strong&gt;IDs limit&lt;/strong&gt; &#x3D; 100 per request.&lt;/p&gt; &lt;p&gt;Make note, &lt;strong&gt;GET&lt;/strong&gt; Method URL request lines are limited to a total length of 2000 bytes. In cases where your request approaches this size, it’s advised to use the respective “POST” method to avoid URL-length constraints.&lt;/p&gt; (required)
   * @param level Comma-separated list of rating levels to return (for example &#x60;ISSUER,ISSUE&#x60;).    * &#x60;ISSUER&#x60;: Moody&#39;s rating of the issuing entity. Accepts any identifier type.   * &#x60;ISSUE&#x60;: rating of the individual security. Requires a security identifier.   * &#x60;MUNICIPAL&#x60;: rating of a municipal security. Requires a security identifier.    If a level does not apply to an identifier, the item for that level is returned with &#x60;rating&#x60; and other rating fields set to &#x60;null&#x60;. This means the level does not apply to the identifier, not that no rating is available. Level-not-applicable items are not errors and are not listed in &#x60;errors&#x60;. (required)
   * @param fields A specific set of attributes to return in the response. If omitted, all fields are returned.  Available values : rating, ratingDate, ratingDirection, level, source, outlook, outlookDate, watchList, watchListDate  (optional)
   * @param startDate The start date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or after this date are returned. (optional)
   * @param endDate The end date of the requested date range in YYYY-MM-DD format. Ratings with a rating date on or before this date are returned. (optional)
   * @param paginationLimit Maximum number of successful ratings in &#x60;data&#x60; to return per page. Identifiers in &#x60;errors&#x60; do not count toward this limit. (optional, default to 20)
   * @param paginationOffset Specifies the starting point for pagination. This parameter is used to identify the beginning of next set of results. Counts successful ratings in &#x60;data&#x60; only. (optional, default to 0)
   * @return ApiResponse&lt;RatingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table summary="Response Details" border="1">
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Successful response containing ratings for the requested entities at the specified level. </td><td>  -  </td></tr>
       <tr><td> 400 </td><td> Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. </td><td>  -  </td></tr>
       <tr><td> 401 </td><td> Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. </td><td>  -  </td></tr>
       <tr><td> 403 </td><td> The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. </td><td>  -  </td></tr>
       <tr><td> 404 </td><td> The requested endpoint was not found. </td><td>  -  </td></tr>
       <tr><td> 406 </td><td> Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. </td><td>  -  </td></tr>
       <tr><td> 422 </td><td> Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  </td><td>  -  </td></tr>
       <tr><td> 429 </td><td> Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. </td><td>  -  </td></tr>
       <tr><td> 500 </td><td> Internal Server Error. </td><td>  -  </td></tr>
     </table>
   */
  public ApiResponse<RatingsResponse> listMoodysRatingsWithHttpInfo(java.util.List<String> ids, java.util.Set<String> level, java.util.Set<RatingFieldsEnum> fields, LocalDate startDate, LocalDate endDate, Integer paginationLimit, Integer paginationOffset) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'ids' is set
    if (ids == null) {
      throw new ApiException(400, "Missing the required parameter 'ids' when calling listMoodysRatings");
    }
    
    // verify the required parameter 'level' is set
    if (level == null) {
      throw new ApiException(400, "Missing the required parameter 'level' when calling listMoodysRatings");
    }
    
    // create path and map variables
    String localVarPath = "/moodys-ratings";

    // query params
    java.util.List<Pair> localVarQueryParams = new java.util.ArrayList<Pair>();
    java.util.Map<String, String> localVarHeaderParams = new java.util.HashMap<String, String>();
    java.util.Map<String, String> localVarCookieParams = new java.util.HashMap<String, String>();
    java.util.Map<String, Object> localVarFormParams = new java.util.HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "ids", ids));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "level", level));
    localVarQueryParams.addAll(apiClient.parameterToPairs("csv", "fields", fields));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "startDate", startDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "endDate", endDate));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "_paginationLimit", paginationLimit));
    localVarQueryParams.addAll(apiClient.parameterToPairs("", "_paginationOffset", paginationOffset));

    
    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "FactSetApiKey", "FactSetOAuth2", "FactSetOAuth2Client" };


    ApiResponse<
        
        RatingsResponse
      
    > apiResponse = apiClient.invokeAPI("MoodysRatingsApi.listMoodysRatings", localVarPath, "GET", localVarQueryParams, localVarPostBody,
                               localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType,
                               localVarAuthNames, listMoodysRatingsResponseTypeMap, false);

    return apiResponse;

  }
  /**
   * Get Moody&#39;s ratings for a large list of entity IDs.
   * Retrieve rating information at the specified level for a large list of entity IDs.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 
   * @param ratingsRequest The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve. (required)
   * @return RatingsResponse
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table summary="Response Details" border="1">
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Successful response containing ratings for the large list of entity IDs at the specified level. </td><td>  -  </td></tr>
       <tr><td> 400 </td><td> Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. </td><td>  -  </td></tr>
       <tr><td> 401 </td><td> Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. </td><td>  -  </td></tr>
       <tr><td> 403 </td><td> The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. </td><td>  -  </td></tr>
       <tr><td> 404 </td><td> The requested endpoint was not found. </td><td>  -  </td></tr>
       <tr><td> 406 </td><td> Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. </td><td>  -  </td></tr>
       <tr><td> 415 </td><td> Unsupported Media Type. This error may be returned when the caller sends a resource in a format that is not accepted by the server. This can be fixed by ensuring that Content-Type header is set to the correct value. In this instance, \&quot;application/json\&quot; would be the appropriate value. </td><td>  -  </td></tr>
       <tr><td> 422 </td><td> Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  </td><td>  -  </td></tr>
       <tr><td> 429 </td><td> Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. </td><td>  -  </td></tr>
       <tr><td> 500 </td><td> Internal Server Error. </td><td>  -  </td></tr>
     </table>
   */
  public RatingsResponse listMoodysRatingsForList(RatingsRequest ratingsRequest) throws ApiException {
    return listMoodysRatingsForListWithHttpInfo(ratingsRequest).getData();
  }

  /**
   * Get Moody&#39;s ratings for a large list of entity IDs.
   * Retrieve rating information at the specified level for a large list of entity IDs.  **Rating Levels**  - **Issuer Level**: Works with any ID type (tickers, FactSet IDs, SEDOL,   ISIN, CUSIP). When a security identifier is used, ratings roll up to   the rating of the immediate issuer. - **Issue Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. - **Municipal Level**: Works with security identifiers(-S), CUSIP, ISIN and SEDOL. 
   * @param ratingsRequest The Ratings request body, allowing the user to specify a list of IDs and the rating level to retrieve. (required)
   * @return ApiResponse&lt;RatingsResponse&gt;
   * @throws ApiException if fails to make API call
   * @http.response.details
     <table summary="Response Details" border="1">
       <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
       <tr><td> 200 </td><td> Successful response containing ratings for the large list of entity IDs at the specified level. </td><td>  -  </td></tr>
       <tr><td> 400 </td><td> Bad Request. The request is malformed and cannot be parsed. Please review the \&quot;detail\&quot; for more details. </td><td>  -  </td></tr>
       <tr><td> 401 </td><td> Unauthenticated USERNAME-SERIAL. Ensure you are logged in and have successfully generated an API KEY for the IP range you are connecting from. For more help, select the **Report Issue** in the top right corner of this Developer Portal specification card and choose Connectivity 401 or 403 Responses. </td><td>  -  </td></tr>
       <tr><td> 403 </td><td> The USERNAME-SERIAL attempted to request the endpoint is not authorized to access. The request was a legal request, but the server is refusing to respond. Please reach out to FactSet Account Team for assistance with authorization. </td><td>  -  </td></tr>
       <tr><td> 404 </td><td> The requested endpoint was not found. </td><td>  -  </td></tr>
       <tr><td> 406 </td><td> Not Acceptable. The request&#39;s Accept header doesn&#39;t match a supported media type. </td><td>  -  </td></tr>
       <tr><td> 415 </td><td> Unsupported Media Type. This error may be returned when the caller sends a resource in a format that is not accepted by the server. This can be fixed by ensuring that Content-Type header is set to the correct value. In this instance, \&quot;application/json\&quot; would be the appropriate value. </td><td>  -  </td></tr>
       <tr><td> 422 </td><td> Unprocessable Entity. Your request data was syntactically correct but semantically invalid. Check the required parameters and their value constraints.  </td><td>  -  </td></tr>
       <tr><td> 429 </td><td> Too Many Requests. The rate limit of 10 requests per second or 10 concurrent requests per user was exceeded. </td><td>  -  </td></tr>
       <tr><td> 500 </td><td> Internal Server Error. </td><td>  -  </td></tr>
     </table>
   */
  public ApiResponse<RatingsResponse> listMoodysRatingsForListWithHttpInfo(RatingsRequest ratingsRequest) throws ApiException {
    Object localVarPostBody = ratingsRequest;
    
    // verify the required parameter 'ratingsRequest' is set
    if (ratingsRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'ratingsRequest' when calling listMoodysRatingsForList");
    }
    
    // create path and map variables
    String localVarPath = "/moodys-ratings";

    // query params
    java.util.List<Pair> localVarQueryParams = new java.util.ArrayList<Pair>();
    java.util.Map<String, String> localVarHeaderParams = new java.util.HashMap<String, String>();
    java.util.Map<String, String> localVarCookieParams = new java.util.HashMap<String, String>();
    java.util.Map<String, Object> localVarFormParams = new java.util.HashMap<String, Object>();


    
    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "FactSetApiKey", "FactSetOAuth2", "FactSetOAuth2Client" };


    ApiResponse<
        
        RatingsResponse
      
    > apiResponse = apiClient.invokeAPI("MoodysRatingsApi.listMoodysRatingsForList", localVarPath, "POST", localVarQueryParams, localVarPostBody,
                               localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAccept, localVarContentType,
                               localVarAuthNames, listMoodysRatingsForListResponseTypeMap, false);

    return apiResponse;

  }
}
