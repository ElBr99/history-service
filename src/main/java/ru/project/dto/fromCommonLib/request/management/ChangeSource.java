package ru.project.dto.fromCommonLib.request.management;

import java.util.List;

public enum ChangeSource {
    USER, SYSTEM;

    public static ChangeSource fromRoles(List<String> roles) {
        return roles.contains("SYSTEM_TECH") ? SYSTEM : USER;
    }
}
