package com.contoso.socialapp.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Controller
public class OpenApiController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String swaggerUI() {
        return """
                <!DOCTYPE html>
                <html lang="ko">
                <head>
                    <meta charset="utf-8" />
                    <meta name="viewport" content="width=device-width, initial-scale=1" />
                    <title>간단한 소셜 미디어 애플리케이션 API</title>
                    <link rel="stylesheet" href="https://unpkg.com/swagger-ui-dist@5.9.0/swagger-ui.css" />
                </head>
                <body>
                <div id="swagger-ui"></div>
                <script src="https://unpkg.com/swagger-ui-dist@5.9.0/swagger-ui-bundle.js" crossorigin></script>
                <script>
                  window.onload = () => {
                    window.ui = SwaggerUIBundle({
                      url: '/openapi.yaml',
                      dom_id: '#swagger-ui',
                    });
                  };
                </script>
                </body>
                </html>
                """;
    }

    @GetMapping(value = "/openapi.yaml", produces = "application/x-yaml")
    @ResponseBody
    public ResponseEntity<String> getOpenApiYaml() throws IOException {
        ClassPathResource resource = new ClassPathResource("openapi.yaml");
        InputStream inputStream = resource.getInputStream();
        String yaml = StreamUtils.copyToString(inputStream, StandardCharsets.UTF_8);
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf("application/x-yaml"))
                .body(yaml);
    }

    @GetMapping(value = "/openapi.json", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getOpenApiJson() throws IOException {
        ClassPathResource resource = new ClassPathResource("openapi.yaml");
        InputStream inputStream = resource.getInputStream();
        Yaml yaml = new Yaml();
        Map<String, Object> obj = yaml.load(inputStream);
        return ResponseEntity.ok(obj);
    }
}
