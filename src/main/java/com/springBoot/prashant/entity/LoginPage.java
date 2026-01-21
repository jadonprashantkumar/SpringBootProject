package com.springBoot.prashant.entity;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString
@NoArgsConstructor
@Builder
public class LoginPage {

    // annotation  for backend validation
    @NotBlank(message = "Username should not be blank")
    @Size(min = 3,max = 12,message = "username should be min 3 and max 12 characters ")
    private String userName;

    @Pattern(regexp = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$" , message = " invalid Email address")
    private String emailId;

    @AssertTrue(message = "Policy must be agreed ")
    private boolean agreed;
}
