Subject: 

Since this is the last code inspection of the semester the subject of this inspection is any code that has been added to the repo over the last few months. This is because sprints 3 and 4 are not fully completed so potential problems are still unclear. 

Meeting: 

The goal of an Inspection is to find defects.
We first identify the code we wish to inspect, determine the time we wish to meet and determine the checklist we will use to find faults in our code during the preparation before the meeting. 
This should be completed 2 days before the meeting to allow the team members to complete their preparation.

# Preparation
  
Note the minutes each person spent reviewing the code in preparation before the meeting.
During the preparation, students must note any problems in the table below.

| Developer | Minutes |
| :--- | ---: |
| Aidan | 30 |
| Edward | 25 |
| Adelle | 30 |
| Emma | 30 |

# Problems Found
List each potential defect found in the code during preparation, including duplicates found by other teammates.
The table should be sorted by file and line.
Discuss these issues in the meeting.
Add a GitHub issue for each defect that requires a modification to the system after the meeting.
| File | Line | Found by | Problem | Severity | GitHub # |
| :--- | ---: | :--- | :--- | :---: | ---: |
| TestOptimizerFactory.java | 27, 35, 44 | Aidan | Faulty Static Method Use | Low | 354 |
| Person.java | 11 | Aidan | Unused Default Constructor | Very Low | 355 |
| TestPerson.java | 12-30 | Adelle | All tests are commented out| Low | - |
| TourOptimizer.java | 41-72 | Edward | multiple nested for loops, lowers efficiency  | High | - |
| NearRequest.java | - | Adelle | Low coverage - 0%, test for more | Low | #323 |
| GeographicLocations.java | - | Adelle | Low coverage - 44.7%, test for more | Low | #324 |
| Database.java | - | Adelle | Low coverage - 6.7%, test for more | Low | #325 |
| FindRequest.java | 43 | Emma | no constant for limit (50) | Low | #356|
| FindRequest.java | 52 | Emma | no constant for earth radius (6371.0) | Low | #356|
| FindRequest.java | 25 | Emma | more than 4 parameters | Low | |


