

# RatingsError

Error for one requested identifier. Failed identifiers are listed here instead of in `data`, and do not count toward `meta.pagination`.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**code** | **String** | Machine-readable error code indicating the error category. Common values are requestBodyInvalid, notAuthenticated, notAuthorized, notFound, endpointNotFound, parameterError, quantityLimitsExceeded, genericServerError | 
**title** | **String** | The plain text error message | 
**id** | **java.util.UUID** | Unique error instance identifier for tracking |  [optional]
**detail** | **String** | Error details explanation | 
**source** | [**ErrorSource**](ErrorSource.md) |  | 


## Implemented Interfaces

* Serializable


