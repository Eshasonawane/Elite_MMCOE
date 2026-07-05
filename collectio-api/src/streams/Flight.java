package streams;

public class Flight {

	private int code;
	private String carrier;
	private String Source;
	private String Destination;
	
	public Flight() {
		// TODO Auto-generated constructor stub
	}
	public Flight(int code, String carrier, String source, String destination) {
		this.code = code;
		this.carrier = carrier;
		Source = source;
		Destination = destination;
	}
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public String getCarrier() {
		return carrier;
	}
	public void setCarrier(String carrier) {
		this.carrier = carrier;
	}
	public String getSource() {
		return Source;
	}
	public void setSource(String source) {
		Source = source;
	}
	public String getDestination() {
		return Destination;
	}
	public void setDestination(String destination) {
		Destination = destination;
	}
	@Override
	public String toString() {
		return "Flight [code=" + code + ", carrier=" + carrier + ", Source=" + Source + ", Destination=" + Destination
				+ "]";
	}
	
	
}
