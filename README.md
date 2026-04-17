# User Asynchronous Service Demo
## Description
The purpose of this application is to demonstrate what an asynchronous service would look like structurally. A user would use this service to bulk write accounts/users (insert, update, delete) asynchronously through an endpoint and then check the status of the request via a diffrent endpoint.    

The clear callout is that the business case is not to be taken seriously. In the real world, creating users need to be instantaneous and synchronous The domain was chosen because the contract is easy to demonstrate.
  
At this point, the program isn't fully functional. It's just the illustrate the structure of said asynchronous service. Please see the section on Working towards MVP for more details on what is needed.

## Getting Started
To run the program, run:
~~~
./mvnw spring-boot:run
~~~
To see the swagger api endpoints, go to:
~~~
localhost:8080/swagger-ui/index.html
~~~

## Workflow
1. A batch request comes in with various insert, updates, and deletes at the endpoint:
~~~
/bulkWriteUsers
~~~
An example is:
~~~
[
  {"action": "UPDATE", "id": 2, "email": "han_solo@holo.net", "firstName": "Han", "lastName": "Solo"},
  {"action": "INSERT","email": "kylo_ren@holo.net", "firstName": "Ben", "lastName": "Solo"},
  {"action": "DELETE", "id": 3}
]
~~~
2. A uuid is generated to represent the batch request and is returned the user immediately. The rest of the program is ran in the background.
3. The batch request and uuid is inserted into a table that tracks the request.
4. The batch request is validated internally, such as whether the email is valid or a name is valid. The request table is marked that it is validating. If the validations fail, the requests table is updated with the corresponding errors and the status that the validations have failed and the program exits.
5. The batch request is validated against a current snapshot of the data. The request table is updated ith the corresponding errors and the status that the validations have failed and the program exits.
6. The batch request is written into the User table. Before writing, the request table is updated with the status that it is writing. After the writing is successful, the request is updated with the status that the request has succeeded.
7. The user at any time can check the status of the request at the following endpoint:
~~~
/getStatus
~~~

## Work towards MVP
In order for this to be MVP the following needs to be done:
1. Connect database to store data
2. Add more validators. Only two validators are created at this time.
2. Create extensive logging
3. Create extensive exception handling
4. Write extensive unit and integration tests