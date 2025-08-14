# Waste Management System

A comprehensive Java OOP project implementing a complete waste management system with all the core features for efficient waste collection, monitoring, and reporting.

## Features

### 1. Waste Bin Management
- **Bin Registration & Tracking**: Each bin has a unique ID, location, capacity, and waste type
- **Overflow Alerts**: Automatic notifications when bins reach critical levels (90%+)
- **Bin Maintenance Tracking**: Track cleaning, repairs, and replacements
- **Real-time Status Monitoring**: Track fill levels, last collection, and maintenance dates

### 2. User Management
- **Resident Accounts**: Report issues, track requests, view notifications
- **Staff Accounts**: Collection teams and supervisors with route management
- **Admin Panel**: System configuration, user management, analytics
- **Role-based Access Control**: Different permissions for different user types

### 3. Collection Management
- **Dynamic Route Optimization**: Based on bin fill levels and location
- **Collection Scheduling**: Regular and on-demand pickups
- **Collection Verification**: Confirmation of completed pickups
- **Staff Assignment**: Assign routes to specific staff members

### 4. Reporting & Analytics
- **Waste Generation Patterns**: By area, time, and season
- **Collection Efficiency Metrics**: Time taken, fuel consumption, completion rates
- **Recycling Rates Tracking**: By waste type and area
- **Cost Analysis**: Operational costs, savings from recycling

### 5. Notification System
- **Collection Reminders**: For residents before pickup days
- **Service Disruptions**: Delays and schedule changes
- **Emergency Alerts**: Overflow and hazardous waste reports
- **Feedback Requests**: After service completion

### 6. Waste Sorting & Recycling
- **Waste Type Classification**: Organic, recyclable, hazardous, general, electronic, medical
- **Recycling Points Locator**: Special collection points
- **Incentive System**: Reward points for proper sorting

## System Architecture

### Core Classes
- `WasteManagementSystem`: Main system controller
- `User`: Base user class with different types (Resident, Staff, Admin)
- `Bin`: Waste bin with monitoring capabilities
- `Issue`: Reported issues with priority and status tracking
- `CollectionRoute`: Optimized collection routes
- `CollectionSchedule`: Scheduled collections
- `Notification`: User notifications and alerts
- `Report`: Generated reports and analytics

### Manager Classes
- `UserManager`: User authentication and management
- `BinManager`: Bin monitoring and management
- `CollectionManager`: Route optimization and scheduling
- `NotificationSystem`: Alert and notification management
- `ReportingSystem`: Analytics and report generation

## How to Run

### Prerequisites
- Java 8 or higher
- Any Java IDE (Eclipse, IntelliJ IDEA, VS Code)

### Compilation and Execution
```bash
# Navigate to the project directory
cd WasteManagementSystem

# Compile all Java files
javac src/*.java

# Run the main application
java -cp src Main
```

### Sample Login Credentials

#### Admin Account
- Username: `admin`
- Password: `admin123`

#### Staff Accounts
- Username: `staff1` / Password: `staff123`
- Username: `staff2` / Password: `staff123`

#### Resident Accounts
- Username: `resident1` / Password: `resident123`
- Username: `resident2` / Password: `resident123`

## Usage Guide

### For Residents
1. **Login** with resident credentials
2. **View Bins**: Check nearby waste bins and their status
3. **Report Issues**: Report overflowing bins, damage, or missed collections
4. **View Notifications**: Check for collection reminders and service updates
5. **View Reports**: Access waste generation and recycling reports

### For Staff
1. **Login** with staff credentials
2. **Collection Management**: View and manage collection routes
3. **Route Optimization**: Generate optimized routes based on bin status
4. **Mark Collections Complete**: Update collection status
5. **View Bins Needing Collection**: Identify bins requiring immediate attention

### For Administrators
1. **Login** with admin credentials
2. **User Management**: Add, update, or deactivate users
3. **Bin Management**: Add new bins, update levels, perform maintenance
4. **System Configuration**: Set overflow thresholds and notification settings
5. **Analytics**: View comprehensive system analytics and reports

## Key Features Implementation

### Overflow Detection
- Automatic monitoring of bin fill levels
- Configurable overflow threshold (default 90%)
- Immediate alerts to staff members

### Route Optimization
- Groups bins by geographic area
- Assigns routes to available staff members
- Calculates estimated duration and distance

### Notification System
- Multiple notification types (reminders, alerts, feedback requests)
- Priority-based urgent notifications
- User-specific notification tracking

### Reporting System
- Waste generation patterns by area and time
- Collection efficiency metrics
- Recycling rate tracking
- Cost analysis with savings calculations

## File Structure
```
WasteManagementSystem/
├── src/
│   ├── Main.java                          # Application entry point
│   ├── WasteManagementSystem.java         # Main system controller
│   ├── User.java                          # User base class
│   ├── UserType.java                      # User type enumeration
│   ├── StaffMember.java                   # Staff member class
│   ├── Bin.java                          # Waste bin class
│   ├── WasteType.java                    # Waste type enumeration
│   ├── Issue.java                        # Issue reporting class
│   ├── IssueType.java                    # Issue type enumeration
│   ├── UserManager.java                  # User management
│   ├── BinManager.java                   # Bin management
│   ├── CollectionManager.java            # Collection management
│   ├── CollectionRoute.java              # Collection route class
│   ├── CollectionSchedule.java           # Collection schedule class
│   ├── NotificationSystem.java           # Notification management
│   ├── Notification.java                 # Notification class
│   ├── NotificationType.java             # Notification type enumeration
│   ├── ReportingSystem.java              # Reporting and analytics
│   ├── Report.java                       # Report class
│   └── Analytics.java                    # Analytics class
└── README.md                             # This file
```

## Technical Details

### Object-Oriented Design Principles
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: StaffMember extends User
- **Polymorphism**: Different user types with role-based behavior
- **Abstraction**: Abstract concepts like routes, schedules, notifications

### Data Structures Used
- **Maps**: User management, bin tracking, notifications
- **Lists**: Routes, schedules, reports
- **Enums**: User types, waste types, notification types

### Key Algorithms
- **Route Optimization**: Geographic grouping and staff assignment
- **Overflow Detection**: Percentage-based monitoring
- **Priority Calculation**: Issue priority based on type
- **Cost Analysis**: Multi-factor cost and savings calculation

## Future Enhancements
- Database integration for persistent storage
- Web-based user interface
- Mobile app for field staff
- GPS integration for real-time tracking
- Machine learning for predictive analytics
- IoT integration for automated bin monitoring

## Contributing
This is a comprehensive Java OOP project demonstrating object-oriented programming principles in a real-world waste management scenario. Feel free to extend the functionality or improve the code structure. 