package org.internetshop.controller;

import jakarta.validation.ConstraintViolationException;

import org.internetshop.dto.ApiError;
import org.internetshop.service.exception.AlreadyExistException;
import org.internetshop.service.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {


    //когда неправильно передана дата в запросе
    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<String> handlerDateTimeParseException(DateTimeParseException e){
        return new ResponseEntity<>( e.getMessage() , HttpStatus.BAD_REQUEST);
    }

//Чтобы контролируемо обрабатывать ошибки и возвращать пользователю информативный ответ.
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handlerNullPointerException(NullPointerException e){
        return new ResponseEntity<>( e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    //для обработки пользовательского исключения NotFoundException в Spring Boot. Он позволяет контролировать, что возвращает сервер, если чего-то не найдено, вместо того чтобы падать с необработанной ошибкой
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handlerNotFoundException(NotFoundException e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(AlreadyExistException.class)
    public ResponseEntity<String> handlerAlreadyExistException(AlreadyExistException e){
        return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
    }


    //чтобы ловить ошибки валидации (например, когда пользователь ввёл недопустимые данные) и возвращать чёткое сообщение фронту, вместо падения с необработанной ошибкой.
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handlerConstraintViolationException(ConstraintViolationException e){
        StringBuilder responseMessage = new StringBuilder();

        e.getConstraintViolations().forEach(
                constraintViolation -> {
                    String currentField = constraintViolation.getPropertyPath().toString();
                    String currentMessage = constraintViolation.getMessage();
                    responseMessage.append("В поле: " + currentField + " : " + currentMessage);
                    responseMessage.append("\n");
                }
        );
        return new ResponseEntity<>(responseMessage.toString(), HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<?> handleUsernameNotFoundException(UsernameNotFoundException e){
        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(Map.of("error","Такой пользователь на зарегистрирован"));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentialsException(BadCredentialsException e){
        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(Map.of("error","Неверный логин или пароль"));
    }


    //Этот обработчик уже делает структурированный JSON-ответ для ошибок типа MethodArgumentTypeMismatchException, когда Spring не может преобразовать параметр запроса в нужный тип.
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiError> handlerMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e){
       ApiError error = ApiError.builder()
               .error("Invalid parameter")
               .message("Failed to convert parameter value")
               .parameter(e.getName())
               .rejectedValue(e.getValue())
               .timestamp(LocalDateTime.now())
               .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
