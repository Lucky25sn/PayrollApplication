package za.ac.cput.domain.Domain;

public class Identity {

    private String identityType;
    private String identityValue;

    public Identity(String identityType, String identityValue) {
        this.identityType = identityType;
        this.identityValue = identityValue;
    }
    //getters
    public String getIdentityType() {
        return identityType;
    }

    public String getIdentityValue() {
        return identityValue;
    }

    //setters
    public void setIdentityType(String identityType) {
        this.identityType = identityType;
    }
    public void setIdentityValue(String identityValue) {
        this.identityValue = identityValue;
    }

    @Override
    public String toString() {
        return "Identity{" +
                "identityType='" + identityType + '\'' +
                ", identityValue='" + identityValue + '\'' +
                '}';
    }
}