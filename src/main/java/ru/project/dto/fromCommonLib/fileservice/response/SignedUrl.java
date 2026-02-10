package ru.project.dto.fromCommonLib.fileservice.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignedUrl {
    private String signedUrl;
    private Integer expires;
}
