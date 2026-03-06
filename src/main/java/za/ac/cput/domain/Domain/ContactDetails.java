package za.ac.cput.domain.Domain;

public class ContactDetails {

    private String cellPhone;
    private String email;
    private String homeNumber;

    public ContactDetails(String cellPhone, String email, String homeNumber) {
        this.cellPhone = cellPhone;
        this.email = email;
        this.homeNumber = homeNumber;
    }
    //getters
    public String getCellPhone() {
        return cellPhone;
    }

    public String getEmail() {
        return email;
    }

    public String getHomeNumber() {
        return homeNumber;
    }

    //setters

    public void setCellPhone(String cellPhone) {
        this.cellPhone = cellPhone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHomeNumber(String homeNumber) {
        this.homeNumber = homeNumber;
    }

    @Override
    public String toString() {
        return "ContactDetails{" +
                "cellPhone='" + cellPhone + '\'' +
                ", email='" + email + '\'' +
                ", homeNumber='" + homeNumber + '\'' +
                '}';
    }
}
