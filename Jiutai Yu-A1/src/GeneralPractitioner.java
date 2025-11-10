public class GeneralPractitioner extends HealthProfessional {
    // 独特实例变量（全科医生专属：接诊年龄段）
    private String ageGroup;

    // 默认构造函数
    public GeneralPractitioner() {}

    // 全参构造函数（含基类属性）
    public GeneralPractitioner(int id, String name, String specialization, String ageGroup) {
        super(id, name, specialization);
        this.ageGroup = ageGroup;
    }

    // 打印详细信息（含类型和基类属性）
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: General Practitioner");
        super.printDetails();
        System.out.println("接诊年龄段: " + ageGroup);
    }
}