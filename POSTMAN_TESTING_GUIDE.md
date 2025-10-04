# CRM Backend API - Postman Testing Guide

## Overview
This guide provides complete instructions for testing all endpoints in the CRM Backend application using Postman.

## Setup Instructions

### 1. Import the Collection
1. Open Postman
2. Click **Import** button (top left)
3. Select the file: `CRM_Backend_Postman_Collection.json`
4. The collection will be imported with all endpoints organized by category

### 2. Configure Environment Variables
The collection uses two variables:
- **base_url**: Default is `http://localhost:8080` (change if your server runs on a different port)
- **jwt_token**: Automatically populated after login

To modify the base URL:
1. Click on the collection name
2. Go to **Variables** tab
3. Update the `base_url` value if needed

### 3. Start Your Application
Ensure your Spring Boot application is running:
```bash
./mvnw spring-boot:run
```
Or run it from your IDE.

---

## Testing Workflow

### Step 1: Authentication

#### A. Register Users
Before testing, you need to create users with different roles:

**1. Register an Admin User:**
- Endpoint: `POST /auth/register`
- Body:
```json
{
  "username": "admin",
  "password": "admin123",
  "email": "admin@example.com",
  "role": "ADMIN",
  "teamName": "Management"
}
```

**2. Register a Manager User:**
```json
{
  "username": "manager1",
  "password": "manager123",
  "email": "manager@example.com",
  "role": "MANAGER",
  "teamName": "Sales Team"
}
```

**3. Register Regular Users:**
```json
{
  "username": "user1",
  "password": "user123",
  "email": "user1@example.com",
  "role": "USER",
  "teamName": "Sales Team"
}
```

#### B. Login
- Endpoint: `POST /auth/login`
- Body:
```json
{
  "username": "admin",
  "password": "admin123"
}
```
- **Important**: The JWT token is automatically saved to the collection variable `jwt_token` via a test script
- All subsequent requests will use this token for authentication

---

## Endpoint Categories

### 1. Authentication Endpoints
**Base Path**: `/auth`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/auth/register` | Register a new user | No |
| POST | `/auth/login` | Login and get JWT token | No |

**Roles Available**: ADMIN, USER, MANAGER

---

### 2. Customer Management
**Base Path**: `/api/customers`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/api/customers` | Get all customers | ADMIN, USER |
| POST | `/api/customers` | Create a new customer | ADMIN, USER |
| PUT | `/api/customers/{id}` | Update a customer | ADMIN, USER |
| DELETE | `/api/customers/{id}` | Delete a customer | ADMIN |

**Sample Customer Body**:
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1234567890",
  "company": "Acme Corp",
  "address": "123 Main St, City"
}
```

---

### 3. Lead Management
**Base Path**: `/api/leads`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/api/leads` | Get all leads | ADMIN, USER |
| GET | `/api/leads/{id}` | Get a specific lead | ADMIN, USER |
| POST | `/api/leads` | Create a new lead | ADMIN, USER |
| PUT | `/api/leads/{id}` | Update a lead | ADMIN, USER |
| DELETE | `/api/leads/{id}` | Delete a lead | ADMIN, USER |

**Sample Lead Body**:
```json
{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "phone": "+9876543210",
  "company": "Tech Solutions",
  "status": "NEW",
  "source": "Website"
}
```

**Lead Statuses**: NEW, CONTACTED, QUALIFIED, CONVERTED, LOST (verify with your entity)

---

### 4. Follow-up Tasks
**Base Path**: `/api/followups`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/api/followups` | Get all follow-up tasks | ADMIN, USER |
| POST | `/api/followups` | Create a follow-up task | ADMIN, USER |
| DELETE | `/api/followups/{id}` | Delete a follow-up task | ADMIN |
| GET | `/api/followups/debug` | Debug authentication | ADMIN, USER |

**Sample Follow-up Task Body**:
```json
{
  "title": "Call customer about proposal",
  "description": "Follow up on the proposal sent last week"
}
```

---

### 5. Dashboard & Summary
**Base Path**: `/api/dashboard`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/api/dashboard` | Get dashboard statistics | ADMIN, USER |
| GET | `/api/dashboard/summary` | Get summary counts | Any authenticated |

---

### 6. Admin - User Management
**Base Path**: `/admin/users`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| POST | `/admin/users/assign-manager` | Assign manager to user | ADMIN |
| POST | `/admin/users/{managerUsername}/assign` | Assign user to manager | ADMIN |
| POST | `/admin/users/create-team` | Create a new team | ADMIN |

**Assign Manager Body**:
```json
{
  "userUsername": "user1",
  "managerUsername": "manager1"
}
```

**Create Team Body**:
```json
{
  "managerUsername": "manager1",
  "userUsernames": ["user1", "user2", "user3"],
  "teamName": "Sales Team Alpha",
  "description": "Primary sales team for North region"
}
```

---

### 7. Admin - Team Management
**Base Path**: `/admin/teams`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/admin/teams` | Get all teams | ADMIN |
| GET | `/admin/teams/{id}` | Get team by ID | ADMIN |
| PUT | `/admin/teams/{id}` | Update a team | ADMIN |
| DELETE | `/admin/teams/{id}` | Delete a team | ADMIN |

**Update Team Body**:
```json
{
  "name": "Sales Team Alpha Updated",
  "description": "Updated description for the sales team"
}
```

---

### 8. User Listing
**Base Path**: `/users`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/users` | Get all users | ADMIN, MANAGER |
| GET | `/users?role=USER` | Get users by role | ADMIN, MANAGER |

**Query Parameters**:
- `role`: Filter by role (ADMIN, USER, MANAGER)

---

### 9. Test Endpoints
**Base Paths**: `/admin`, `/manager`

| Method | Endpoint | Description | Required Role |
|--------|----------|-------------|---------------|
| GET | `/admin/dashboard` | Admin dashboard test | ADMIN |
| GET | `/manager/dashboard` | Manager dashboard test | MANAGER |

---

## Testing Scenarios

### Scenario 1: Complete Customer Workflow
1. **Login** as USER or ADMIN
2. **Create Customer** - POST `/api/customers`
3. **Get All Customers** - GET `/api/customers`
4. **Update Customer** - PUT `/api/customers/{id}` (use ID from step 2)
5. **Delete Customer** - DELETE `/api/customers/{id}` (ADMIN only)

### Scenario 2: Lead Management
1. **Login** as USER or ADMIN
2. **Create Lead** - POST `/api/leads`
3. **Get All Leads** - GET `/api/leads`
4. **Get Specific Lead** - GET `/api/leads/{id}`
5. **Update Lead Status** - PUT `/api/leads/{id}`
6. **Delete Lead** - DELETE `/api/leads/{id}`

### Scenario 3: Team Setup (Admin)
1. **Login** as ADMIN
2. **Register Manager** - POST `/auth/register` (role: MANAGER)
3. **Register Users** - POST `/auth/register` (role: USER) - create 2-3 users
4. **Create Team** - POST `/admin/users/create-team`
5. **Get All Teams** - GET `/admin/teams`
6. **Update Team** - PUT `/admin/teams/{id}`

### Scenario 4: Follow-up Tasks
1. **Login** as USER
2. **Create Follow-up Task** - POST `/api/followups`
3. **Get All Tasks** - GET `/api/followups`
4. **Login** as ADMIN
5. **Delete Task** - DELETE `/api/followups/{id}`

### Scenario 5: Dashboard Statistics
1. **Login** as any user
2. **Get Dashboard Stats** - GET `/api/dashboard`
3. **Get Summary** - GET `/api/dashboard/summary`

---

## Authorization Testing

### Test Access Control
To verify role-based access control is working:

1. **Login as USER**
   - Try: DELETE `/api/customers/{id}` → Should get 403 Forbidden
   - Try: GET `/admin/teams` → Should get 403 Forbidden

2. **Login as MANAGER**
   - Try: GET `/users` → Should succeed
   - Try: POST `/admin/users/create-team` → Should get 403 Forbidden

3. **Login as ADMIN**
   - All endpoints should be accessible

---

## Common Issues & Solutions

### Issue 1: 401 Unauthorized
**Solution**: 
- Ensure you've logged in and the JWT token is set
- Check the collection's Authorization tab has Bearer Token with `{{jwt_token}}`
- Token might be expired - login again

### Issue 2: 403 Forbidden
**Solution**: 
- You're logged in but don't have the required role
- Login with a user that has the appropriate role (ADMIN, MANAGER, or USER)

### Issue 3: 400 Bad Request
**Solution**: 
- Check the request body format
- Ensure all required fields are provided
- Validate email format and other constraints

### Issue 4: 404 Not Found
**Solution**: 
- Verify the endpoint URL is correct
- Check if the resource ID exists
- Ensure the server is running

### Issue 5: 500 Internal Server Error
**Solution**: 
- Check server logs for detailed error
- Verify database connection
- Ensure all required services are running

---

## Tips for Effective Testing

1. **Use Collection Runner**
   - Run multiple requests in sequence
   - Useful for testing complete workflows

2. **Save Responses**
   - Save example responses for documentation
   - Compare responses across different scenarios

3. **Use Variables**
   - Store IDs from responses: `pm.collectionVariables.set("customer_id", jsonData.id)`
   - Reuse in subsequent requests: `{{customer_id}}`

4. **Add Tests**
   - Verify status codes
   - Check response structure
   - Validate data integrity

5. **Organize Tests**
   - Use folders to group related endpoints
   - Name requests descriptively
   - Add descriptions to each request

---

## Complete Testing Checklist

### Authentication
- [ ] Register ADMIN user
- [ ] Register MANAGER user
- [ ] Register USER user
- [ ] Login with each role
- [ ] Verify JWT token is saved

### Customer Management
- [ ] Create customer
- [ ] Get all customers
- [ ] Update customer
- [ ] Delete customer (ADMIN)
- [ ] Verify USER cannot delete

### Lead Management
- [ ] Create lead
- [ ] Get all leads
- [ ] Get single lead
- [ ] Update lead
- [ ] Delete lead
- [ ] Test different statuses

### Follow-up Tasks
- [ ] Create task
- [ ] Get all tasks
- [ ] Delete task (ADMIN)
- [ ] Test debug endpoint

### Dashboard
- [ ] Get dashboard stats
- [ ] Get summary counts

### Admin - User Management
- [ ] Assign manager to user
- [ ] Assign user to manager
- [ ] Create team

### Admin - Team Management
- [ ] Get all teams
- [ ] Get team by ID
- [ ] Update team
- [ ] Delete team

### User Listing
- [ ] Get all users
- [ ] Filter by role

### Test Endpoints
- [ ] Admin dashboard
- [ ] Manager dashboard

### Authorization Testing
- [ ] Test USER restrictions
- [ ] Test MANAGER restrictions
- [ ] Test ADMIN full access

---

## API Response Examples

### Successful Login Response
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Customer Response
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1234567890",
  "company": "Acme Corp",
  "address": "123 Main St, City",
  "createdAt": "2025-10-04T10:00:00",
  "updatedAt": "2025-10-04T10:00:00"
}
```

### Dashboard Summary Response
```json
{
  "usersCount": 10,
  "customersCount": 45,
  "leadsCount": 23,
  "followUpsCount": 12
}
```

---

## Additional Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **JWT Documentation**: https://jwt.io/
- **Postman Learning Center**: https://learning.postman.com/

---

## Support

If you encounter issues:
1. Check server logs in the console
2. Verify database connectivity
3. Ensure all dependencies are installed
4. Check application.properties configuration

---

**Happy Testing! 🚀**
