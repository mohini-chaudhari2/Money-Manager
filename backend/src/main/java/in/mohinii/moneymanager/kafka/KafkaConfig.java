package in.mohinii.moneymanager.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
@ConditionalOnProperty(name = "app.kafka.enabled", havingValue = "true", matchIfMissing = true)
public class KafkaConfig {

    @Bean
    public NewTopic emailRequestsTopic() {
        return TopicBuilder.name(KafkaTopics.EMAIL_REQUESTS).partitions(3).replicas(1).build();
    }

    @Bean
    public NewTopic excelReportRequestsTopic() {
        return TopicBuilder.name(KafkaTopics.EXCEL_REPORT_REQUESTS).partitions(3).replicas(1).build();
    }

    // retry a failed message 3 times, 2 seconds apart, then skip it
    @Bean
    public DefaultErrorHandler kafkaErrorHandler() {
        return new DefaultErrorHandler(new FixedBackOff(2000L, 3L));
    }
}