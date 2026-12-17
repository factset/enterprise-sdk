# FactSet.SDK.CreditRatings.Model.RatingsError
Error for one requested identifier. Failed identifiers are listed here instead of in `data`, and do not count toward `meta.pagination`.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Code** | **string** | Machine-readable error code indicating the error category. Common values are requestBodyInvalid, notAuthenticated, notAuthorized, notFound, endpointNotFound, parameterError, quantityLimitsExceeded, genericServerError | 
**Title** | **string** | The plain text error message | 
**Id** | **Guid** | Unique error instance identifier for tracking | [optional] 
**Detail** | **string** | Error details explanation | 
**Source** | [**ErrorSource**](ErrorSource.md) |  | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

