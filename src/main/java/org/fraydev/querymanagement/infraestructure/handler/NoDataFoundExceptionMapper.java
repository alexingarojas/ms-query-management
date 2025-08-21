package org.fraydev.querymanagement.infraestructure.handler;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NoDataFoundExceptionMapper implements ExceptionMapper<NoDataFoundException> {
    @Override
    public Response toResponse(NoDataFoundException exception) {
        ErrorResponse error = new ErrorResponse(
                String.valueOf(Response.Status.NOT_FOUND.getStatusCode()),
                exception.getMessage()
        );
        return Response.status(Response.Status.NOT_FOUND)
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
