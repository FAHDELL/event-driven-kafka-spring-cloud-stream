package fahd.net.kafka_spring_cloud_stream.events;

import java.util.Date;

//producer
public record PageEvent(String name, String user , Date date , long duration) {
}
