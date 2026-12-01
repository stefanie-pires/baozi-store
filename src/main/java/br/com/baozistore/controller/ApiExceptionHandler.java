package br.com.baozistore.controller;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String,String> conflito() { return Map.of("mensagem", "Operação viola a integridade dos dados. Exclua os pedidos vinculados antes de excluir cliente ou produto."); }
}
