package com.example.medicalsuppliesmanagement.util;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class FieldValidationUtils {
    private FieldValidationUtils() {


    }

    public static Set<String> findForbiddenFields(JsonNode requestBody, Set<String> forbiddenFields) {
        Set<String> foundFields = new HashSet<>();

        if (requestBody == null || requestBody.isEmpty()) {
            return foundFields;
        }

        Iterator<String> fieldNames = requestBody.fieldNames();
        while (fieldNames.hasNext()) {
            String fieldName = fieldNames.next();
            if (forbiddenFields.contains(fieldName)) {
                foundFields.add(fieldName);
            }
        }

        return foundFields;

    }
}
