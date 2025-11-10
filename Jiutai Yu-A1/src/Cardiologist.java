public class Cardiologist extends HealthProfessional {
    // 独特实例变量（心脏病专家专属：擅长治疗方向）
    private String treatmentFocus;

    // 默认构造函数
    public Cardiologist() {}

    // 全参构造函数（含基类属性）
    public Cardiologist(int id, String name, String specialization, String treatmentFocus) {
        super(id, name, specialization);
        this.treatmentFocus = treatmentFocus;
    }

    // 打印详细信息（含类型和基类属性）
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: Cardiologist");
        super.printDetails();
        System.out.println("擅长治疗方向: " + treatmentFocus);
    }
}