package za.ac.cput.domain.Domain;

import java.util.List;
import java.util.ArrayList;

public class Employee {

    private int employeeNumber;
    private String name;
    private String employmentType;
    private String nationality;

    private ContactDetails contactDetails;
    private Address address;
    private List<Identity> identities;
    private Position position;

    // Constructor
    public Employee(int employeeNumber, String name, String employmentType, String nationality, ContactDetails contactDetails,
                    address address, CList<Identity> identities, Position position) {
        this.employeeNumber = employeeNumber;
        this.name = name;
        this.employmentType = employmentType;
        this.nationality = nationality;
        this.contactDetails = contactDetails;
        this.address = this.address;
        this.identities = new ArrayList<>();
        this.position = position;// initialize list
    }

    // Getters
    public int getEmployeeNumber() {

        return employeeNumber;
    }

    public String getName() {

        return name;
    }

    public String getEmploymentType() {

        return employmentType;
    }

    public String getNationality() {

        return nationality;
    }

    public ContactDetails getContactDetails() {

        return contactDetails;
    }

    public Address getAddress() {

        return address;
    }

    public List<Identity> getIdentities() {
        return identities;
    }

    public Position getPosition() {

        return position;
    }

    // Setters
    public void setContactDetails(ContactDetails contactDetails) {

        this.contactDetails = contactDetails;
    }

    public void setAddress(Address address) {

        this.address = address;
    }

    public void setPosition(Position position) {

        this.position = position;
    }

    // Add Identity
    public void addIdentity(Identity identity) {

        identities.add(identity);
    }

    // Remove Identity
    public void removeIdentity(Identity identity) {

        identities.remove(identity);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeNumber=" + employeeNumber +
                ", name='" + name + '\'' +
                ", employmentType='" + employmentType + '\'' +
                ", nationality='" + nationality + '\'' +
                ", contactDetails=" + contactDetails +
                ", address=" + address +
                ", identities=" + identities +
                ", position=" + position +
                '}';
    }
}

