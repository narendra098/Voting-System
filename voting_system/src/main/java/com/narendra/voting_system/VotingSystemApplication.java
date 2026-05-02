package com.narendra.voting_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;


@SpringBootApplication
@EnableKafka
public class VotingSystemApplication {


	public static void main(String[] args) {
		SpringApplication.run(VotingSystemApplication.class, args);
	}

    // docker container for kafka:
    // docker run -d --name kafka -p 9092:9092 -p 9093:9093 -e "KAFKA_KRAFT_MODE=true" -e "KAFKA_LISTENERS=PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093" -e "KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092" -e "KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER" -e "KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093" -e "KAFKA_PROCESS_ROLES=broker,controller" -e "KAFKA_NODE_ID=1" -e "KAFKA_AUTO_CREATE_TOPICS_ENABLE=true" -e "KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1" -e "KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR=1" -e "KAFKA_TRANSACTION_STATE_LOG_MIN_ISR=1"  apache/kafka:4.0.1-rc1
    // docker container for redis:
    // docker run --name redis -p 6379:6379 redis
    /*
    check kafka topic messages:
     /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic test --from-beginning --property print.key=true --property key.separator=" : "

     Delete all kafka topic events:
     1) open docker kafka bash and execute:
     /opt/kafka/bin/kafka-configs.sh --bootstrap-server localhost:9092 --entity-type topics --entity-name test --alter --add-config retention.ms=1000
     2) reset back the retention time:
     /opt/kafka/bin/kafka-configs.sh --bootstrap-server localhost:9092 --entity-type topics --entity-name test --alter --add-config retention.ms=604800000

     Delete all redis keys:
     1) docker start redis
     2) docker exec -it redis bash
     3) redis-cli
     4) flushall
     */

}
