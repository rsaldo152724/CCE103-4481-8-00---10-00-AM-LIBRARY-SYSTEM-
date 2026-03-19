public class BorrowerRecord 
{
    private String borrowerID;
    private String name;
    private String contact;
    private String address;

    public BorrowerRecord(String borrowerID, String name, String contact, String address) 
{
        this.borrowerID = borrowerID;
        this.name = name;
        this.contact = contact;
        this.address = address;
    }

    public String getBorrowerID() 
{ return borrowerID; }
    public String getName() 
{ return name; }
    public String getContact() 
{ return contact; }
    public String getAddress() 
{ return address; }

    public void setBorrowerID(String borrowerID) 
{ this.borrowerID = borrowerID; }
    public void setName(String name) 
{ this.name = name; }
    public void setContact(String contact) 
{ this.contact = contact; }
    public void setAddress(String address) 
{ this.address = address; }
}