package edu.poly.hello.hello.model.java5;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class registerModel {

    private String username;
    private String password;
    private String confirmPassword;
}
