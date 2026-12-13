package com.hospital.patterns.command;

import com.hospital.domain.Appointment;
import com.hospital.repository.AppointmentRepository;

public class BookAppointmentCommand implements Command {
    private final Appointment appointment;
    private final AppointmentRepository repo;
    public BookAppointmentCommand(Appointment a, AppointmentRepository repo) {
        this.appointment = a;
        this.repo = repo;
    }
    @Override public void execute() { repo.add(appointment); }
    @Override public void undo() { repo.remove(appointment.getId()); }
    @Override public String getName() { return "BookAppointment#" + appointment.getId(); }
}