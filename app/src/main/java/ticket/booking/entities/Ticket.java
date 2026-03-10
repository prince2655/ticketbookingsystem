package ticket.booking.entities;

// import java.util.Date;

public class Ticket {
    private String ticketid;
    private String userid;
    private String source;
    private String destination;
    private String dateoftravel;
    private Train train;

    public Ticket(){}

    public Ticket(String ticketid,String userid,String source,String destination,String dateoftravel,Train train){
        this.ticketid=ticketid;
        this.userid=userid;
        this.source=source;
        this.destination=destination;
        this.dateoftravel=dateoftravel;
        this.train=train;
    }

    public String getTicketid() {
        return ticketid;
    }

    public String getTicketInfo() {
        return String.format("Ticket Id:%s belong to user %s from %s to %s on %s",ticketid,userid,source,destination,dateoftravel);
    }

    public void setTicketid(String ticketid) {
        this.ticketid = ticketid;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDateoftravel(String dateoftravel) {
        this.dateoftravel = dateoftravel;
    }

    public String getDateoftravel() {
        return dateoftravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}
