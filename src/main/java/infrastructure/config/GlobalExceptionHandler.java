// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.config;

import domain.model.AccountNotFoundException;
import domain.model.ErrorResponse;
import domain.model.InsufficientFundsException;
import domain.model.InvalidAmountException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleAccountNotFoundException(
            AccountNotFoundException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleAccountNotFoundException");
            }

    @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<ErrorResponse> handleInvalidAmountException(
            InvalidAmountException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleInvalidAmountException");
            }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientFundsException(
            InsufficientFundsException ex, WebRequest request) {
              throw new UnsupportedOperationException("TODO(reto): handleInsufficientFundsException");
            }
}