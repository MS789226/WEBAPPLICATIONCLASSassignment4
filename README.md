# WEBAPPLICATIONCLASSassignment4

# RESTful Client Integration with Spring RestTemplate

This Spring Boot application demonstrates how to consume external REST APIs using Spring's RestTemplate.

## API Used
- [JSONPlaceholder](https://jsonplaceholder.typicode.com) - A fake online REST API for testing and prototyping

## Features
- Consumes 5 endpoints from JSONPlaceholder
- Maps JSON responses to Java objects using Jackson
- Implements CRUD operations (simulated)
- Logs all requests and responses
- Returns data in JSON format

## Endpoints

### GET Endpoints
- `/api/posts` - Get all posts
- `/api/posts/{id}` - Get post by ID
- `/api/posts/{postId}/comments` - Get comments for a post
- `/api/users` - Get all users
- `/api/users/{id}` - Get user by ID

### CRUD Endpoints
- `POST /api/posts` - Create a new post
- `PUT /api/posts/{id}` - Update a post
- `DELETE /api/posts/{id}` - Delete a post

## How to Run

1. Clone the repository
2. Build the project: `mvn clean install`
3. Run the application: `mvn spring-boot:run`
4. Access the endpoints at `http://localhost:8080`

## Sample Request/Response

### Get all posts
Request
