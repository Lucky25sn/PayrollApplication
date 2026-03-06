package za.ac.cput.domain.Domain;

public class Address {

    private String streetAddress;
    private String postalAddress;

    public Address(String streetAddress, String postalAddress) {
        this.streetAddress = streetAddress;
        this.postalAddress = postalAddress;
    }
    //getters
    public String getStreetAddress() {
        return streetAddress;
    }

    public String getPostalAddress() {
        return postalAddress;
    }

    //setters
    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public void setPostalAddress(String postalAddress) {
        this.postalAddress = postalAddress;
    }

    @Override
    public String toString() {
        return "Address{" +
                "streetAddress='" + streetAddress + '\'' +
                ", postalAddress='" + postalAddress + '\'' +
                '}';
    }
}
