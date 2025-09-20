package br.com.fiap.rabbitmq.producer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessagaProducer {
    private static final Logger log = LoggerFactory.getLogger(MessagaProducer.class);

    private final RabbitTemplate rabbitTemplate;
    private final String exchangeName;
    private final String routingKey;

    public MessagaProducer(RabbitTemplate rabbitTemplate,
                           @Value("${app.rabbitmq.exchange}")String exchangeName,
                           @Value("${app.rabbitmq.routingKey")String routingKey){
        this.rabbitTemplate =rabbitTemplate;
        this.exchangeName=exchangeName;
        this.routingKey=routingKey;
    }

    public void sendMessage(String message){
        log.info("Enviando mensagem: '{}' para exchange '{}' com rountingkey '{}'", message, exchangeName, routingKey);
    rabbitTemplate.convertAndSend(exchangeName,routingKey,message);
    log.info("Mensagem enviada");
    }
}
