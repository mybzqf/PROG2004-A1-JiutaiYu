public class HealthProfessional {
    // 实例变量（必填+补充相关属性）
    private int id; // 仅数字
    private String name;
    private String specialization; // 所有健康专业人员的通用属性（如专业领域）

    // 默认构造函数
    public HealthProfessional() {}

    // 全参构造函数
    public HealthProfessional(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    // 打印所有实例变量的方法
    public void printDetails() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
    }

    // Getter和Setter（用于子类访问和预约类调用）
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
}