# CRM Backend API - Quick Reference

## Base URL
```
http://localhost:8080
```

---

## 📋 All Endpoints Summary

### 🔐 Authentication (No Auth Required)
```
POST   /auth/register          Register new user
POST   /auth/login             Login and get JWT token
```

### 👥 Customers (ADMIN, USER)
```
GET    /api/customers          Get all customers
POST   /api/customers          Create customer
PUT    /api/customers/{id}     Update customer
DELETE /api/customers/{id}     Delete customer (ADMIN only)
```

### 🎯 Leads (ADMIN, USER)
```
GET    /api/leads              Get all leads
GET    /api/leads/{id}         Get lead by ID
POST   /api/leads              Create lead
PUT    /api/leads/{id}         Update lead
DELETE /api/leads/{id}         Delete lead
```

### ✅ Follow-up Tasks (ADMIN, USER)
```
GET    /api/followups          Get all tasks
POST   /api/followups          Create task
DELETE /api/followups/{id}     Delete task (ADMIN only)
GET    /api/followups/debug    Debug authentication
```

### 📊 Dashboard (ADMIN, USER)
```
GET    /api/dashboard          Get dashboard stats
GET    /api/dashboard/summary  Get summary counts
```

### 👤 Users (ADMIN, MANAGER)
```
GET    /users                  Get all users
GET    /users?role={ROLE}      Get users by role
```

### 🔧 Admin - User Management (ADMIN only)
```
POST   /admin/users/assign-manager              Assign manager to user
POST   /admin/users/{managerUsername}/assign    Assign user to manager
POST   /admin/users/create-team                 Create team
```

### 🏢 Admin - Team Management (ADMIN only)
```
GET    /admin/teams            Get all teams
GET    /admin/teams/{id}       Get team by ID
PUT    /admin/teams/{id}       Update team
DELETE /admin/teams/{id}       Delete team
```

### 🧪 Test Endpoints
```
GET    /admin/dashboard        Admin dashboard test
GET    /manager/dashboard      Manager dashboard test
```

---

## 🔑 Roles & Permissions

| Role | Permissions |
|------|-------------|
| **ADMIN** | Full access to all endpoints |
| **MANAGER** | View users, manage own team resources |
| **USER** | Manage customers, leads, follow-ups (own data) |

---

## 📝 Sample Request Bodies

### Register User
```json
{
  "username": "testuser",
  "password": "password123",
  "email": "test@example.com",
  "role": "USER",
  "teamName": "Sales Team"
}
```

### Login
```json
{
  "username": "testuser",
  "password": "password123"
}
```

### Create Customer
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "phone": "+1234567890",
  "company": "Acme Corp",
  "address": "123 Main St"
}
```

### Create Lead
```json
{
  "name": "Jane Smith",
  "email": "jane@example.com",
  "phone": "+9876543210",
  "company": "Tech Solutions",
  "status": "NEW",
  "source": "Website"
}
```

### Create Follow-up Task
```json
{
  "title": "Call customer",
  "description": "Follow up on proposal"
}
```

### Create Team
```json
{
  "managerUsername": "manager1",
  "userUsernames": ["user1", "user2"],
  "teamName": "Sales Team Alpha",
  "description": "North region sales"
}
```

### Assign Manager
```json
{
  "userUsername": "user1",
  "managerUsername": "manager1"
}
```

### Update Team
```json
{
  "name": "Updated Team Name",
  "description": "Updated description"
}
```

---

## 🚀 Quick Start Testing

1. **Import Collection**: `CRM_Backend_Postman_Collection.json`
2. **Register Admin**:
   ```json
   POST /auth/register
   {
     "username": "admin",
     "password": "admin123",
     "email": "admin@example.com",
     "role": "ADMIN"
   }
   ```
3. **Login**:
   ```json
   POST /auth/login
   {
     "username": "admin",
     "password": "admin123"
   }
   ```
4. **Token Auto-saved** - Now test any endpoint!

---

## ⚠️ Common HTTP Status Codes

| Code | Meaning | Common Cause |
|------|---------|--------------|
| 200 | OK | Request successful |
| 201 | Created | Resource created successfully |
| 204 | No Content | Delete successful |
| 400 | Bad Request | Invalid request body/parameters |
| 401 | Unauthorized | Missing or invalid JWT token |
| 403 | Forbidden | Insufficient permissions |
| 404 | Not Found | Resource doesn't exist |
| 500 | Server Error | Check server logs |

---

## 💡 Testing Tips

- **JWT Token**: Automatically saved after login
- **Authorization**: Collection uses Bearer Token with `{{jwt_token}}`
- **Variables**: `{{base_url}}` and `{{jwt_token}}`
- **Test Different Roles**: Login with ADMIN, MANAGER, USER to test permissions
- **Check Server**: Ensure Spring Boot app is running on port 8080

---

## 📦 Total Endpoints: 35

- Authentication: 2
- Customers: 4
- Leads: 5
- Follow-ups: 4
- Dashboard: 2
- Users: 2
- Admin User Management: 3
- Admin Team Management: 4
- Test Endpoints: 2

---

## 🔗 Files Included

1. **CRM_Backend_Postman_Collection.json** - Import this into Postman
2. **POSTMAN_TESTING_GUIDE.md** - Detailed testing guide
3. **API_ENDPOINTS_QUICK_REFERENCE.md** - This quick reference

---

**Ready to test? Import the collection and start with authentication! 🎯**
