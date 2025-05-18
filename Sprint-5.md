# Sprint 5
Product Goal: **An easy-to-use, mobile, trip planning application that satisfies a global audience.**

Sprint Goal: **Make a Customer Release!**

Sprint Leader: Aidan Headley

## Definition of Done
* The release for v5.6 was created as a GitHub Release and deployed on black-bottle under TEAM.
* The sprint wiki document was updated with planned epics, scrums, metrics, review, retrospective, and design.

## Policies
### Mobile First Design
* Design for mobile, tablet, laptop, and desktop in that order.

### Clean Code
* Code is well documented
* Variable naming scheme is lower snakeCase
* Method and Class naming scheme is upper SnakeCase
* Single responsibility principle
* Minimize Code Climate technical debt ratio.
* Minimize code smells and duplication.

### Test Driven Development
* Intensive tests like syntax and file extension verification to maintain compatibility. 
* Changes to main were made incrementally and on a separate branch
* Write the tests before writing the code.
* Create integration tests with Postman.
* Tests are fully automated.
* Maximize coverage.
* Aim for around 90% code coverage using Koverage or code climate. Comment the percentage in the pull request with modified files to verify testing.
* Use blackboard to test real-time deployment
* Integrate Postman tests into product development

### Processes
* Main is never broken.
* All pull request builds and tests for Main are successful.
* All dependencies are managed using Maven, npm, and WebPack.
* GitHub etiquette is always followed. 

## Metrics
_These metrics from the burndown chart reflect what was planned at the start and what we completed by the end of the sprint._
* Planned: [4] epics, [33] tasks, [33] story points : 10 Appraisal tasks : 8 code inspection tasks : 15 Tasks for epics
* Completed: [4] epics,  [30] tasks,  [30] story points

## Planned Epics
* Tour Construction: The goal is to create a nearest neighbor algorithm which re-orders a list of places to create a tour with a shorter cumulative distance.
* Near Protocol (cities): Near returns a list of places near a geographic coordinate so you can choose a place rather than relying on reverse geocoding. This is used by the map when clicking or entering a latitude and longitude.
* Find Protocol (cities): Find returns a list of places that match a text string so the user can select items from the list for addition to their trip. Relevant textual fields in the data source should be included in the search.
* twoOpt: An improvement algorithm that reduces the cumulative distance in the tour. It works slower than the nearest neighbor algorithm but faster than threeOpt. Works by reversing segments until no further improvements can be made. Time complexity is O(n^3).
* threeOpt: Another improvement algorithm that reduces the distance of a tour. It is slower than twoOpt. Works by reversing two segments simultaneously until no further improvements can be found. Time complexity is O(n^4).
##
### MicroServer Diagram:
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/blob/main/images/MicroServerFall24.drawio.png?raw=true)
### Sprint 2 Diagram:
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/blob/main/images/DistancesRequestUML24sp2v2.drawio.png?raw=true)
### Sprint 3 Diagram:
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/raw/main/images/TourRequestUML25sp.drawio.png)
### Sprint 4 Diagram:
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/raw/main/images/NearFindRequestUML25sp.drawio.png)

## AI Use
* There was no AI use for the planning stage in Sprint 5
## Scrums
Complete a new entry for each scrum. Enter the individual task numbers from GitHub, not just the total number of tasks. You may include the team member's initials with each task to track individual progress.


|weekday | mm/dd | Tasks completed | Tasks in progress | Impediments|
|--------|-------|-----------------|-------------------|------------|
| Monday| 04/21| Created tasks for coverage|-------------| #265, #280, #288, #289, #270, #219, #220, #232, #230|
| Tuesday| 04/22| Created tasks for optimization|-------------| |
| Monday| 04/28| #261, | #325| |
| Tuesday| 04/29| #261, #325 | #354, #343, #324 | |
| Wednesday| 04/30| #354, #343, #324, #356, #326| #357, #355 |-------------| |
| Thursday| 05/1 | #344, #349, #358, #350, #345, #351| #331| | |
| Tuesday| 05/06 | #328,#331,#344, #349, #358, #350, #345, #351 | #341, #346, #347, #348| |
| Wedneday| 05/07 | #341, #346, #348, #338, #327, #373, #330, #335 | #347, #340, #323, #336, #337| |
| Thursday| 05/08 | #347, #323, #336, #337 | |#340|


## Review
The goal of this sprint is to complete previous tasks that we iceboxed due to time constraints. We will work towards cleaning up our code and improving the features of FIND and TOUR. If we have time, we will finish the NEAR epic and implement the feature. 

### Epics completed
* Tour Construction: The goal is to create a nearest neighbor algorithm which re-orders a list of places to create a tour with a shorter cumulative distance.
* Near Protocol (cities): Near returns a list of places near a geographic coordinate so you can choose a place rather than relying on reverse geocoding. This is used by the map when clicking or entering a latitude and longitude.
* Find Protocol (cities): Find returns a list of places that match a text string so the user can select items from the list for addition to their trip. Relevant textual fields in the data source should be included in the search.
* twoOpt: An improvement algorithm that reduces the cumulative distance in the tour. It works slower than the nearest neighbor algorithm but faster than threeOpt. Works by reversing segments until no further improvements can be made. Time complexity is O(n^3).
* threeOpt: Another improvement algorithm that reduces the distance of a tour. It is slower than twoOpt. Works by reversing two segments simultaneously until no further improvements can be found. Time complexity is O(n^4).


### Epics not completed
----

## Retrospective

### Things that went well
* We all started on completing tasks early in the week so we were not rushing at the last minute to get things done. This also allowed us time to refactor some of the code already written, and focus on improving our test coverage.
### Things that we need to improve
* Things went pretty well this sprint but one thing we could improve on is creating tests with enough code coverage before merging new code to main.
### One thing we will change next time
* This was the final sprint, so there will be no next sprint to work on. However, I think that we all learned better ways in which to be teammates and communicate in a professional environment, especially with strict deadlines. 
