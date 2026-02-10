package ru.project.integration.annotation;

import org.springframework.context.annotation.Import;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import ru.project.integration.config.TestKafkaConfig;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static org.springframework.test.annotation.DirtiesContext.ClassMode.AFTER_CLASS;


@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@IT
@Inherited
@EmbeddedKafka(topics = {"request.status.changed", "request.status.changed.dlq"})
@DirtiesContext(classMode = AFTER_CLASS)
@Import(TestKafkaConfig.class)
public @interface ITK {

}
