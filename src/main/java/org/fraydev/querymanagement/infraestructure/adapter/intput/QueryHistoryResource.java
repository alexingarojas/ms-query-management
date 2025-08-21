package org.fraydev.querymanagement.infraestructure.adapter.intput;


import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.fraydev.querymanagement.application.dto.QueryHistoryDto;
import org.fraydev.querymanagement.domain.port.in.ExchangeRateInquiryUseCase;
import org.fraydev.querymanagement.infraestructure.handler.ErrorResponse;

import java.util.List;

@Path("/query-history")
public class QueryHistoryResource {

    @Inject
    ExchangeRateInquiryUseCase exchangeRateInquiryUseCase;

//    /**
//     * Guarda una consulta de tipo Exchange Rate.
//     * @param requestDto Datos de la consulta a guardar.
//     * @return Respuesta con los datos guardados.
//     */
//    @POST
//    @Path("/save-exchange-rate-inquiry")
//    @Consumes(MediaType.APPLICATION_JSON)
//    public Response saveExchangeRateInquiry(@Valid QueryHistoryDto requestDto) {
//        QueryHistoryDto responseDto = exchangeRateInquiryUseCase.saveExchangeRateInquiry(requestDto);
//        return Response.ok(responseDto).build();
//    }

    /**
     * Consulta el tipo de cambio usando el DNI.
     * @param dni Documento de identidad del usuario.
     * @return Respuesta con la información de la consulta.
     */
    @Operation(
            summary = "Consulta el tipo de cambio usando el DNI",
            description = "Devuelve la información de la consulta de tipo de cambio para el usuario identificado por su DNI."
    )
    @APIResponse(
            responseCode = "200",
            description = "Consulta realizada exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = QueryHistoryDto.class)
            )
    )
    @APIResponse(
            responseCode = "404",
            description = "No se encontró información para el DNI proporcionado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @APIResponse(
            responseCode = "429",
            description = "El cliente ha superado el límite de 10 consultas por día",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GET
    @Path("/inquire-exchange-rate/{dni}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response inquireExchangeRate(@PathParam("dni") String dni) {
        QueryHistoryDto responseDto = exchangeRateInquiryUseCase.inquireExchangeRate(dni);
        return Response.ok(responseDto).build();
    }

    /**
     * Obtiene el historial de consultas por DNI.
     * @param dni Documento de identidad del usuario.
     * @return Lista de consultas realizadas por el usuario.
     */
    @Operation(
            summary = "Obtiene el historial de consultas por DNI",
            description = "Devuelve una lista de consultas realizadas por el usuario identificado por su DNI."
    )
    @APIResponse(
            responseCode = "200",
            description = "Historial de consultas obtenido exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            type = SchemaType.ARRAY,
                            implementation = QueryHistoryDto.class
                    )
            )
    )
    @APIResponse(
            responseCode = "404",
            description = "No se encontró historial de consultas para el DNI proporcionado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GET
    @Path("/get-query-history-by-dni/{dni}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getQueryHistoryByDni(@PathParam("dni") String dni) {
        List<QueryHistoryDto> responseDtoList = exchangeRateInquiryUseCase.getQueryHistoryByDni(dni);
        return Response.ok(responseDtoList).build();
    }

}
