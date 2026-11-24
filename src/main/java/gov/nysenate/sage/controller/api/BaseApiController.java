package gov.nysenate.sage.controller.api;

import gov.nysenate.sage.client.response.base.ApiError;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import static gov.nysenate.sage.model.result.ResultStatus.INTERNAL_ERROR;

@Slf4j
public class BaseApiController {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiError handleException(Exception e) {
        logger.error("Unhandled exception while processing request", e);
        return new ApiError(INTERNAL_ERROR);
    }
}
