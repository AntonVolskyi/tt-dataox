package org.tt.dataox.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class ClientUpdateRequest {
    @NotNull
    private Long id;

    @Email
    private String email;

    @Size(min = 3, max = 50)
    private String name;

    @Size(min = 1, max = 100)
    private String address;
}
