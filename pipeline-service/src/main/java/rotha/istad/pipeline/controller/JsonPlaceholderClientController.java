package rotha.istad.pipeline.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rotha.istad.pipeline.client.JsonPlaceholderClient;
import rotha.istad.pipeline.client.dto.UserResponse;

import java.util.List;

@RestController
@RequestMapping("/client/jph")
@RequiredArgsConstructor
public class JsonPlaceholderClientController {

    private final JsonPlaceholderClient jsonPlaceholderClient;

    @GetMapping("/users")
    public List<UserResponse> getUsers() {
        return jsonPlaceholderClient.getUsers();
    }
}

//http://localhost:20265/client/jph/users

