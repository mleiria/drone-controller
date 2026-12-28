package pt.mleiria.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String RL_QUEUE = "bot.nxt.telemetry.rl.queue";

    @Bean
    public TopicExchange botExchange() {
        return new TopicExchange(TelemetryPublisher.BOT_EXCHANGE);
    }

    @Bean
    public Queue rlTelemetryQueue() {
        return new Queue(RL_QUEUE, true);
    }

    @Bean
    public Binding rlTelemetryBinding(final Queue rlTelemetryQueue, final TopicExchange botExchange) {
        return BindingBuilder.bind(rlTelemetryQueue)
                .to(botExchange)
                .with(TelemetryPublisher.RL_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
