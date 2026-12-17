

# ErrorObject

Error object containing status code, error message, and detailed explanation

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**code** | **String** | Machine-readable error code indicating the error category. Common values are requestBodyInvalid, notAuthenticated, notAuthorized, notFound, endpointNotFound, parameterError, quantityLimitsExceeded, genericServerError | 
**title** | **String** | The plain text error message | 
**id** | **java.util.UUID** | Unique error instance identifier for tracking |  [optional]
**detail** | **String** | Error details explanation | 


## Implemented Interfaces

* Serializable


