# ResponsePagination

Pagination object for the API response.

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** | Total number of successful records in &#x60;data&#x60; for a particular query. Records in &#x60;errors&#x60; are not counted. | [optional] 
**is_estimated_total** | **bool** | Boolean value that represents whether the total count of records returned is exact or an estimate. This is defaulted to False as the API should always return the exact count. | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


