package com.hospital.patterns.command;

import com.hospital.domain.Appointment;

public class CancelAppointmentCommand implements Command {
    private final Appointment appointment;
    private final Appointment.Status previousStatus;
    public CancelAppointmentCommand(Appointment a) {
        this.appointment = a;
        this.previousStatus = a.getStatus();
    }
    @Override public void execute() { appointment.setStatus(Appointment.Status.CANCELLED); }
    @Override public void undo() { appointment.setStatus(previousStatus); }
    @Override public String getName() { return "CancelAppointment#" + appointment.getId(); }
}