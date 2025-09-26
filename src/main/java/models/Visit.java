package models;

import java.time.LocalDateTime;

public class Visit {

    private Long id;
    private String visitorName;
    private String visitorDocument;
    private String visitorEmail;
    private String hostName;
    private String reason;
    private LocalDateTime visitEntry;
    private LocalDateTime visitExit;

    public Visit(){}

    public Visit(String visitorName, String visitorDocument, String visitorEmail, String hostName, String reason){
        this.visitorName = visitorName;
        this.visitorDocument = visitorDocument;
        this.visitorEmail = visitorEmail;
        this.hostName = hostName;
        this.reason = reason;
    }

    public Long getId() {
        return id;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public String getVisitorDocument() {
        return visitorDocument;
    }

    public String getVisitorEmail() {
        return visitorEmail;
    }

    public String getHostName() {
        return hostName;
    }

    public String getReason() {
        return reason;
    }

    public LocalDateTime getVisitEntry() {
        return visitEntry;
    }

    public LocalDateTime getVisitExit() {
        return visitExit;
    }

    public void setVisitExit(LocalDateTime visitExit) {
        this.visitExit = visitExit;
    }

    public void setVisitEntry(LocalDateTime visitEntry) {
        this.visitEntry = visitEntry;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setHostName(String hostName) {
        this.hostName = hostName;
    }

    public void setVisitorEmail(String visitorEmail) {
        this.visitorEmail = visitorEmail;
    }

    public void setVisitorDocument(String visitorDocument) {
        this.visitorDocument = visitorDocument;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Visit{");
        return "Visit{" +
                "visitorName='" + visitorName + '\'' +
                ", visitorDocument='" + visitorDocument + '\'' +
                ", reason='" + reason + '\'' +
                ", visitEntry=" + visitEntry +
                ", visitExit=" + visitExit +
                '}';
    }


}
