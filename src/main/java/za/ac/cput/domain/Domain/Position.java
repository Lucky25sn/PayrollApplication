package za.ac.cput.domain.Domain;

public class Position {

    private String positionCode;
    private String status;

    public Position(String positionCode, String status) {
        this.positionCode = positionCode;
        this.status = status;
    }
    //getters
    public String getPositionCode() {
        return positionCode;
    }

    public String getStatus() {
        return status;
    }

    //setters
    public void setPositionCode(String positionCode) {
        this.positionCode = positionCode;
    }
    public void setStatus(String status) {
        this.status = status;
    }


    public void closePosition() {
        status = "CLOSED";
    }

    public void openPosition() {
        status = "OPEN";
    }

    @Override
    public String toString() {
        return "Position{" +
                "positionCode='" + positionCode + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}