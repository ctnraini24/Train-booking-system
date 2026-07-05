class A7XpressCityLine:
    def __init__(self, name='', ic_number='', phone_num='', destination='', TypeOfTicket='', TypeOfCoach='', Price=0.0):
        super().__init__(name, ic_number, phone_num)
        self.destination = destination
        self.TypeOfTicket = TypeOfTicket
        self.TypeOfCoach = TypeOfCoach
        self.Price = Price

    def set_a7_xpress_city_line(self, name, ic_number, phone_num, destination, TypeOfTicket, TypeOfCoach, Price):
        super().set_data(name, ic_number, phone_num)
        self.destination = destination
        self.TypeOfTicket = TypeOfTicket
        self.TypeOfCoach = TypeOfCoach
        self.Price = Price

    def set_price(self, Price):
        self.Price = Price

    def get_destination(self):
        return self.destination

    def get_type_of_ticket(self):
        return self.TypeOfTicket

    def get_type_of_coach(self):
        return self.TypeOfCoach

    def price(self, destination):
        discount = 1
        price = 0
        xtra_price = 0
        if destination.lower() == "kl sentral":
            if TypeOfTicket.lower() == "normal" and TypeOfCoac.lower() == "gold" :
                
                price = 78.90
                discount = 0.0
                newPrice = price - (price * discount)
                
            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "gold" :
                
                price = 78.90
                discount = 0.35
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "gold" :
                
                price = 78.90
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "gold" :
                
                price = 78.90
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Normal" and TypeOfCoach.lower() == "platinum" :
                
                price = 78.90
                discount = 0.0
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "platinum" :
                
                price = 78.90
                discount = 0.35
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "platinum" :
                
                price = 78.90
                discount = 0.5
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "platinum" :
                
                price = 78.90
                discount = 0.5
                newPrice = price - (price * discount) + 10

        elif destination.lower() == "ipoh":
            if TypeOfTicket.lower() == "normal" and TypeOfCoach.lower() == "gold" :
                
                price = 60.50
                discount = 0.0
                newPrice = price - (price * discount)
                
            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "gold" :
                
                price = 60.50
                discount = 0.35
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "gold" :
                
                price = 60.50
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "gold" :
                
                price = 60.50
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Normal" and TypeOfCoach.lower() == "platinum" :
                
                price = 60.50
                discount = 0.0
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "platinum" :
                
                price = 60.50
                discount = 0.35
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "platinum" :
                
                price = 60.50
                discount = 0.5
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "platinum" :
                
                price = 60.50
                discount = 0.5
                newPrice = price - (price * discount) + 10

        elif destination.lower() == "alor setar":
            if TypeOfTicket.lower() == "normal" and TypeOfCoach.lower() == "gold" :
                
                price = 34.40
                discount = 0.0
                newPrice = price - (price * discount)
                
            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "gold" :
                
                price = 34.40
                discount = 0.35
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "gold" :
                
                price = 34.40
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "gold" :
                
                price = 34.40
                discount = 0.5
                newPrice = price - (price * discount) 

            elif TypeOfTicket.lower() == "Normal" and TypeOfCoach.lower() == "platinum" :
                
                price = 34.40
                discount = 0.0
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Student" and TypeOfCoach.lower() == "platinum" :
                
                price = 34.40
                discount = 0.35
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Senior citizen" and TypeOfCoach.lower() == "platinum" :
                
                price = 34.40
                discount = 0.5
                newPrice = price - (price * discount) + 10

            elif TypeOfTicket.lower() == "Child" and TypeOfCoach.lower() == "platinum" :
                
                price = 34.40
                discount = 0.5
                newPrice = price - (price * discount) + 10
                
        #self.Price = (price * discount) + xtra_price
        return newPrice

    def __str__(self):
        return (f"Name: {self.get_name()}\nIc Number: {self.get_ic_number()}\nPhone Number: {self.get_phone_num()}\nDestination: {self.destination}\nType of ticket: {self.TypeOfTicket}\nType of coach: {self.TypeOfCoach}\nTotal Payment : RM {self.Price}")
