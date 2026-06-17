package com.fk.reim.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReimMainSubmitDTO {

    @NotBlank(message = "报销单ID不能为空")
    private String id;
}