# RatingsError

Error for one requested identifier. Failed identifiers are listed here instead of in `data`, and do not count toward `meta.pagination`.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**code** | **str** | Machine-readable error code indicating the error category. Common values are requestBodyInvalid, notAuthenticated, notAuthorized, notFound, endpointNotFound, parameterError, quantityLimitsExceeded, genericServerError | 
**title** | **str** | The plain text error message | 
**detail** | **str** | Error details explanation | 
**source** | [**ErrorSource**](ErrorSource.md) |  | 
**id** | **str** | Unique error instance identifier for tracking | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


