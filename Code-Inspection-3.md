Subject:  DistancesRequest.java

Meeting: Thursday, 5pm-6pm, online on Microsoft Teams

The goal of an Inspection is to find defects.
We first identify the code we wish to inspect, determine the time we wish to meet and determine the checklist we will use to find faults in our code during the preparation before the meeting. 
This should be completed 2 days before the meeting to allow the team members to complete their preparation.

# Preparation
  
Note the minutes each person spent reviewing the code in preparation before the meeting.
During the preparation, students must note any problems in the table below.

| Developer | Minutes |
| :--- | ---: |
| Emma| 30|
| Adelle| 1 hour|
# Problems Found
List each potential defect found in the code during preparation, including duplicates found by other teammates.
The table should be sorted by file and line.
Discuss these issues in the meeting.
Add a GitHub issue for each defect that requires a modification to the system after the meeting.
| File | Line | Found by | Problem | Severity | GitHub # |
| :--- | ---: | :--- | :--- | :---: | ---: |
| DistancesRequest.java| 12 and 17|Emma | Double earthRadius in DistancesRequest but double earthRadius in between()| minor| #242|
| DistancesRequest.java| 13 and 14| Adelle| The instance variables of formula and distances lack encapsulation which may cause memory leaks | minor| #240 |