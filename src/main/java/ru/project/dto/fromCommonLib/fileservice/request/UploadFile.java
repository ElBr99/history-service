package ru.project.dto.fromCommonLib.fileservice.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadFile {
    @Builder.Default
    private String bucketName = "contract";
    private UUID requestId;
    private UUID userId;
    private String doctype;
}
