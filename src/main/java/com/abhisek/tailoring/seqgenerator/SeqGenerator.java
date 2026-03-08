package com.abhisek.tailoring.seqgenerator;

import org.hibernate.HibernateException;
import org.hibernate.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.Configurable;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.type.Type;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class SeqGenerator implements IdentifierGenerator, Configurable {

    private String prefix;
    private String sequenceName;

    @Override
    public void configure(Type type, Properties params, ServiceRegistry serviceRegistry) throws MappingException {
        prefix = params.getProperty("prefix");
        sequenceName = params.getProperty("sequence_name");
    }

    @Override
    public Serializable generate(SharedSessionContractImplementor session, Object object) throws HibernateException {
        try {
            Connection connection = session.getJdbcConnectionAccess().obtainConnection();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("select nextval ('" + sequenceName + "')");
            if (rs.next()) {
                long id = rs.getLong(1);
                return prefix + "-" + String.format("%06d",id);
            }
        } catch (SQLException e) {
            throw new HibernateException("Unable to generate sequence", e);
        }
        return null;
    }
}