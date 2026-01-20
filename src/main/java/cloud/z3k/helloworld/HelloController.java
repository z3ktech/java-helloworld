package cloud.z3k.helloworld;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.Instant;

@RestController
public class HelloController {

    @GetMapping(value = "/", produces = "text/html")
    public String hello() {
        String timestamp = Instant.now().toString();
        String javaVersion = System.getProperty("java.version");
        String osName = System.getProperty("os.name");

        return """
            <!DOCTYPE html>
            <html>
            <head>
              <title>Hello from Java</title>
              <style>
                body { font-family: system-ui, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; }
                h1 { color: #f89820; }
                .info { background: #f5f5f5; padding: 15px; border-radius: 8px; margin-top: 20px; }
              </style>
            </head>
            <body>
              <h1>Hello from Java!</h1>
              <p>This app is running on z3k.cloud</p>
              <div class="info">
                <p><strong>Timestamp:</strong> %s</p>
                <p><strong>Java Version:</strong> %s</p>
                <p><strong>Platform:</strong> %s</p>
              </div>
            </body>
            </html>
            """.formatted(timestamp, javaVersion, osName);
    }
}
