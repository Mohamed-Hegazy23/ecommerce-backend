# E-Commerce Backend Project

## What is this?
A backend web application I built using Java Servlets and JSP.
It handles user login, products, reviews, and uses Redis for caching.

## Technologies I used
- Java Servlets + JSP
- MySQL for the database
- Redis for caching and sessions
- JWT for stateless authentication

## Project Structure
- controller/ → handles all HTTP requests
- service/    → business logic and Redis
- dao/        → database queries
- model/      → Product class
- filter/     → AuthFilter for security
- util/       → database connection

## Features
- Sign up and sign in (JWT and Session)
- View, add, delete products
- Product details with reviews
- Admin role with restricted access
- Rate limiting (max 5 requests per 10 seconds)
- Redis caching for faster product loading

## How to run
1. Start MySQL and create the database
2. Start Redis on localhost:6379
3. Deploy on Tomcat
4. Open browser at http://localhost:8080
