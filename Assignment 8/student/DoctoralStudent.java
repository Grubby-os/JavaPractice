public class DoctoralStudent extends GraduateStudent {
    private String advisor;

    public DoctoralStudent(String name, String thesisTopic, String advisor) {
        super(name, thesisTopic);

        if(advisor == null) {
            throw new NullPointerException();
        }
        this.advisor = advisor;
    }

    public String getAdvisor() {
        return advisor;
    }

    public String getLevel() {
        return "Doctoral";
    }

    public double getMinGPA() {
        return 3.5;
    }

    public String toString() {
        return (super.toString()) + " advisor=" + this.advisor;
    }
}