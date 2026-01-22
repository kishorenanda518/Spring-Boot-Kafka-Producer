package org.kafka.producer.wikimedia;

import org.kafka.producer.wikimedia.kafkaproducer.WikimediachangesProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootProducerApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootProducerApplication.class,args);
    }

    @Autowired
    private WikimediachangesProducer wikimediachangesProducer;

    @Override
    public void run(String... args) throws Exception {
       wikimediachangesProducer.sendMessage();
    }
}
