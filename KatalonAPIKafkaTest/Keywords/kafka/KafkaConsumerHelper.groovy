package kafka

import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.common.serialization.StringDeserializer
import com.kms.katalon.core.annotation.Keyword
import java.time.Duration
import java.util.Properties

class KafkaConsumerHelper {

    @Keyword
    static List<String> consumeMessages(String bootstrapServers, String topic, int maxWaitSeconds) {
        Properties props = new Properties()
        props.put('bootstrap.servers', bootstrapServers)
        props.put('group.id', 'katalon-test-group-' + System.currentTimeMillis())
        props.put('key.deserializer', StringDeserializer.class.getName())
        props.put('value.deserializer', StringDeserializer.class.getName())
        props.put('auto.offset.reset', 'earliest')

        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)
        consumer.subscribe(Collections.singletonList(topic))

        List<String> messages = new ArrayList<>()
        long endTime = System.currentTimeMillis() + (maxWaitSeconds * 1000)

        while (System.currentTimeMillis() < endTime) {
            ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000))
            for (ConsumerRecord<String, String> record : records) {
                messages.add(record.value())
                println('Consumed message: ' + record.value())
            }
            if (!messages.isEmpty()) {
                break
            }
        }

        consumer.close()
        return messages
    }
}
