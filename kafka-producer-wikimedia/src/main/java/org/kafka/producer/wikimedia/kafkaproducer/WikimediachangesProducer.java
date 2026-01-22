package org.kafka.producer.wikimedia.kafkaproducer;

import com.launchdarkly.eventsource.EventHandler;
import com.launchdarkly.eventsource.EventSource;
import org.kafka.producer.wikimedia.WikimediaChangesHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.concurrent.TimeUnit;


@Service
public class WikimediachangesProducer {
    private static final Logger LOGGER = LoggerFactory.getLogger(WikimediachangesProducer.class);

    private KafkaTemplate<String, String> kafkaTemplate;

    public WikimediachangesProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage() throws InterruptedException {
        String topic = "wikimedia_recentchange";
        EventHandler eventHandler = new WikimediaChangesHandler(kafkaTemplate, topic);
        String url = "https://stream.wikimedia.org/v2/stream/recentchange";

        EventSource.Builder builder = new EventSource.Builder(eventHandler, URI.create(url));
        try (EventSource eventSource = builder.build()) { // Auto-close EventSource
            eventSource.start();
            TimeUnit.MINUTES.sleep(1);
        } catch (Exception e) {
            LOGGER.error("Error while streaming Wikimedia events", e);
        }
    }
}
