
class TransactionRecord 
{
    private String transactionID, borrowerID, bookID, dateBorrowed, dateReturned;

    public TransactionRecord(String transactionID, String borrowerID, String bookID, String dateBorrowed, String dateReturned) 
{
        this.transactionID = transactionID;
        this.borrowerID = borrowerID;
        this.bookID = bookID;
        this.dateBorrowed = dateBorrowed;
        this.dateReturned = dateReturned;
    }

    public String getTransactionID() 
{ return transactionID; }
    public String getBorrowerID() 
{ return borrowerID; }
    public String getBookID() 
{ return bookID; }
    public String getDateBorrowed() 
{ return dateBorrowed; }
    public String getDateReturned() 
{ return dateReturned; }

    public void setTransactionID(String transactionID) 
{ this.transactionID = transactionID; }
    public void setBorrowerID(String borrowerID) 
{ this.borrowerID = borrowerID; }
    public void setBookID(String bookID) 
{ this.bookID = bookID; }
    public void setDateBorrowed(String dateBorrowed) 
{ this.dateBorrowed = dateBorrowed; }
    public void setDateReturned(String dateReturned) 
{ this.dateReturned = dateReturned; }
}
