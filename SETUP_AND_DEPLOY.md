# Setup And Deploy Instructions

This file contains complete run instructions for both Windows and Zorin, plus GitHub push steps.

## 1. Prerequisites

### Windows
- Java 21 (Temurin)
- Maven 3.9+
- Git

Verify:
```powershell
java -version
mvn -version
git --version
```

### Zorin (Ubuntu-based Linux)
Install:
```bash
sudo apt update
sudo apt install -y openjdk-21-jdk maven git
```

Verify:
```bash
java -version
mvn -version
git --version
```

## 2. Run The Project

From project root:

### Windows (PowerShell)
```powershell
cd "C:\Users\hp\OneDrive\Desktop\jumbotail"
mvn test
mvn spring-boot:run
```

### Zorin (Bash)
```bash
cd /path/to/jumbotail
mvn test
mvn spring-boot:run
```

App runs on:
- `http://localhost:8080`

## 3. API Verification

### Endpoint 1: nearest warehouse
```bash
curl "http://localhost:8080/api/v1/warehouse/nearest?sellerId=1&productId=1"
```

### Endpoint 2: shipping charge
```bash
curl "http://localhost:8080/api/v1/shipping-charge?warehouseId=1&customerId=1&deliverySpeed=standard&weightKg=3"
```

### Endpoint 3: end-to-end calculate
```bash
curl -X POST "http://localhost:8080/api/v1/shipping-charge/calculate" \
  -H "Content-Type: application/json" \
  -d '{
    "sellerId": 2,
    "customerId": 2,
    "deliverySpeed": "express",
    "items": [
      { "productId": 2, "quantity": 1 },
      { "productId": 3, "quantity": 1 }
    ]
  }'
```

## 4. Submission Files

Submit the full project folder including:
- `src/`
- `pom.xml`
- `README.md`
- `sample-requests.http`
- `docs/ASSUMPTIONS_AND_BONUS.md`
- `docs/SUBMISSION_GUIDE.md`
- `docs/INTERVIEW_TALKING_POINTS.md`
- `SETUP_AND_DEPLOY.md`

## 5. Push To GitHub

Run these from project root after creating an empty GitHub repo:

```bash
git init
git add .
git commit -m "Complete Jumbotail shipping estimator assignment"
git branch -M main
git remote add origin <YOUR_GITHUB_REPO_URL>
git push -u origin main
```

Example repo URL formats:
- HTTPS: `https://github.com/<username>/<repo>.git`
- SSH: `git@github.com:<username>/<repo>.git`

## 6. If Push Fails (Auth)

### HTTPS with personal access token
- Use GitHub username as username.
- Use PAT as password/token.

### Or use GitHub CLI
```bash
gh auth login
gh repo create <repo-name> --public --source=. --remote=origin --push
```
