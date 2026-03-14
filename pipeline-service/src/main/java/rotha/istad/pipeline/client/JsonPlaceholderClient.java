package rotha.istad.pipeline.client;


import org.apache.coyote.Response;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import rotha.istad.pipeline.client.dto.UserResponse;

import java.util.List;

@HttpExchange
public interface JsonPlaceholderClient {

    @GetExchange("/users")
    List<UserResponse> getUsers();
}
