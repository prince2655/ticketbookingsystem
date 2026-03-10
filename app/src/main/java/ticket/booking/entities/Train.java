package ticket.booking.entities;

// import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainid;
    private String trainno;
    private List<List<Integer>> seats;
    private Map<String, String> stationtime;
    private List<String>stations;

    public Train(){}
    public Train(String trainid,String trainno,List<List<Integer>> seats, Map<String,String> stationtime,List<String> stations){
        this.trainid=trainid;
        this.trainno=trainno;
        this.seats=seats;
        this.stationtime=stationtime;
        this.stations=stations;

    }

    public List<String> getStations() {
        return stations;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }
    public String getTrainid(){
        return trainid;
    }

    public Map<String, String> getStationtime() {
        return stationtime;
    }

    public String getTrainno() {
        return trainno;
    }

    public void setTrainno(String trainno) {
        this.trainno = trainno;
    }
    public void setTrainid(String trainid){
        this.trainid=trainid;
    }

    public void setStationtime(Map<String, String> stationtime) {
        this.stationtime = stationtime;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }
    public String getTrainInfo(){
        return String.format("Train Id: %s Train No: %s",trainid,trainno);
    }

    public String gettrainid() {
        return trainid;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }
}
