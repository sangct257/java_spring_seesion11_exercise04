package ra.demo.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.demo.dto.response.ApiResponse;
import ra.demo.dto.response.ErrorResponse;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        log.error("Lỗi hệ thống xảy ra: ",e);
        Map<String, Object> error = new HashMap<>();
        e.getFieldErrors().stream().forEach(ex -> error.put(ex.getField(), ex.getDefaultMessage()));
        return new ResponseEntity<>(new ApiResponse<>(
                false,
                "loi truyen tham so",
                null,
                ErrorResponse.builder()
                        .timestamp(LocalDateTime.now())
                        .error(error)
                        .build(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }
}
