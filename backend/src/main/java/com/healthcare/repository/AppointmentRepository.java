
package com.healthcare.repository;

import com.healthcare.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    /**
     * Find active (non-cancelled) appointments for a doctor on a specific date.
     */
    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId " +
           "AND a.appointmentDate = :date " +
           "AND a.status != 'Cancelled'")
    List<Appointment> findActiveByDoctorAndDate(
            @Param("doctorId") Long doctorId,
            @Param("date") LocalDate date
    );

    /**
     * Filter appointments by optional criteria.
     * Explicit PostgreSQL casts handle nullable parameters.
     */
    @Query(value = """
        SELECT a.*
        FROM appointments a
        WHERE
            (CAST(:date AS date) IS NULL
                OR a.appointment_date = CAST(:date AS date))
        AND
            (CAST(:doctorId AS bigint) IS NULL
                OR a.doctor_id = CAST(:doctorId AS bigint))
        AND
            (CAST(:patientId AS bigint) IS NULL
                OR a.patient_id = CAST(:patientId AS bigint))
        AND
            (CAST(:status AS varchar) IS NULL
                OR LOWER(a.status) = LOWER(CAST(:status AS varchar)))
        ORDER BY a.appointment_date DESC, a.start_time ASC
        """, nativeQuery = true)
    List<Appointment> filterAppointments(
            @Param("date") LocalDate date,
            @Param("doctorId") Long doctorId,
            @Param("patientId") Long patientId,
            @Param("status") String status
    );

    /**
     * Count appointments on a specific date.
     */
    long countByAppointmentDate(LocalDate date);

    /**
     * Count upcoming appointments.
     */
    long countByAppointmentDateGreaterThan(LocalDate date);
}
