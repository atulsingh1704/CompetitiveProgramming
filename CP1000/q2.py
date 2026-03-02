import calendar

def print_months_of_year(year):
    print(f"Displaying all months of the year {year}:")
    for month in range(1, 10):
        print(calendar.month_name[month])

year_input = int(input("Enter the year: "))
print_months_of_year(year_input)