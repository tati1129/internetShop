package org.internetshop.service.validation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ValidationErrorDto {

    private String field;// в каком поле произошла ошибка
    private String rejectedValue;//значение которое отфутболено, если оно существует
    private String message;//сообщение, о том что пошло не так
}
