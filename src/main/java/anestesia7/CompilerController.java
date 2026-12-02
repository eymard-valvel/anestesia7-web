package anestesia7;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CompilerController {

    private final InterpreterService interpreterService;

    public CompilerController(InterpreterService interpreterService) {
        this.interpreterService = interpreterService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "OK", "language", "Anestesia7");
    }

    @PostMapping("/execute")
    public ExecutionResponse execute(@RequestBody ExecutionRequest request) {
        if (request == null || request.code() == null || request.code().isBlank()) {
            return new ExecutionResponse(
                    false,
                    "",
                    "",
                    List.of(new ErrorDetail("Entrada Vacía", 1, 0, "El editor está vacío. Escribe instrucciones en Anestesia7.")),
                    null);
        }
        return interpreterService.ejecutar(request.code());
    }
}