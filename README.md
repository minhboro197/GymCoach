GYMCOACH

A cloud-native fitness and nutrition tracking web application built on AWS. GymCoach enables users to schedule workouts, log daily meals and physique check-in photos, analyze workout volume by muscle group, and visualize body composition progress over time.

PROJECT LINKS & DEMO ACCOUNTS

• Video Walkthrough: <https://www.youtube.com/watch?v=Ia1ZYI3sWvw>

• Backend Repository: <https://github.com/minhboro197/GymCoach>

• Frontend Repository: <https://github.com/minhboro197/GymCoach-FrontEnd>

1. KEY FEATURES

• Interactive Workout Calendar: Schedule and review daily workout assignments in monthly or weekly views with custom sets, reps, and weights.

• Muscle Group Analytics: Select specific muscle groups on an interactive anatomical figure to inspect targeted exercises and total training volume.

• Body Composition Tracking: Log height, weight, body fat percentage, and muscle mass, visualized through weekly and monthly progress graphs.

• Daily Meal & Physique Logs: Upload meal and body-check photos directly to cloud storage for daily tracking and review.

2. ARCHITECTURE & TECH STACK

<img width="911" height="375" alt="gymcoach-relationships" src="https://github.com/user-attachments/assets/9cbc180c-ad1f-4766-a3e2-3c87743c0af5" />
Figure 1: PostgreSQL relationship

<img width="911" height="375" alt="gymcoach-relationships-2 png" src="https://github.com/user-attachments/assets/785f8f8b-a43c-4405-b3ec-1e86e24984fb" />

Figure 2: Mongodb relationship

GymCoach uses a hybrid cloud architecture combining containerized microservices on Amazon ECS (AWS Fargate) with event-driven serverless endpoints on AWS Lambda.

• Frontend: React, Vite, and Tailwind CSS deployed on ECS Fargate (port 5173); uploads media to Amazon S3 via presigned URLs.

• API Gateway & Service Discovery: Custom Spring Cloud Gateway (port 9000) routes requests dynamically via HashiCorp Consul (v1.15.4, port 8500).

• Core Microservices: Java microservices on ECS Fargate—User-Service (HTTP 8083, gRPC 9093) and Workout-Service (HTTP 8082, gRPC 9092)—communicating internally over gRPC.

• Serverless APIs: AWS API Gateway and AWS Lambda (Python / Boto3) handling daily log routes (/daily-record, /meals, /body-check, /workouts, /history) and exercise catalog routes (/exercise, /admin-upload).

• Databases & Storage: Amazon RDS (PostgreSQL), Amazon DynamoDB, and Amazon S3.

3. HYBRID DATA MODEL

• Amazon RDS (PostgreSQL): Stores structured relational entities—User, BodyMetric (1:1 with User), Workout, Workout_Items (sets, reps, weight), and Assignment (scheduled dates).

• Amazon DynamoDB (DailyRecords Table): Uses user_email (String) as Partition Key and date (String) as Sort Key to aggregate daily workout_ids, meals, and bodychecks (with timestamps, S3 image URLs, and AI evaluation metadata).

• Amazon DynamoDB (Exercises Table): Uses id (String) as Partition Key and target_muscles (String) as Sort Key to store global exercise definitions, instructions, and media links.

• Amazon S3 (gymcoach-bucket): Stores static assets, meal uploads, and physique check-in images with CORS enabled for direct browser PUT and GET requests.

4. AWS DEPLOYMENT SUMMARY

<img width="410" height="431" alt="gymcoach-aws" src="https://github.com/user-attachments/assets/3d1e0d9f-ce6b-48a2-94f6-2db86fb1523c" />

Figure 3: AWS Architecture

1\. Databases & Storage: Launch a PostgreSQL instance (db.t3.micro) on Amazon RDS with public access and appropriate VPC security group rules; create the gymcoach-bucket S3 bucket with public read/put policies and CORS rules; and create the DailyRecords and Exercises DynamoDB tables.

2\. Serverless Routes: Deploy daily-records-function and exercise-route-function to AWS Lambda with DynamoDB access permissions, and configure REST endpoints in Amazon API Gateway with Lambda Proxy Integration and CORS enabled.

3\. ECS Fargate Cluster: Pull and push container images (consul, api-gateway, user-service, workout-service, gymcoach-front) to Amazon ECR, create Fargate task definitions (0.25 vCPU, 0.5 GB memory), launch Gymcoach-consul first to obtain its task IP address, pass that IP as an environment variable to the gateway and microservices, and launch the remaining services.
