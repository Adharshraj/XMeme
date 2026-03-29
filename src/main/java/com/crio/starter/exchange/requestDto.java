package com.crio.starter.exchange;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class requestDto {
    @NotBlank(message = "Name required")
    @NonNull
    private String name;

    @NotBlank(message = "URL required")
    @NonNull
    private String url;

    @NotBlank(message = "Caption required")
    @NonNull
    private String caption;
}
