package com.dydko.models.reflection;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UserRequest extends BaseModel{

    private String name;
    private String email;
}
