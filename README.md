\# ShoeStore CRUD Application



\*\*Developer:\*\* Anthony Feliciani  

\*\*Course:\*\* CMPSC 221



\## Project Overview



This project extends the Week 14 ShoeStore web application by integrating an Apache Derby database and implementing administrative product management with full CRUD functionality.



\## Technologies Used



\- Java

\- IntelliJ IDEA

\- Apache Tomcat 10.1

\- Apache Derby

\- Maven

\- Flyway

\- Jakarta Servlets

\- JSP and JSTL

\- Bootstrap



\## Running the Application



1\. Clone this GitHub repository.

2\. Open the project in IntelliJ IDEA as a Maven project.

3\. Configure Java JDK 17 or 21.

4\. Allow Maven to load all required dependencies.

5\. Create a local Apache Tomcat 10.1 server configuration.

6\. Deploy the ShoeStore WAR exploded artifact.

7\. Set the application context to `/shoestore`.

8\. Add the environment variable `SHOESTORE\_PASSWORD` with a password of your choice.

9\. Start Tomcat.

10\. Navigate to `http://localhost:8080/shoestore/`.



\## Admin Login



\- Username: `admin`

\- Password: The value configured in the `SHOESTORE\_PASSWORD` environment variable.



\## Product Management



The administrator can create, read, update, and delete products using HTTP POST forms.



The application includes the following JSP pages:



\- `product\_create.jsp`

\- `product\_read.jsp`

\- `product\_update.jsp`

\- `product\_delete.jsp`



Each operation is handled by a corresponding Java servlet.



\## Database Structure



The Derby database contains a `Product` table with the following columns:



| Column | Data Type |

|---|---|

| product\_id | INT, auto-generated primary key |

| product\_name | VARCHAR(20) |

| product\_description | VARCHAR(50) |

| product\_color | VARCHAR(50) |

| product\_size | DECIMAL(10,2) |

| product\_price | DECIMAL(10,2) |



\## Database Initialization



The database is automatically created in the user's home directory when the database connection is first initialized.



Flyway executes the following SQL migrations:



\- `V1\_\_Create\_SS\_Customer.sql`

\- `V2\_\_Create\_SS\_Product.sql`

\- `V3\_\_Rename\_Product.sql`



The existing ShoeStore migrations were retained, with an additional migration to rename the product table to meet the assignment requirements.



No manual database creation is required.



\## Testing



The following functionality was successfully tested locally:



\- Administrator authentication

\- Product creation

\- Product retrieval

\- Product updates

\- Product deletion

\- Database persistence after server restart

\- Fresh database initialization

\- Unauthorized access redirection



\## Repository



https://github.com/anthonyfel1038/ShoeStoreCRUD

