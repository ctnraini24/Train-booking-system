import java.util.Scanner;

public class Ticket
{

private String Name;
private String IcNumber;
private String PhoneNum;

public Ticket()
{
Name="";
IcNumber="";
PhoneNum="";

}

public Ticket(String N, String IN, String PN)
{
Name=N;
IcNumber=IN;
PhoneNum=PN;
}

public void setData(String Name, String IcNumber, String PhoneNum)
{
this.Name=Name;
this.IcNumber=IcNumber;
this.PhoneNum=PhoneNum;
}

String getName()
{
return Name;
}

String getIcNumber()
{
return IcNumber;
}

String getPhoneNum()
{
return PhoneNum;
}

}