public class Travel {

    private int id;
    private String source;
    private String destination;
    private String date;
    private double fare;

    public Travel(int id, String source, String destination,
                  String date, double fare) {

        this.id = id;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.fare = fare;
    }

    public int getId() {
        return id;
    }

    public double getFare() {
        return fare;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public void display() {
        System.out.println("Travel ID: " + id);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Date: " + date);
        System.out.println("Fare: Rs." + fare);
    }
}