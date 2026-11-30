package org.kiptoo.common;

import java.io.Serializable;

public record MarkRecord(String studentId, String unitCode, int mark, long timestamp) implements Serializable {
    private static final long serialVersionUID = 1L;
}