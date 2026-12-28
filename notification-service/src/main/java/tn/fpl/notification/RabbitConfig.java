package tn.fpl.notification;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.*;
import org.springframework.context.annotation.*;

@Configuration
public class RabbitConfig {
    @Bean Queue teamQueue() { return new Queue("team.created", true); }
    @Bean MessageConverter converter() { return new JacksonJsonMessageConverter(); }
}
