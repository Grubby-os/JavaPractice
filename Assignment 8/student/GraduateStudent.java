public class GraduateStudent extends Student {
    private String thesisTopic;

    public GraduateStudent(String name, String thesisTopic) {
        super(name);
        if (thesisTopic == null) {
            throw new NullPointerException();
        }
        this.thesisTopic = thesisTopic;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    @Override
    public String getLevel() {
        return "Graduate";
    }

    @Override
    public double getMinGPA() {
        return 3.0;
    }

    @Override
    public String toString() {
        return (super.toString()) + " thesisTopic=" + this.thesisTopic;
    }
}