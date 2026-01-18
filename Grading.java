public class Grading {
	private String courseCode;
	private double value;

	public Grading(String courseCode, double value) {
		this.courseCode = courseCode;
		this.value = value;
	}

	public double getValue() {
		return value;
	}
}