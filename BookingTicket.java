import java.io.*;
import javax.swing.*;
import java.util.Scanner;

public class BookingTicket
{
 public static void main(String[]args)
  {
    Scanner input = new Scanner(System.in); 
    int num;
    int countStudent =0;
    int countSenior = 0;
    int countChild = 0;
    double Price=0;
    double totalPrice=0;
    String str,name,ic,phone,destination,ticket,coach;
 
    /*str = JOptionPane.showInputDialog("Please enter number of bookings to be made");
    num = Integer.parseInt(str);
    AHARailComuter[] aha = new AHARailComuter[num];*/
    JOptionPane.showMessageDialog(null,"WELCOME TO A7XPRESS CITYLINE");
    str = JOptionPane.showInputDialog("Please enter number of pax for booking the ticket");
    num = Integer.parseInt(str);
    A7XpressCityLine[] a7x = new A7XpressCityLine[num];//new Object
     
    for(int i = 0; i< a7x.length; i++)
    {
      /*JOptionPane.showMessageDialog(null,"WELCOME TO A7XPRESS CITYLINE");
      str = JOptionPane.showInputDialog("Please enter number of pax for booking the ticket");
      num = Integer.parseInt(str);*/
      str = JOptionPane.showInputDialog("Please Enter Your Name");
      name = str;
      str = JOptionPane.showInputDialog("PLease Enter Your Identity Card Number");
      ic = str;
      str = JOptionPane.showInputDialog("Please Enter Your Phone Number");
      phone = str;
      int numTicket = num;
      JOptionPane.showMessageDialog(null,"DESTINATION : \tA-ALOR SETAR  B-IPOH  C-KL SENTRAL \nPRICE (RM): \t\t34.40\t\t 60.50\t\t 78.90");
      str = JOptionPane.showInputDialog("Please choose your destination: ");
      destination = str;
      str = JOptionPane.showInputDialog("Type of Ticket (A-Normal | B-Student | C-Senior Citizen(60 and above)) | D-Child : ");
      ticket = str; 
      str = JOptionPane.showInputDialog("Type of Coach: G-Gold/ P-Platinum: ");
      coach = str;
        
      a7x[i] = new A7XpressCityLine(name,ic,phone,destination,ticket,coach,Price);

         if(a7x[i].getTypeOfTicket().equalsIgnoreCase("Student"))
         { 
           countStudent++;
         }
         if(a7x[i].getTypeOfTicket().equalsIgnoreCase("Senior Citizen"))
         {
          countSenior++;
         }
         if(a7x[i].getTypeOfTicket().equalsIgnoreCase("Child"))
         {
          countChild++;
         }

         Price =a7x[i].Price(a7x[i].getDestination());
         totalPrice += Price;
         
        }
    
   try
   {
    FileWriter writer = new FileWriter("TicketReceipts.txt");
    PrintWriter out = new PrintWriter( writer); 
      for(int i = 0; i< a7x.length; i++)
     {
      out.println("------------------------------------------------------------");
      out.println("THANK YOU FOR USING A7XPRESS CITYLINE. HAVE A SAFE JOURNEY!");
      out.println("------------------------------------------------------------");
      out.println(a7x[i].toString());
      out.println("------------------------------------------------------------");
    } 
    out.println("\nNumber of pax: "+num);
    out.println("\n\nNumber of Student Tickets: "+countStudent);
    out.println("Number of Senior Citizen Tickets: "+countSenior);
    out.println("Number of Child Tickets: "+countChild);
    out.println("\nTotal Price: RM "+(String.format("%.2f",totalPrice)));
    out.println("\n\nPlease show this ticket to the counter when arrived at A7XPRESS CITYLINE central.Remember to bring your ic or student card for confirmation");
    writer.close();
    out.close();
   } 

    catch(FileNotFoundException fnf) 
    {
      System.out.println(fnf.getMessage());
     }
    catch(EOFException eof) {
    System.out.println(eof.getMessage()); 
     }
    catch(IOException io) {
    System.out.println(io.getMessage());
     }
  }
}