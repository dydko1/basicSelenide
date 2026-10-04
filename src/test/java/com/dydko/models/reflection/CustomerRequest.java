package com.dydko.models.reflection;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CustomerRequest extends BaseModel {
    private String firstName;
    private String lastName;
}
