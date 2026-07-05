import java.lang.Math;

class A7XpressCityLine extends Ticket
{

private String destination;
private String TypeOfTicket;
private String TypeOfCoach; 
private double Price;
 
 
 public A7XpressCityLine()
 {
 destination = "";
 TypeOfTicket = "";
 TypeOfCoach = "";
 Price = 0.0;
 }
 
 public A7XpressCityLine(String N, String IN, String PN, String D, String T, String C,double Price)  
 {   
 super(N,IN,PN); 
 if(D.equalsIgnoreCase("A"))
 {
 destination = "KL Sentral";  
 }
 else if(D.equalsIgnoreCase("B"))
 {
 destination = "Ipoh";
 }
 else if(D.equalsIgnoreCase("C"))
 {
 destination = "Alor Setar";
 }
 
 if(T.equalsIgnoreCase("A"))
 {
 TypeOfTicket = "Normal";  
 }
 else if(T.equalsIgnoreCase("B"))
 {
 TypeOfTicket = "Student";
 }
 else if(T.equalsIgnoreCase("C"))
 {
 TypeOfTicket = "Senior Citizen";
 }
 else if(T.equalsIgnoreCase("D"))
 {
 TypeOfTicket = "Child";
 }

 
 if(C.equalsIgnoreCase("G"))
 {
 TypeOfCoach = "Gold";  
 }
 else if(C.equalsIgnoreCase("P"))
 {
 TypeOfCoach = "Platinum";
 }
 
 Price = Price;
 } 
   
 public void setA7XpressCityLine(String N, String IN, String PN, String D, String T, String C, double Price) 
 {   
 super.setData(N,IN,PN); 
 destination=D;    
 Price = Price;
 } 
 public void setPrice(double Price)
 {
     Price = Price;
 }
  
 String getDestination()
 {
 return destination;
 }  
 
 String getTypeOfTicket()
 {
 return TypeOfTicket;
 }  

 String getTypeOfCoach()
 {
 return TypeOfCoach;
 }  
  
 double Price(String destination) 
 {
      double discount = 1;
      double price = 0;
      double xtraPrice = 0;
            double newPrice = 0.0;
       if(destination.equalsIgnoreCase("KL Sentral"))
      {

        if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Gold")){
             price = 78.90;
           discount = 0.0;
            newPrice = price - (price * discount) ;//78.80
        }
        else if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Gold"))
        {
          price = 78.90;
          discount = 0.35;//27.62
          newPrice = price - (price * discount) ;//51.28
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Gold"))
      {
          price = 78.90;
          discount = 0.5;//39.45
          newPrice = price - (price * discount) ;//39.45
     
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Gold"))
         {
          price = 78.90;
          discount = 0.5;//39.45
          newPrice = price - (price * discount) ;//39.45
  
         }
         
         if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Platinum")){
           price = 78.90;
           discount = 0.0;
           newPrice = price - (price * discount) + 10;//88.90
        }
        else if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Platinum"))
        {
          price = 78.90;
          discount = 0.35;//27.62
          newPrice = price - (price * discount) + 10;//61.28
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Platinum"))
      {
          price = 78.90;
          discount = 0.5;//39.45
          newPrice = price - (price * discount) + 10;  //49.45   
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Platinum"))
         {
          price = 78.90;
          discount = 0.5;//39.45
           newPrice = price - (price * discount) + 10; //49.45 
         }
        

         }
         
        else if(destination.equalsIgnoreCase("Ipoh"))
      {

        if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Gold")){
           price = 60.50;
           discount = 0.0;
           newPrice = price - (price * discount);//60.50
        }
        else if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Gold"))
        {
          price = 60.50;
          discount = 0.35;//21.18
          newPrice = price - (price * discount);//39.32
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Gold"))
      {
          price = 60.50;
          discount = 0.5;//30.25
          newPrice = price - (price * discount);//30.25
     
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Gold"))
         {
          price = 60.50;
          discount = 0.5;//30.25
          newPrice = price - (price * discount); //30.25
         }
         
         if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Platinum")){
           price = 60.50;
           discount = 0.0;
           newPrice = price - (price * discount) + 10;//70.50
        }
        else if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Platinum"))
        {
          price = 60.50;
          discount = 0.35;//21.18
          newPrice = price - (price * discount) + 10;//49.32
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Platinum"))
      {
          price = 60.50;
          discount = 0.5;//30.25
          newPrice = price - (price * discount) + 10;//40.25
     
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Platinum"))
         {
          price = 60.50;
          discount = 0.5;//30.25
          newPrice = price - (price * discount) + 10;  //40.25
         }
        

         }
         else if(destination.equalsIgnoreCase("Alor Setar"))
      {
           if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Gold")){
           price = 34.40;
           discount = 0.0;
           newPrice = price - (price * discount);//34.40
         }
          if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Gold"))
        {
          price = 34.40;
          discount = 0.35;//12.04
          newPrice = price - (price * discount);//22.36
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Gold"))
      {
          price = 34.40;
          discount = 0.5;//17.20
          newPrice = price - (price * discount);    //17.20 
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Gold"))
         {
          price = 34.40;
          discount = 0.5;//17.20
          newPrice = price - (price * discount);  //17.20
         }
         
         if(TypeOfTicket.equalsIgnoreCase("Normal") && TypeOfCoach.equalsIgnoreCase("Platinum")){
           price = 34.40;
           discount = 0.0;
           newPrice = price - (price * discount) + 10;//49.40
        }
        else if(TypeOfTicket.equalsIgnoreCase("Student") && TypeOfCoach.equalsIgnoreCase("Platinum"))
        {
          price = 34.40;
          discount = 0.35;//12.04
          newPrice = price - (price * discount) + 10;//32.36
         }   
           else if(TypeOfTicket.equalsIgnoreCase("Senior Citizen")&& TypeOfCoach.equalsIgnoreCase("Platinum"))
      {
          price = 34.40;
          discount = 0.5;//17.20
          newPrice = price - (price * discount) + 10;//18.20
     
      }
        else if(TypeOfTicket.equalsIgnoreCase("Child") && TypeOfCoach.equalsIgnoreCase("Platinum"))
         {
          price = 34.40;
          discount = 0.5;//17.20
          newPrice = price - (price * discount) + 10; //18.20 
         }
        

         }

         
         
         
         
         
         

         
         
          return newPrice;
         }
         
         
public String toString() 
{  
return ("\nName: " +getName()+ "\nIc Number: " +getIcNumber()+ "\nPhone Number: " +getPhoneNum()+"\nDestination: " +destination + "\nType of ticket: " +TypeOfTicket+ "\nType of coach: " +TypeOfCoach);
} 
  
}