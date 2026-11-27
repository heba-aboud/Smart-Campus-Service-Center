public class ServiceRequest {
    private int requestID;
    private String studentName;
    private String serviceType;
    private int priority; // 1 = highest priority (0 = normal request, not used)
    private String description;

    // 1) Constructor
    public ServiceRequest(int requestID, String studentName, String serviceType, int priority, String description) {
        this.requestID = requestID;
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
    }

    // 2) Getters
    public int getRequestID() {
        return requestID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    // 3) Setters
    public void setRequestID(int requestID) {
        this.requestID = requestID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // 4) toString
    @Override
    public String toString() {
        String p = (priority == 0) ? "-" : String.valueOf(priority);
        return "Request ID: " + requestID + " | Student: " + studentName + " | Service: " + serviceType
                + " | Priority: " + p + " | Description: " + description;
    }
}