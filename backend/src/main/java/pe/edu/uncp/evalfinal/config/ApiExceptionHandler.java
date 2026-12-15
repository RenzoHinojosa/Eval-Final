package pe.edu.uncp.evalfinal.config;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {
    public record ApiError(Instant timestamp, int status, String error, String message, Map<String, String> fieldErrors) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
        Map<String, String> fields = new LinkedHashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(fieldError ->
            fields.putIfAbsent(fieldError.getField(), validationMessage(fieldError.getCode(), fieldError.getDefaultMessage()))
        );
        return response(HttpStatus.BAD_REQUEST, "Revisa los campos del formulario.", fields);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiError> handleStatus(ResponseStatusException exception) {
        HttpStatus status = HttpStatus.resolve(exception.getStatusCode().value());
        String label = status == null ? "Error" : status.getReasonPhrase();
        String message = exception.getReason() == null ? label : exception.getReason();
        return response(exception.getStatusCode().value(), label, message, Map.of());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataConflict(DataIntegrityViolationException exception) {
        return response(HttpStatus.CONFLICT, "Ya existe un registro con el mismo código, DNI o correo.", Map.of());
    }

    private String validationMessage(String code, String fallback) {
        if (code == null) return fallback;
        return switch (code) {
            case "NotBlank", "NotNull" -> "Este campo es obligatorio.";
            case "Email" -> "Ingresa un correo electrónico válido.";
            case "Pattern" -> "El DNI debe tener 8 dígitos.";
            case "Size" -> "El valor excede la longitud permitida.";
            default -> fallback;
        };
    }

    private ResponseEntity<ApiError> response(HttpStatus status, String message, Map<String, String> fields) {
        return response(status.value(), status.getReasonPhrase(), message, fields);
    }

    private ResponseEntity<ApiError> response(int status, String label, String message, Map<String, String> fields) {
        ApiError body = new ApiError(Instant.now(), status, label, message, fields);
        return ResponseEntity.status(status).body(body);
    }
}
