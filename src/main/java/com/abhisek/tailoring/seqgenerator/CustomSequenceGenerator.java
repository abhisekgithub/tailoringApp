package com.abhisek.tailoring.seqgenerator;

import org.hibernate.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.service.ServiceRegistry;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;

public class CustomSequenceGenerator implements IdentifierGenerator {

    private String sequenceName;
    private String valuePrefix;
    private String numberFormat;
    private static final AtomicLong counter = new AtomicLong(0);

    @Override
    public void configure(org.hibernate.type.Type type, Properties params, ServiceRegistry serviceRegistry) throws MappingException {
        // Set defaults - will be overridden in generate method if annotation is present
        sequenceName = "hibernate_sequence";
        valuePrefix = "";
        numberFormat = "%d";
    }

    @Override
    public Serializable generate(SharedSessionContractImplementor session, Object object) {
        // Extract annotation values from the object's field
        try {
            Class<?> entityClass = object.getClass();
            Field[] fields = entityClass.getDeclaredFields();
            
            for (Field field : fields) {
                if (field.isAnnotationPresent(CustomSequenceGenerated.class)) {
                    CustomSequenceGenerated annotation = field.getAnnotation(CustomSequenceGenerated.class);
                    sequenceName = annotation.sequenceName();
                    valuePrefix = annotation.prefix();
                    numberFormat = annotation.format();
                    break;
                }
            }
            
            // Also check superclass fields if not found in current class
            if (valuePrefix.isEmpty()) {
                Class<?> superClass = entityClass.getSuperclass();
                while (superClass != null && !superClass.equals(Object.class)) {
                    Field[] superFields = superClass.getDeclaredFields();
                    for (Field field : superFields) {
                        if (field.isAnnotationPresent(CustomSequenceGenerated.class)) {
                            CustomSequenceGenerated annotation = field.getAnnotation(CustomSequenceGenerated.class);
                            sequenceName = annotation.sequenceName();
                            valuePrefix = annotation.prefix();
                            numberFormat = annotation.format();
                            break;
                        }
                    }
                    superClass = superClass.getSuperclass();
                }
            }
        } catch (Exception e) {
            // Use defaults if annotation reading fails
        }
        
        // Generate a simple incrementing sequence value
        Long nextVal = (Long) session
                .createNativeQuery("select nextval('" + sequenceName + "')")
                .getSingleResult();
        // Format the ID with your custom logic (e.g., a prefix)
        return valuePrefix + String.format(numberFormat, nextVal);
    }
}
