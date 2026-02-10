package ru.project.dto.fromCommonLib.request.management;

import lombok.Getter;

public enum RequestStatus {

    REQUEST_NEW("Новая"),
    REQUEST_REVIEW("На рассмотрении"),
    REQUEST_WORKER_PROGRESS("В работе"),
    REQUEST_AWAIT_DOC("Ожидание загрузки документов"),
    REQUEST_SECURITY_PROGRESS("На проверке в СБ"),
    REQUEST_ACCEPT("Одобрена"),
    REQUEST_DECLINE("Отказано"),
    REQUEST_CLOSED("Закрыта"),
    REQUEST_SECURITY_START("Направлено на СБ"),
    REQUEST_WORKER_NEW("Новая у сотрудника"),
    REQUEST_SECURITY_FINISH("Принято от СБ"),
    REQUEST_FRAUD_CHECK("Проверка на ФРОД"),
    REQUEST_BLACKLIST_CHECK("Проверка на ЧС"),
    REQUEST_SCORING("Проверка по скоринговой модели"),
    REQUEST_WORKER_PENDING("Принята на ручное рассмотрение");

    @Getter
    private final String value;

    RequestStatus(String value) {
        this.value = value;
    }
}
