package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceutil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class UserBookingService {
    private User user;
    private static final String USER_PATH = "app/src/main/java/ticket.booking/loacalDb/users.json";
    private ObjectMapper objectMapper = new ObjectMapper();

    private List<User> userList;

    public UserBookingService(User user1) throws IOException {
        this.user = user1;
        loadusers();
    }

    public UserBookingService() throws IOException {
        loadusers();

    }

    public List<User> loadusers() throws IOException {
        File users = new File(USER_PATH);
        return objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
    }

    public Boolean loginUser() {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equalsIgnoreCase(user.getName()) && UserServiceutil.checkPassword(user.getPassword(), user1.getHashedpassword());
        }).findFirst();
        return foundUser.isPresent();
    }


    public Boolean signUp(User user1) {
        try {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch (IOException ex) {
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException {
        File userfile = new File(USER_PATH);
        objectMapper.writeValue(userfile, userList);
    }
    //json-->object(userr)-->desieralize
    //object(user)-->json-->serialize

    public void fetchBooking() {
        user.printTicket();
    }

    public Boolean cancelBooking(String ticketid) {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the ticket id to cancel");
        ticketid = s.next();

        if (ticketid == null || ticketid.isEmpty()) {
            System.out.println("Ticket ID cannot be null or empty.");
            return Boolean.FALSE;
        }

        String finalticketid1 = ticketid;  //Because strings are immutable
        boolean removed = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketid().equals(finalticketid1));

        String finalticketid = ticketid;
        user.getTicketsBooked().removeIf(Ticket -> Ticket.getTicketid().equals(finalticketid));
        if (removed) {
            System.out.println("Ticket with ID " + ticketid + " has been canceled.");
            return Boolean.TRUE;
        } else {
            System.out.println("No ticket found with ID " + ticketid);
            return Boolean.FALSE;
        }
    }

    public List<Train> getTrains(String source, String destination) {
        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        }
        catch(IOException ex){
            return new ArrayList<>();
    }

    }
    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }

}
