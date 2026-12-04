package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;

@Entity
@Table(name = "Tracking_Event", indexes = {
        @Index(name = "idx_tracking_event_employee", columnList = "employee_id"),
        @Index(name = "idx_tracking_event_branch", columnList = "branch_id"),
        @Index(name = "idx_tracking_event_package", columnList = "package_id")
})

public class TrackingEvent {

    @Id
    @Column(name = "event_id", nullable = false)
    private Long eventId;

    @Column(nullable = false, name = "event_status", length = 20)
    private String eventstatus;

    @Column(nullable = false, name = "location", length = 50)
    private String location;

    @Column(name = "eventdate")
    private LocalDate eventdate;

    @Column(name = "startdate")
    private LocalTime startTime;

    @Column(name = "enddate")
    private LocalTime endTime;

    @Column(name = "notes", length = 400)
    private String notes;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private Package package1;

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public String getEventstatus() {
        return eventstatus;
    }

    public void setEventstatus(String eventstatus) {
        this.eventstatus = eventstatus;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getEventdate() {
        return eventdate;
    }

    public void setEventdate(int year, int month, int day) {
        this.eventdate = LocalDate.of(year, month, day);
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(int hour, int minute, int second) {
        this.startTime = LocalTime.of(hour, minute, second);
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(int hour, int minute, int second) {
        this.endTime = LocalTime.of(hour, minute, second);
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Package getPackage() {
        return package1;
    }

    public void setPackage(Package package1) {
        this.package1 = package1;
        package1.addTrackingEvent(this);
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
        employee.addTrackingEvent(this);
    }

    public static List<TrackingEvent> ReadBranchFromFile(String PathCSV) {

        List<TrackingEvent> trackingEvents = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCSV))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] arr = line.split(",");

                TrackingEvent trackingEvent = new TrackingEvent();

                Long id = Long.parseLong(arr[0]);
                trackingEvent.setEventId(id);

                String eventStatus = arr[4];
                trackingEvent.setEventstatus(eventStatus);

                String Location = arr[5];
                trackingEvent.setLocation(Location);

                String[] d = arr[6].split("-");
                int year = Integer.parseInt(d[0]);
                int month = Integer.parseInt(d[1]);
                int day = Integer.parseInt(d[2]);
                trackingEvent.setEventdate(year, month, day);

                String t[] = arr[7].split(":");
                int hour = Integer.parseInt(t[0]);
                int minute = Integer.parseInt(t[1]);
                int seconde = Integer.parseInt(t[2]);
                trackingEvent.setStartTime(hour, minute, seconde);

                String t2[] = arr[8].split(":");
                int ehour = Integer.parseInt(t2[0]);
                int eminute = Integer.parseInt(t2[1]);
                int eseconde = Integer.parseInt(t2[2]);
                trackingEvent.setEndTime(ehour, eminute, eseconde);

                String notes = arr[9];
                trackingEvent.setNotes(notes);

                trackingEvents.add(trackingEvent);

                line = br.readLine();

            }
            System.out.println("Tracking events are loaded");
        } catch (Exception e) {
            System.out.println("I cant read ur tracking events \"stupid\" : " + e.getMessage());
        }

        return trackingEvents;
    }

    public static void AssignEmployees(String PahtCsv, List<Employee> employees, List<TrackingEvent> trackingEvents) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int employeeid = Integer.parseInt(s[2]);
                int trackingEventid = Integer.parseInt(s[0]);

                trackingEvents.get(trackingEventid - 1).setEmployee(employees.get(employeeid - 1));

                line = br.readLine();
            }
            System.out.println("an Employee was Assigned to track an event Succesfulyy!!");

        } catch (Exception e) {

            System.out.println("I'm in tracking Events => Assign Employye, come find me :D " + e.getMessage());
        }

    }

    public static void AssignBranches(String PahtCsv, List<Branch> branchs, List<TrackingEvent> trackingEvents) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int branchid = Integer.parseInt(s[3]);
                int trackingEventid = Integer.parseInt(s[0]);

                trackingEvents.get(trackingEventid - 1).setBranch(branchs.get(branchid - 1));

                line = br.readLine();
            }
            System.out.println("a Tracking event Now happens in a branch !!");

        } catch (Exception e) {

            System.out.println("I'm in tracking Events => Assign Branch, come find me :D " + e.getMessage());
        }

    }

    public static void AddPackage(String PahtCsv, List<Package> packages, List<TrackingEvent> trackingEvents) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int packageid = Integer.parseInt(s[1]);
                int trackingEventid = Integer.parseInt(s[0]);

                trackingEvents.get(trackingEventid - 1).setPackage(packages.get(packageid - 1));
                packages.get(packageid - 1).addTrackingEvent(trackingEvents.get(trackingEventid - 1));

                line = br.readLine();
            }
            System.out.println("all Packages are being tracked");

        } catch (Exception e) {

            System.out.println("I have no Idea where are the packages --> cannot track them " + e.getMessage());
        }
    }
}