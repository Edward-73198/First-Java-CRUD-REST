First Java CRUD REST
Student ID: 73198

Application Description
This project is a Spring Boot REST API that performs CRUD operations for customers.

A customer contains:

ID
First Name
Last Name
Email Address
The application exchanges data in JSON format and supports filtering customers by name.

Running the Application
Clone the repository:
git clone https://github.com/YOUR_USERNAME/First-Java-CRUD-REST.git
Open the project in IntelliJ IDEA.

Run:

FirstJavaCrudRestApplication
The application will start on:
http://localhost:8080
API Endpoints
Get All Customers
GET /api/customers
Get Customer By ID
GET /api/customers/{id}
Example:

GET /api/customers/1
Create Customer
POST /api/customers
Example JSON:

{
"firstName": "Tom",
"lastName": "Brown",
"email": "tom@test.com"
}
Update Customer
PUT /api/customers/{id}
Example:

{
"firstName": "John",
"lastName": "Updated",
"email": "updated@test.com"
}
Delete Customer
DELETE /api/customers/{id}
Filter Customers
GET /api/customers?name=John
Application Information
GET /api/info
Customer Statistics
GET /api/customers/statistics
HTTP Status Codes
The API uses:

200 OK
201 Created
204 No Content
400 Bad Request
404 Not Found
Documentation
Screenshots of the application and API testing are available in the doc directory.

Pull Requests
Partner Pull Request: Collaboration Contribution by Runako Mapfungautsi 73414S 

Add link after merge
My Pull Request to partner repository:

Add link after merge
