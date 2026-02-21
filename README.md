Project Overview

This project implements a financial microservice that enables automated retirement savings through expense-based micro-investments.

The system processes expense transactions, applies temporal financial constraints, and calculates long-term investment returns using two investment options: NPS and an Index Fund. It also supports inflation-adjusted projections and NPS tax benefit calculations.

The application is built using Spring Boot and follows a layered architecture to maintain clarity, scalability, and separation of concerns. The service is fully containerized using Docker and runs on port 5477 as required.

Architecture

The application follows a layered design:

Controller → Service → Model / DTO → Utility

Controller: Exposes REST APIs.

Service: Contains core business and financial logic.

Model: Represents domain entities.

DTO: Defines request and response contracts.

Utility: Provides reusable helper functions.

This structure ensures clean responsibility boundaries and makes the system easier to test and maintain.

Tech Stack

Java 17

Spring Boot 3

Maven

Docker

JUnit 5

Lombok

Running the Application Locally
Clone the repository
git clone https://github.com/bhageshdhoopad7-source/BlackRock-Challenge.git
cd BlackRock-Challenge
Build the project
mvn clean package
Run the application
mvn spring-boot:run

The application will start on:

http://localhost:5477
Running with Docker
Build the Docker image
docker build -t blk-hacking-ind-bhagesh .
Run the container
docker run -d -p 5477:5477 blk-hacking-ind-bhagesh

The service will be accessible at:

http://localhost:5477
API Endpoints
Parse Transactions

POST /blackrock/challenge/v1/transactions:parse

Validate Transactions

POST /blackrock/challenge/v1/transactions:validator

Apply Temporal Constraints

POST /blackrock/challenge/v1/transactions:filter

Calculate NPS Returns

POST /blackrock/challenge/v1/returns:nps

Calculate Index Fund Returns

POST /blackrock/challenge/v1/returns:index

Performance Metrics

GET /blackrock/challenge/v1/performance

Core Algorithms and Logic

Parsing: Linear transformation to compute ceiling and remanent.

Validation: Hash-based duplicate detection using a set for O(1) checks.

Q Period: Latest-start override rule.

P Period: Additive accumulation of extra amounts.

K Period: Range-based aggregation of remanent values.

Returns: Compound interest calculation with inflation adjustment.

Tax: Progressive slab-based tax simulation for NPS benefit.

The processing order strictly follows the specification:
Ceiling → Q override → P addition → K grouping → Returns calculation.

Testing

Unit tests are located under:

src/test/java

To execute tests:

mvn test

The tests focus on validating financial correctness and core business logic.

Project Structure
src/main/java/com/bhagesh/blackrock/blk_hacking_ind_bhagesh/
├── controller/
├── service/
├── model/
├── dto/
├── util/
├── config/

Dockerfile
pom.xml
README.md
Performance Considerations

The implementation ensures:

Deterministic processing order

Inclusive date handling

Service-layer isolation for testability

Containerized deployment for portability

Possible future improvements include:

Sweep-line optimization for large temporal datasets

Prefix-sum optimization for K-period aggregation

Parallel processing for high-volume workloads

Expanded integration testing

Submission Notes

This implementation adheres strictly to the challenge requirements.
The focus has been on correctness, clean structure, and production-ready deployment.
