package ru.project.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import ru.project.dto.fromCommonLib.kafka.request.management.ChangedStatusDto;
import ru.project.dto.fromCommonLib.request.management.ChangeSource;
import ru.project.dto.fromCommonLib.request.management.RequestStatus;
import ru.project.dto.fromCommonLib.request.management.RequestStatusChangedDto;
import ru.project.dto.fromCommonLib.request.management.ServiceCode;
import ru.project.exception.InvalidEnumCodeException;
import ru.project.exception.UnknownEnumCodeException;
import ru.project.model.RequestHistory;
import ru.project.utils.ApiAnswerConstants;

import java.util.List;

import static org.mapstruct.MappingConstants.ComponentModel;

@Mapper(componentModel = ComponentModel.SPRING)
public interface RequestHistoryMapper {

    @Mapping(target = "statusCode", source = "statusCode")
    @Mapping(target = "changeService", source = "changeService")
    @Mapping(target = "changeSource", source = "changeSource")
    RequestHistory toRequestHistory(ChangedStatusDto requestStatusChangedKafkaDto);

    List<RequestStatusChangedDto> toDtoList(List<RequestHistory> requestHistory);

    default RequestStatus mapToRequestStatus(String statusCode) {
        return mapEnum(RequestStatus.class, statusCode, "statusCode");
    }

    default ServiceCode mapToServiceCode(String serviceCode) {
        return mapEnum(ServiceCode.class, serviceCode, "serviceCode");
    }

    default ChangeSource mapToChangeSource(String changeSource) {
        return mapEnum(ChangeSource.class, changeSource, "changeSource");
    }

    default <E extends Enum<E>> E mapEnum(Class<E> enumClass, String fieldValue, String fieldName) {
        if (fieldValue == null || fieldValue.isBlank()) {
            throw new InvalidEnumCodeException(ApiAnswerConstants.MISSING_VALUE + fieldName);
        }

        try {
            return Enum.valueOf(enumClass, fieldValue);
        } catch (IllegalArgumentException e) {
            throw new UnknownEnumCodeException(ApiAnswerConstants.INCORRECT_VALUE + fieldName + " . Значение в сообщении кафки: " + fieldValue);
        }
    }
}
