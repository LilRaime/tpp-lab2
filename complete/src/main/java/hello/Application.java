package hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class Application {

    private final CalculatorService calculatorService = new CalculatorService();

    @GetMapping("/")
    public String home() {
        return """
                <html>
                    <body>
                        <h2>Калькулятор</h2>
                        <input type="text" id="expr" placeholder="">
                        <button onclick="calculate()">Обчислити</button>
                        <div id="result" style="margin-top:20px; font-weight: bold;"></div>

                        <script>
                            async function calculate() {
                                const expr = document.getElementById('expr').value;
                                try {
                                    const response = await fetch('/calc?expr=' + encodeURIComponent(expr));
                                    const text = await response.text();
                                    document.getElementById('result').innerText = "Результат: " + text;
                                } catch (err) {
                                    document.getElementById('result').innerText = "Помилка: " + err;
                                }
                            }
                        </script>
                    </body>
                </html>
               """;
    }

    @GetMapping("/calc")
    public String calculate(@RequestParam String expr) {
        try {
            double result = calculatorService.calculate(expr);
            return String.valueOf(result);
        } catch (Exception e) {
            return "Помилка: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
