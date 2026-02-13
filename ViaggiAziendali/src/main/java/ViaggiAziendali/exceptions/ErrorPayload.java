package ViaggiAziendali.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
@Getter
@AllArgsConstructor
public class ErrorPayload {
    private LocalDateTime timestamp;

    private String message;
}
