package ru.project.dto.fromCommonLib.request.management;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import ru.project.dto.fromCommonLib.utils.ErrorMessages;

@Builder
@Data
public class RequestStatusChangedDto {

    @NotNull(message = ErrorMessages.MISSING_PARAMETER_ERROR + "statusCode")
    private RequestStatus statusCode;

    @NotBlank(message = ErrorMessages.MISSING_PARAMETER_ERROR + "statusName")
    private String statusName;

    @NotNull(message = ErrorMessages.MISSING_PARAMETER_ERROR + "changeSource")
    private ChangeSource changeSource;

    @NotBlank(message = ErrorMessages.MISSING_PARAMETER_ERROR + "changeService")
    private String changeService;

    @NotBlank(message = ErrorMessages.MISSING_PARAMETER_ERROR + "changeDatetime")
    private String changeDatetime;
}
