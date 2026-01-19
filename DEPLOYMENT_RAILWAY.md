# Railway Deployment Guide - Student Management System

## 🚂 Deploy to Railway in 15 Minutes

### **Prerequisites**
- GitHub account
- Railway account (sign up at https://railway.app)
- Your Spring Boot application ready

---

## **Step 1: Prepare Your Application**

### 1.1 Update `application.properties`

Replace the current properties with environment variable placeholders:

```properties
# Database Configuration (Railway MySQL)
spring.datasource.url=${DATABASE_URL}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT Configuration
app.jwtSecret=${JWT_SECRET}
app.jwtExpirationMs=86400000

# Server
server.port=${PORT:8080}
```

### 1.2 Create `.gitignore` (if not exists)
```
target/
*.class
.DS_Store
application-local.properties
```

---

## **Step 2: Push to GitHub**

```bash
cd "c:\Users\HP\Desktop\Antigravity\student management"
git init
git add .
git commit -m "Initial commit - Student Management System"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/student-management-system.git
git push -u origin main
```

---

## **Step 3: Deploy on Railway**

### 3.1 Create New Project
1. Go to https://railway.app
2. Click **"New Project"**
3. Select **"Deploy from GitHub repo"**
4. Authorize Railway to access your GitHub
5. Select your `student-management-system` repository

### 3.2 Add MySQL Database
1. In your Railway project, click **"+ New"**
2. Select **"Database"** → **"MySQL"**
3. Railway will create and configure MySQL automatically

### 3.3 Configure Environment Variables
1. Click on your **Spring Boot service**
2. Go to **"Variables"** tab
3. Add the following variables:

**Click "Add Variable"** and set:
```
DATABASE_URL = mysql://root:{MYSQL_PASSWORD}@{MYSQL_HOST}:{MYSQL_PORT}/railway
JWT_SECRET = your-super-secret-jwt-key-change-this-to-something-secure-and-long
```

Railway automatically provides `MYSQL_PASSWORD`, `MYSQL_HOST`, `MYSQL_PORT` - you can reference them.

**Or use Railway's reference syntax:**
```
DATABASE_URL = mysql://root:${{MySQL.MYSQL_PASSWORD}}@${{MySQL.MYSQL_HOST}}:${{MySQL.MYSQL_PORT}}/railway
JWT_SECRET = SecretKeyToGenJ3TsT0k3nStudentM4n4g3mentSyst3mShouldBeLongEnough
```

### 3.4 Deploy
Railway will automatically:
- Detect it's a Maven project
- Run `mvn package`
- Start the application
- Give you a public URL

---

## **Step 4: Get Your Public URL**

1. Click on your Spring Boot service
2. Go to **"Settings"**
3. Scroll to **"Networking"**
4. Click **"Generate Domain"**
5. You'll get: `https://student-management-system-production.up.railway.app`

---

## **Step 5: Test Your Deployment**

Use Postman with your Railway URL:

**Register Admin:**
```
POST https://your-app.up.railway.app/api/auth/register
{
    "username": "admin",
    "email": "admin@example.com",
    "password": "password123",
    "role": ["admin"]
}
```

**Login:**
```
POST https://your-app.up.railway.app/api/auth/login
{
    "username": "admin",
    "password": "password123"
}
```

---

## **Step 6: Monitor Your Application**

Railway provides:
- **Logs**: Real-time application logs
- **Metrics**: CPU, Memory, Network usage
- **Deployments**: History of all deployments

---

## **Important Notes**

### **Pricing**
- **Free Trial**: $5 credit to start
- **Hobby Plan**: $5/month + usage
- **Pro Plan**: $20/month + usage

### **Auto-Deploy**
Every time you push to GitHub, Railway automatically rebuilds and redeploys!

### **Database Backups**
Railway doesn't auto-backup on free tier. For production:
- Use Railway Pro plan
- Or connect external MySQL (like PlanetScale, AWS RDS)

---

## **Troubleshooting**

### Application won't start?
- Check logs in Railway dashboard
- Verify DATABASE_URL format
- Ensure JWT_SECRET is set

### Database connection failed?
- Verify MySQL service is running
- Check if `allowPublicKeyRetrieval=true` is in DATABASE_URL:
  ```
  DATABASE_URL=mysql://root:password@host:3306/railway?allowPublicKeyRetrieval=true
  ```

### Build failed?
- Check `pom.xml` is valid
- Ensure Java 17 is specified in `pom.xml`:
  ```xml
  <properties>
      <java.version>17</java.version>
  </properties>
  ```

---

## **Next Steps After Deployment**

1. ✅ Update Postman collection with Railway URL
2. ✅ Share the URL with users
3. ✅ Set up a custom domain (optional)
4. ✅ Enable HTTPS (Railway does this automatically)
5. ✅ Monitor usage and logs regularly

---

**🎉 Congratulations!** Your Student Management System is now live on the internet!
