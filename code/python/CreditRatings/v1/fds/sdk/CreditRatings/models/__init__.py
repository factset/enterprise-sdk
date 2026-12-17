# flake8: noqa

# import all models into this package
# if you have many models here with many references from one model to another this may
# raise a RecursionError
# to avoid this, import only the models that you directly need like:
# from from fds.sdk.CreditRatings.model.pet import Pet
# or import this package, but before doing it, use:
# import sys
# sys.setrecursionlimit(n)

from fds.sdk.CreditRatings.model.error_object import ErrorObject
from fds.sdk.CreditRatings.model.error_response import ErrorResponse
from fds.sdk.CreditRatings.model.error_source import ErrorSource
from fds.sdk.CreditRatings.model.identifier_response_fields import IdentifierResponseFields
from fds.sdk.CreditRatings.model.ids import Ids
from fds.sdk.CreditRatings.model.issue_rating_item import IssueRatingItem
from fds.sdk.CreditRatings.model.issuer_rating_item import IssuerRatingItem
from fds.sdk.CreditRatings.model.municipal_rating_item import MunicipalRatingItem
from fds.sdk.CreditRatings.model.outlook_item import OutlookItem
from fds.sdk.CreditRatings.model.rating_direction_item import RatingDirectionItem
from fds.sdk.CreditRatings.model.rating_fields import RatingFields
from fds.sdk.CreditRatings.model.rating_fields_enum import RatingFieldsEnum
from fds.sdk.CreditRatings.model.rating_item import RatingItem
from fds.sdk.CreditRatings.model.rating_levels import RatingLevels
from fds.sdk.CreditRatings.model.ratings import Ratings
from fds.sdk.CreditRatings.model.ratings_all_of import RatingsAllOf
from fds.sdk.CreditRatings.model.ratings_error import RatingsError
from fds.sdk.CreditRatings.model.ratings_error_all_of import RatingsErrorAllOf
from fds.sdk.CreditRatings.model.ratings_request import RatingsRequest
from fds.sdk.CreditRatings.model.ratings_request_data import RatingsRequestData
from fds.sdk.CreditRatings.model.ratings_response import RatingsResponse
from fds.sdk.CreditRatings.model.request_meta import RequestMeta
from fds.sdk.CreditRatings.model.request_pagination import RequestPagination
from fds.sdk.CreditRatings.model.response_meta import ResponseMeta
from fds.sdk.CreditRatings.model.response_pagination import ResponsePagination
from fds.sdk.CreditRatings.model.watchlist_item import WatchlistItem
