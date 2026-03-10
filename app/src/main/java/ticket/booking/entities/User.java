package ticket.booking.entities;

import java.util.List;

public class User {

    private String name;
    private String password;
    private String hashpassword;
    private List<Ticket> ticketsBooked;
    private String userid;

    public User(String name, String password, String hashedpassword, List<Ticket> ticketsBooked, String userid) {
        this.name = name;
        this.password=password;
        this.hashpassword=hashedpassword;
        this.ticketsBooked=ticketsBooked;
        this.userid=userid;
    }
    public User(){}

    public String getName(){
        return name;
    }
    public String getPassword(){
        return password;
    }
    public  String getHashedpassword(){
        return hashpassword;
    }
    public String getUserid(){
        return userid;
    }
    public List<Ticket> getTicketsBooked(){
        return ticketsBooked;
    }

    public void printTicket(){
        for(int i=0;i< ticketsBooked.size();i++){
            System.out.println(getTicketsBooked().get(i).getTicketInfo());
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHashpassword(String hashpassword) {
        this.hashpassword = hashpassword;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked;
    }
    public void setUserid(String userid){
        this.userid=userid;
    }
}