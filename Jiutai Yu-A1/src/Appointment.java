public class Appointment {
    // 实例变量
    private String patientName;
    private String patientMobile;
    private String timeSlot;
    private HealthProfessional selectedDoctor; // 子类对象（多态应用）

    // 默认构造函数
    public Appointment() {}

    // 全参构造函数
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // 打印所有实例变量
    public void printAppointment() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time Slot: " + timeSlot);
        System.out.println("Selected Doctor Details:");
        selectedDoctor.printDetails(); // 调用医生类的打印方法
    }

    // Getter（用于取消预约功能）
    public String getPatientMobile() { return patientMobile; }
}
