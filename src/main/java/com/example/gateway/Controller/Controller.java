package com.example.gateway.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/")
    public String home() {
        return """
                <html>
                <body>
                    <h2>API Gateway</h2>
                    <ul>
                        <li><a href="/items">Items Service</a></li>
                        <li><a href="/orders">Orders Service</a></li>
                        <li><a href="/swiggy">Swiggy Service</a></li>
                        <li><a href="/patients">Patient Service</a></li>
                    </ul>
                </body>
                </html>
                """;
    }
}