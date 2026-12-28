package pt.mleiria.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String RL_QUEUE = "bot.nxt.telemetry.rl.queue";

    public static final String ATTITUDE_QUEUE = "drone.telemetry.attitude.queue";
    public static final String GLOBAL_POSITION_INT_QUEUE = "drone.telemetry.global_position_int.queue";
    public static final String COMMAND_ACK_QUEUE = "drone.telemetry.command_ack.queue";
    public static final String LOCATION_QUEUE = "drone.telemetry.location.queue";

    @Bean
    public TopicExchange botExchange() {
        return new TopicExchange(TelemetryPublisher.BOT_EXCHANGE);
    }

    @Bean
    public Queue rlTelemetryQueue() {
        return new Queue(RL_QUEUE, true);
    }

    @Bean
    public Binding rlTelemetryBinding(
            @Qualifier("rlTelemetryQueue") final Queue rlTelemetryQueue,
            @Qualifier("botExchange") final TopicExchange botExchange) {
        return BindingBuilder.bind(rlTelemetryQueue)
                .to(botExchange)
                .with(TelemetryPublisher.RL_ROUTING_KEY);
    }

    @Bean
    public TopicExchange droneExchange() {
        return new TopicExchange(TelemetryPublisher.DRONE_EXCHANGE);
    }

    @Bean
    public Queue attitudeTelemetryQueue() {
        return new Queue(ATTITUDE_QUEUE, true);
    }

    @Bean
    public Binding attitudeTelemetryBinding(
            @Qualifier("attitudeTelemetryQueue") final Queue attitudeTelemetryQueue,
            @Qualifier("droneExchange") final TopicExchange droneExchange) {
        return BindingBuilder.bind(attitudeTelemetryQueue)
                .to(droneExchange)
                .with(TelemetryPublisher.ATTITUDE_ROUTING_KEY);
    }

    @Bean
    public Queue globalPositionIntTelemetryQueue() {
        return new Queue(GLOBAL_POSITION_INT_QUEUE, true);
    }

    @Bean
    public Binding globalPositionIntTelemetryBinding(
            @Qualifier("globalPositionIntTelemetryQueue") final Queue globalPositionIntTelemetryQueue,
            @Qualifier("droneExchange") final TopicExchange droneExchange) {
        return BindingBuilder.bind(globalPositionIntTelemetryQueue)
                .to(droneExchange)
                .with(TelemetryPublisher.GLOBAL_POSITION_INT_ROUTING_KEY);
    }

    @Bean
    public Queue commandAckTelemetryQueue() {
        return new Queue(COMMAND_ACK_QUEUE, true);
    }

    @Bean
    public Binding commandAckTelemetryBinding(
            @Qualifier("commandAckTelemetryQueue") final Queue commandAckTelemetryQueue,
            @Qualifier("droneExchange") final TopicExchange droneExchange) {
        return BindingBuilder.bind(commandAckTelemetryQueue)
                .to(droneExchange)
                .with(TelemetryPublisher.COMMAND_ACK_ROUTING_KEY);
    }

    @Bean
    public Queue locationTelemetryQueue() {
        return new Queue(LOCATION_QUEUE, true);
    }

    @Bean
    public Binding locationTelemetryBinding(
            @Qualifier("locationTelemetryQueue") final Queue locationTelemetryQueue,
            @Qualifier("droneExchange") final TopicExchange droneExchange) {
        return BindingBuilder.bind(locationTelemetryQueue)
                .to(droneExchange)
                .with(TelemetryPublisher.LOCATION_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
