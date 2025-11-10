import java.util.ArrayList;

public class AssignmentOne {
    // 存储预约的ArrayList
    private static ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("=== Part 3: Health Professional Objects ===");
        // 创建3个全科医生对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "General Medicine", "All Ages");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Lee", "General Medicine", "Pediatric & Adult");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Wang", "General Medicine", "Elderly Care");

        // 创建2个心脏病专家对象
        Cardiologist cardio1 = new Cardiologist(201, "Dr. Chen", "Cardiology", "Coronary Heart Disease");
        Cardiologist cardio2 = new Cardiologist(202, "Dr. Zhang", "Cardiology", "Heart Failure");

        // 打印所有医生信息
        gp1.printDetails();
        System.out.println("---");
        gp2.printDetails();
        System.out.println("---");
        gp3.printDetails();
        System.out.println("---");
        cardio1.printDetails();
        System.out.println("---");
        cardio2.printDetails();
        System.out.println("------------------------------");

        // Part 5 – Collection of appointments
        System.out.println("=== Part 5: Appointment Management ===");
        // 创建4个预约（2个全科，2个心脏科）
        createAppointment("Alice Brown", "0412345678", "08:00", gp1);
        createAppointment("Bob White", "0487654321", "10:30", gp2);
        createAppointment("Charlie Green", "0456789012", "14:00", cardio1);
        createAppointment("Diana Blue", "0423456789", "16:30", cardio2);

        // 打印所有预约
        System.out.println("All Appointments:");
        printExistingAppointments();
        System.out.println("---");

        // 取消一个预约（通过手机号）
        String cancelMobile = "0487654321";
        System.out.println("Canceling appointment for mobile: " + cancelMobile);
        cancelBooking(cancelMobile);
        System.out.println("---");

        // 打印取消后的预约
        System.out.println("Appointments After Cancellation:");
        printExistingAppointments();
        System.out.println("------------------------------");
    }

    // 创建预约并添加到集合（多态支持所有医生类型）
    public static void createAppointment(String patientName, String patientMobile, String timeSlot, HealthProfessional doctor) {
        // 验证必填信息
        if (patientName == null || patientName.isEmpty() || patientMobile == null || patientMobile.isEmpty() || timeSlot == null || timeSlot.isEmpty() || doctor == null) {
            System.out.println("Error: All appointment details are required. Appointment not created.");
            return;
        }
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName);
    }

    // 打印所有现有预约
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments.");
            return;
        }
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("\nAppointment " + (i + 1) + ":");
            appointments.get(i).printAppointment();
        }
    }

    // 通过手机号取消预约
    public static void cancelBooking(String patientMobile) {
        boolean canceled = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(patientMobile)) {
                appointments.remove(i);
                canceled = true;
                System.out.println("Appointment canceled successfully.");
                break;
            }
        }
        if (!canceled) {
            System.out.println("Error: No appointment found with mobile number " + patientMobile);
        }
    }
}