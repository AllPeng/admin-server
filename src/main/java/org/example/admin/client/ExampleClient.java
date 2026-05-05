package org.example.admin.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "example", url = "${feign.client.example.url:http://localhost:8081}")
public interface ExampleClient {

    @GetMapping("/api/example/hello")
    Map<String, Object> hello(@RequestParam("name") String name);
}
