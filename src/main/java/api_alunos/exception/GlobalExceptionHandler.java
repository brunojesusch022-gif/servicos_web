package api_alunos.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AlunoNaoEncontradoException.class)
    public ResponseEntity<?> alunoNaoEncontrado(
            AlunoNaoEncontradoException e) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        Map.of(
                                "status", 404,
                                "erro", e.getMessage()));

    }
    
    @ExceptionHandler(TurmaNaoEncontradaException.class)
    public ResponseEntity<?> turmaNaoEncontrada(TurmaNaoEncontradaException e) {

        return ResponseEntity.status(404)
                .body(Map.of(
                        "status", 404,
                        "erro", e.getMessage()));
    }

}