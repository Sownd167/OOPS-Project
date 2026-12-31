**BANKING_APPLICATION**
- This project is about a command-line Banking System to monitor our funds.
- Tech stacks:
 1. JAVA 
 2. Object-Oriented Programming concepts in JAVA
 3. Java Database Connectivity
 4. MySQL
- Table details :
  1. Credentials - store the user's credentials
  2. Customerdata - stores the personal details of the customer
  3. Bankdata - stores the details of the Bank
  4. Accountdata - stores the Account details
- The details of each class is as follows:
   + **Customer.java**: This class holds the personal details of the User (Customer).
   + **Bank.java**: The details of the Bank is present in this Class.
   + **AccountDetails.java**: This class holds the Account details of each User (Customer).
   + **Main.java**: This class is the entry point of the system which will be showing the interface to get the user input and connect our system with the Database using Java Database Connectivity.
   + **DatabaseConnectivity.java**: In this class we connect our Application to MySQL Database using Java Database Connectivity
   + **LoginFunctionality.java**: The Signup for new users and login for the existing users is handled in this class.

## Argon2 Hashing Algorithm ##
### Password is stored in Hash form and they are secured as Argon2 Hashing Algorithm is used ###
The following jar files are downloaded and added in the class path
1. argon2-jvm-2.12.jar (Contains the native C binaries for Windows, Linux, and macOS)
2. argon2-jvm-nolibs-2.12.jar (Contains the core Java wrapper classes)
3. jna-5.19.1.jar (Java Native Access, required at runtime to bridge Java and the C binaries)

So the flow will be,
**Call a method which is present in argon2-jvm-nolibs -> Java Native Access will produce a bridge -> Call that respective C implementation of that method present in argon2-jvm**
