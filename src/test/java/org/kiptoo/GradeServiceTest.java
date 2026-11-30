package org.kiptoo;

import org.junit.jupiter.api.Test;
import org.kiptoo.server.GradeServiceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeServiceTest {

    @Test
    void testSubmitAndGetMark() throws Exception {
        GradeServiceImpl service = new GradeServiceImpl();
        service.submitMark("KYU001", "SPC2401", 78);
        assertEquals(78, service.getMark("KYU001", "SPC2401"));
    }

    @Test
    void testInvalidMarkRejected() throws Exception {
        GradeServiceImpl service = new GradeServiceImpl();
        assertThrows(IllegalArgumentException.class, () -> {
            service.submitMark("KYU001", "SPC2401", 150);
        });
    }

    @Test
    void testUnknownStudentThrows() throws Exception {
        GradeServiceImpl service = new GradeServiceImpl();
        assertThrows(IllegalArgumentException.class, () -> {
            service.getMark("UNKNOWN", "SPC2401");
        });
    }
}