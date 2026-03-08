package com.abhisek.tailoring.seqgenerator;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.IdGeneratorType;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;

@Retention(RetentionPolicy.RUNTIME)
@Target({METHOD, FIELD})
@IdGeneratorType(CustomSequenceGenerator.class)
public @interface CustomSequenceGenerated {
    String sequenceName() default "hibernate_sequence";
    String prefix() default "";
    String format() default "%d";
}

