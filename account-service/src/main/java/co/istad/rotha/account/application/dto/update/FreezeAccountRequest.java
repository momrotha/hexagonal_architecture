package co.istad.rotha.account.application.dto.update;

import jakarta.validation.constraints.NotBlank;

public record FreezeAccountRequest(
        @NotBlank
        String remark,
        @NotBlank
        String requestedBy
){
}
