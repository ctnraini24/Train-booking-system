import tkinter as tk
from tkinter import messagebox

class bookingTicket:
    def __init__(self, name, ic, phone, destination, ticket, coach):
        self.name = name
        self.ic = ic
        self.phone = phone
        self.destination = destination
        self.ticket = ticket
        self.coach = coach

    def price(self, destination):
        if destination == 'A':
            return 34.40
        elif destination == 'B':
            return 60.50
        elif destination == 'C':
            return 78.90
        else:
            return 0

    def __str__(self):
        return "\nName: " + self.name + "\nIC: " + self.ic + "\nPhone: " + self.phone + "\nDestination: " + self.destination + "\nTicket Type: " + self.ticket + "\nCoach Type: " + self.coach + "\nPrice: RM " + str(self.price(self.destination))

def main():

     num = int(input("Please enter number of pax for booking the ticket: "))
     a7x = []
     count_student = 0
     count_senior = 0
     count_child = 0
     total_price = 0
     for i in range(num):
        name = input("Please Enter Your Name: ")
        ic = input("Please Enter Your Identity Card Number: ")
        phone = input("Please Enter Your Phone Number: ")
        print("DESTINATION : \tA-ALOR SETAR  B-IPOH  C-KL SENTRAL \nPRICE (RM): \t\t34.40\t\t 60.50\t\t 78.90")
        destination = input("Please choose your destination: ")
        ticket = input("Type of Ticket (A-Normal | B-Student | C-Senior Citizen(60 and above)) | D-Child : ")
        coach = input("Type of Coach: G-Gold/ P-Platinum: ")
        a7x_obj = bookingTicket(name, ic, phone, destination, ticket, coach)
        ticket_price = a7x_obj.price(destination)
        a7x.append(a7x_obj)
        total_price += ticket_price



        if ticket == 'B':
            count_student += 1
        elif ticket == 'C':
            count_senior += 1
        elif ticket == 'D':
            count_child += 1

        ticket_price = a7x_obj.price(destination,ticket,coach)
        a7x.append(a7x_obj)
        total_price += ticket_price





        try:
         with open("TicketReceipts.txt", "w") as file:
          for i in range(num):

              
            file.write("\n\n------------------------------------------------------------\n\n")
            
            file.write("THANK YOU FOR USING A7XPRESS CITYLINE. HAVE A SAFE JOURNEY")
            
            file.write(str(a7x[i]))
            file.write("\n\n------------------------------------------------------------\n\n")
            file.write("\nNumber of pax: "+str(num))
            file.write("\nName: "+str(name))
            file.write("\nNumber of Student Tickets: "+str(count_student))
            file.write("\nNumber of Senior Citizen Tickets: "+str(count_senior))
            file.write("\nNumber of Child Tickets: "+str(count_child))
            file.write("\nTotal Price: RM "+str(total_price))

        except Exception as e:
             print(e)


main()
    
    
     
                



   
    
