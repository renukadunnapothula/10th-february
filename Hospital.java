import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hospital {

    private String hospitalName;
    private List<Doctor> doctors = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public void bookAppointment(Doctor doctor, Patient patient, String date) {
        appointments.add(new Appointment(doctor, patient, date));
        System.out.println("Appointment booked successfully!");
    }

    public void dischargePatient(Patient patient) {
        patient.discharge();
        System.out.println(patient.getName() + " discharged successfully.");
    }

    public void showAppointments() {
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    // ⭐ BONUS: Search Doctor by Specialization using Streams
    public List<Doctor> searchDoctorBySpecialization(String specialization) {
        return doctors.stream()
                .filter(d -> d.getSpecialization().equalsIgnoreCase(specialization))
                .collect(Collectors.toList());
    }
}