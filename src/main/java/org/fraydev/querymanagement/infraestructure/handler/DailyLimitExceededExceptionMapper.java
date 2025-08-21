package org.fraydev.querymanagement.infraestructure.handler;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class DailyLimitExceededExceptionMapper implements ExceptionMapper<DailyLimitExceededException> {
    @Override
    public Response toResponse(DailyLimitExceededException exception) {
        return Response.status(429)
                .entity(new ErrorResponse("429", exception.getMessage()))
                .type("application/json")
                .build();
    }
}
