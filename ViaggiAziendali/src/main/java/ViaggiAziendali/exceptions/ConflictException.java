package ViaggiAziendali.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
