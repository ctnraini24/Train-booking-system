class Ticket:
    def __init__(self, name='', ic_number='', phone_num=''):
        self.name = name
        self.ic_number = ic_number
        self.phone_num = phone_num

    def set_data(self, name, ic_number, phone_num):
        self.name = name
        self.ic_number = ic_number
        self.phone_num = phone_num

    def get_name(self):
        return self.name

    def get_ic_number(self):
        return self.ic_number

    def get_phone_num(self):
        return self.phone_num
