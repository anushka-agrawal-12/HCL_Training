import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class HospitalManagementApp {

    static class Doctor {
        int id, fee;
        String name, specialization;

        Doctor(int id, String name, String specialization, int fee) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
            this.fee = fee;
        }
    }

    static class Patient {
        int id;
        String name;

        Patient(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    static class Appointment {
        int id, fee;
        Patient patient;
        Doctor doctor;
        LocalDate date;
        LocalTime time;
        String status;

        Appointment(int id, Patient patient, Doctor doctor,
                   LocalDate date, LocalTime time, int fee) {
            this.id = id;
            this.patient = patient;
            this.doctor = doctor;
            this.date = date;
            this.time = time;
            this.fee = fee;
            this.status = "BOOKED";
        }
    }

    static List<Doctor> doctors = List.of(
        new Doctor(101, "Dr. Amit", "Cardiologist", 800),
        new Doctor(102, "Dr. Priya", "Dermatologist", 600),
        new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
        new Doctor(104, "Dr. Neha", "Dentist", 500),
        new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    static Map<Integer, Patient> patients = Map.of(
        201, new Patient(201, "Rahul"),
        202, new Patient(202, "Sneha"),
        203, new Patient(203, "Aarav"),
        204, new Patient(204, "Priya"),
        205, new Patient(205, "Kavya")
    );

    static List<Appointment> appointments = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 5001;

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1: showDoctors(); break;
                case 2: searchDoctor(); break;
                case 3: searchPatient(); break;
                case 4: bookAppointment(); break;
                case 5: showAppointments(); break;
                case 6: searchAppointment(); break;
                case 7: cancelAppointment(); break;
                case 8: todaysAppointments(); break;
                case 9: hospitalReport(); break;
                case 10: asyncReport(); break;
                case 11: running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("Program ended.");
    }

    static void showMenu() {
        System.out.println("""
             HOSPITAL APPOINTMENT MANAGEMENT 
            1. Display Doctors
            2. Search Doctor by Specialization
            3. Search Patient by ID
            4. Book Appointment
            5. Display Appointments
            6. Search Appointment by ID
            7. Cancel Appointment
            8. Today's Appointments
            9. Hospital Report
            10. Async Report
            11. Exit
            """);
    }

    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().strip());
            } catch (Exception e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    static void showDoctors() {
        doctors.forEach(d -> System.out.println(
            d.id + " | " + d.name + " | " + d.specialization + " | Rs." + d.fee));

        System.out.println("\nDoctors with fee above 600:");
        doctors.stream().filter(d -> d.fee > 600)
            .forEach(d -> System.out.println(d.name + " Rs." + d.fee));

        System.out.println("\nDoctors sorted by fee:");
        doctors.stream().sorted(Comparator.comparingInt(d -> d.fee))
            .forEach(d -> System.out.println(d.name + " Rs." + d.fee));
    }

    static void searchDoctor() {
        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine().strip();

        doctors.stream()
            .filter(d -> d.specialization.equalsIgnoreCase(specialization))
            .forEach(d -> System.out.println(d.id + " " + d.name + " Rs." + d.fee));
    }

    static void searchPatient() {
        int id = readInt("Enter patient ID: ");
        Optional.ofNullable(patients.get(id))
            .ifPresentOrElse(
                p -> System.out.println(p.id + " " + p.name),
                () -> System.out.println("Patient not found.")
            );
    }

    static Optional<Doctor> getDoctor(int id) {
        return doctors.stream().filter(d -> d.id == id).findFirst();
    }

    static Optional<Patient> getPatient(int id) {
        return Optional.ofNullable(patients.get(id));
    }

    static void bookAppointment() {
        int patientId = readInt("Patient ID: ");
        int doctorId = readInt("Doctor ID: ");

        LocalDate date;
        LocalTime time;

        try {
            System.out.print("Date (yyyy-MM-dd): ");
            date = LocalDate.parse(sc.nextLine().strip());
            System.out.print("Time (HH:mm): ");
            time = LocalTime.parse(sc.nextLine().strip());
        } catch (Exception e) {
            System.out.println("Invalid date or time.");
            return;
        }

        Optional<Patient> patient = getPatient(patientId);
        Optional<Doctor> doctor = getDoctor(doctorId);

        if (patient.isEmpty()) {
            System.out.println("Invalid patient ID.");
            return;
        }
        if (doctor.isEmpty()) {
            System.out.println("Invalid doctor ID.");
            return;
        }

        boolean duplicate = appointments.stream().anyMatch(a ->
            a.doctor.id == doctorId && a.date.equals(date) &&
            a.time.equals(time) && a.status.equals("BOOKED"));

        if (duplicate) {
            System.out.println("This doctor already has an appointment at that time.");
            return;
        }

        Appointment a = new Appointment(nextId++, patient.get(), doctor.get(),
            date, time, doctor.get().fee);
        appointments.add(a);

        System.out.println("\nAppointment booked!");
        printAppointment(a);
    }

    static void printAppointment(Appointment a) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm a");

        System.out.println("Appointment ID: " + a.id);
        System.out.println("Patient: " + a.patient.name);
        System.out.println("Doctor: " + a.doctor.name);
        System.out.println("Date: " + a.date.format(dateFormat));
        System.out.println("Time: " + a.time.format(timeFormat));
        System.out.println("Fee: Rs." + a.fee);
        System.out.println("Status: " + a.status);
        System.out.println("----------------------------");
    }

    static void showAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments.");
            return;
        }
        appointments.forEach(HospitalManagementApp::printAppointment);
    }

    static void searchAppointment() {
        int id = readInt("Appointment ID: ");
        appointments.stream().filter(a -> a.id == id).findFirst()
            .ifPresentOrElse(HospitalManagementApp::printAppointment,
                () -> System.out.println("Appointment not found."));
    }

    static void cancelAppointment() {
        int id = readInt("Appointment ID to cancel: ");

        Optional<Appointment> found = appointments.stream()
            .filter(a -> a.id == id).findFirst();

        if (found.isEmpty()) {
            System.out.println("Appointment not found.");
        } else if (found.get().status.equals("CANCELLED")) {
            System.out.println("Already cancelled.");
        } else {
            found.get().status = "CANCELLED";
            System.out.println("Appointment cancelled.");
        }
    }

    static void todaysAppointments() {
        LocalDate today = LocalDate.now();
        appointments.stream().filter(a -> a.date.equals(today))
            .forEach(HospitalManagementApp::printAppointment);
    }

    static long bookedCount() {
        return appointments.stream().filter(a -> a.status.equals("BOOKED")).count();
    }

    static long cancelledCount() {
        return appointments.stream().filter(a -> a.status.equals("CANCELLED")).count();
    }

    static long revenue() {
        return appointments.stream().filter(a -> a.status.equals("BOOKED"))
            .mapToLong(a -> a.fee).sum();
    }

    static Map<String, Long> doctorCounts() {
        return appointments.stream().collect(Collectors.groupingBy(
            a -> a.doctor.name, TreeMap::new, Collectors.counting()));
    }

    static void hospitalReport() {
        System.out.println("\n===== HOSPITAL REPORT =====");
        System.out.println("Total appointments: " + appointments.size());
        System.out.println("Booked: " + bookedCount());
        System.out.println("Cancelled: " + cancelledCount());
        System.out.println("Revenue: Rs." + revenue());

        System.out.println("Doctor wise appointments:");
        doctorCounts().forEach((name, count) ->
            System.out.println(name + " : " + count));

        appointments.stream()
            .collect(Collectors.groupingBy(a -> a.doctor, Collectors.counting()))
            .entrySet().stream().max(Map.Entry.comparingByValue())
            .ifPresent(e -> System.out.println("Most appointments: " + e.getKey().name));
    }

    static void asyncReport() {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Long> countTask = () -> bookedCount() + cancelledCount();
        Callable<Long> revenueTask = HospitalManagementApp::revenue;

        Future<Long> countFuture = executor.submit(countTask);
        Future<Long> revenueFuture = executor.submit(revenueTask);

        try {
            System.out.println("Async report");
            System.out.println("Appointments: " + countFuture.get());
            System.out.println("Revenue: Rs." + revenueFuture.get());

            CompletableFuture<Long> future = CompletableFuture
                .supplyAsync(HospitalManagementApp::revenue)
                .thenApply(amount -> amount);

            future.thenAccept(amount ->
                System.out.println("Revenue calculated asynchronously: Rs." + amount))
                .join();
        } catch (Exception e) {
            System.out.println("Could not generate report.");
        } finally {
            executor.shutdown();
        }
    }
}
