\# Online Reservation System (Java)



A desktop train reservation system built with Java Swing, JDBC and MySQL, as part of the Oasis Infobyte Java Development internship (Task 1).



\## Features

\- Login with username and password (access denied for invalid credentials)

\- Book a ticket: train name fills in automatically from the train number

\- A unique PNR is generated for every booking, with a confirmation dialog

\- Cancel a ticket: fetch booking details by PNR, then confirm before deleting

\- Input validation: no empty fields, numeric train number, valid date (yyyy-MM-dd)



\## Tech used

Java, Swing, JDBC (PreparedStatement), MySQL



\## How to run

1\. Run `database.sql` in MySQL Workbench to create the database and sample data.

2\. Create a Java project in Eclipse, add the .java files and the MySQL Connector/J jar to the build path.

3\. Open `DBConnection.java` and replace `your\_username` and `your\_password` with your own MySQL login.

4\. Run `LoginFrame.java`.

5\. Sample login: username `admin`, password `admin123`.



\## Screenshots

!\[Login](login.png)

!\[Booking](booking.png)

!\[Confirmation](confirmation.png)

!\[Cancel](cancel.png)

![Validation](validation.png)



\## Note

Passwords are stored as plain text in this demo project. A real application should hash them (for example with BCrypt).

