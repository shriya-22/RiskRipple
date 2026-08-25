# RiskRipple

## AI-Powered Business Risk Monitor

RiskRipple is a Java-based business risk monitoring system that analyzes business events, detects risk signals, calculates a rule-based risk score, and uses a K-Nearest Neighbors (KNN) machine-learning prototype to predict overall business risk.

The goal of RiskRipple is to identify how individual business events can create potential downstream risks across different areas of a business.

## Key Features

- Add business events
- Categorize business risks
- Assign severity levels from 1-10
- Store and view business events
- Calculate overall risk score
- Determine risk level
- Detect business risk signals
- Identify possible risk ripple relationships
- Generate recommendations
- AI/ML-based risk prediction using KNN
- Display AI prediction confidence
- Clear stored events

## AI/ML Component

RiskRipple includes a K-Nearest Neighbors (KNN) machine-learning prototype.

The model uses a built-in labeled demonstration dataset containing 54 training examples.

For a new business event, the model considers:

- Risk category
- Severity level

The KNN model then predicts a risk level such as:

- LOW
- MEDIUM
- HIGH

Example AI output:

AI MODEL : K-NEAREST NEIGHBORS (KNN)

Training examples used: 54

Event #1 -> AI predicted risk: MEDIUM

AI OVERALL PREDICTION : MEDIUM

AI PREDICTION CONFIDENCE : 100%

The AI component is designed as a machine-learning prototype using a built-in demonstration dataset rather than real-world production business data.

## Risk Analysis

RiskRipple combines two approaches:

### 1. Rule-Based Risk Engine

The rule-based engine calculates:

- Average severity
- Risk score
- Risk level
- Business risk signals
- Possible ripple relationships
- Recommendations

### 2. AI/ML Engine

The KNN model provides:

- AI risk prediction
- Prediction confidence
- Event-level predictions

This combination allows RiskRipple to compare deterministic business rules with a machine-learning prediction.

## System Flow

Business Event
↓
Risk Category + Severity
↓
Rule-Based Risk Engine
↓
Risk Score + Risk Level
↓
KNN Machine-Learning Model
↓
AI Risk Prediction + Confidence
↓
Risk Ripple Analysis
↓
Recommendation

## Example Risk Ripple

A business event can potentially create a chain of related risks:

Supplier Delay
↓
Material Shortage
↓
Production Slowdown
↓
Sales Impact
↓
Financial Risk

This represents the core idea behind the RiskRipple concept: one business event can create secondary effects across different business areas.

## Example Input

Event description:

Sales decreased by 15%

Risk category:

Finance

Severity:

6/10

## Example Output

RISK SCORE : 60/100

RISK LEVEL : MEDIUM

ALERT: RISK REQUIRES MONITORING

AI MODEL : K-NEAREST NEIGHBORS (KNN)

Training examples used: 54

AI OVERALL PREDICTION : MEDIUM

AI PREDICTION CONFIDENCE : 100%

## Technologies Used

- Java
- Object-Oriented Programming
- K-Nearest Neighbors (KNN)
- Machine Learning concepts
- VS Code
- Git
- GitHub

## Project Structure

RiskRipple/
│
├── RiskRipple.java
├── README.md
└── .gitignore

Compiled `.class` files are excluded from the GitHub repository using `.gitignore`.

## How to Run

### 1. Open the project folder

Open the RiskRipple folder in VS Code.

### 2. Compile the program

```bash
javac RiskRipple.java