package com.hibernatelearn.tutorial.converter;

import com.hibernatelearn.tutorial.domain.Certification;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class CertificationAttributeConverter implements AttributeConverter<Certification, Integer> {

    @Override
    public Integer convertToDatabaseColumn(Certification attribute) { // Conversion d’une certification en Integer (entier) pour être stocké dans la base de données
        return attribute != null ? attribute.getKey() : null;
    }

    @Override
    public Certification convertToEntityAttribute(Integer dbData) { // Conversion d’un Integer (entier) récupéré depuis la base de données en une certification
        return Stream.of(Certification.values())
                .filter(certif -> certif.getKey().equals(dbData)).findFirst().orElse(null);
    }
}
