# Sprint 4
Product Goal: **An easy-to-use, mobile, trip planning application that satisfies a global audience.**

Sprint Goal: To implement a find feature into the product using MySQL databases and refining the optimizer implementation for the tour feature.

Sprint Leader: Emma Ho

## Definition of Done
* The release for v4.7 was created as a GitHub Release and deployed on black-bottle under TEAM.
* The sprint wiki document was updated with planned epics, scrums, metrics, review, retrospective, and design.

## Policies
### Mobile First Design
* Design for mobile, tablet, laptop, and desktop in that order.
* Use ReactStrap for a consistent user experience (no HTML, CSS, style, etc.).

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
* Aim for ~90% code coverage using Koverage or code climate. Comment the percentage in the pull request with modified files to verify testing.
* Use blackboard to test real-time deployment

### Processes
* Main is never broken.
* All pull request builds and tests for Main are successful.
* All dependencies are managed using Maven, npm, and WebPack.
* GitHub etiquette is always followed. 

## Metrics
_These metrics from the burndown chart reflect what was planned at the start and what we completed by the end of the sprint._
* Planned: [4] epics, [28] tasks, [28] story points
* Completed: [1] epics,  [23] tasks,  [23] story points

## Planned Epics
* Near: Near returns a list of places near a geographic coordinate so you can choose a place rather than relying on reverse geocoding. This is used by the map when clicking or entering a latitude and longitude.
* Find: Find returns a list of places that match a text string so the user can select items from the list for addition to their trip. Relevant textual fields in the data source should be included in the search.
* Find Type: Extends the find protocol to limit the returned list of places to certain types of entries. Supported values are returned in the configuration request.
* Find Where: Extends the find protocol to limit the returned list of places to certain countries. Supported values are returned in the configuration request.

##
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/raw/main/images/NearFindRequestUML25sp.drawio.png)

## AI Use
* There was no AI use for the planning stage in Sprint 4
## Scrums
Complete a new entry for each scrum. Enter the individual task numbers from GitHub, not just the total number of tasks. You may include the team member's initials with each task to track individual progress.


|weekday | mm/dd | Tasks completed | Tasks in progress | Impediments|
|--------|-------|-----------------|-------------------|------------|
|Sunday|3/30|Discussed sprint 3 and began discussions on what had to be done for sprint 4(Entire team)||#219, #220, #230, #232|
|Tuesday|4/01| Created issues and updated Wiki assigned first tasks (Entire team) |||
|Tuesday|4/02| Created issues and updated Wiki (Entire team) |||
|Sunday|4/06| Code inspection (Entire team) |||
|Monday|4/07| #298, #293, #292| #272, #285||
|Tuesday|4/08| #298, #293, #292, #272, #285 |#274, #286||
|Wednesday|4/09| #298, #293, #292, #272, #285, #286, #274 |#279, #275, #278, #277, #276||
|Thursday|4/10| #298, #293, #292, #272, #285, #286, #274, #279, #275, #271, #269, #268, #267, #266|||
|Tuesday|4/15| #298, #293, #292, #272, #285, #286, #274, #279, #275, #271, #269, #268, #267, #266, #284, #282|#281||
|Wednesday|4/16| #298, #293, #292, #272, #285, #286, #274, #279, #275, #271, #269, #268, #267, #266, #284, #282, #281|#291||
|Thursday|4/17| #298, #293, #292, #272, #285, #286, #274, #279, #275, #271, #269, #268, #267, #266, #284, #282, #281, #291|||



## Review
* The goal of this sprint is to complete our sprint goal (To implement a find feature into the product using MySQL databases and refine the optimizer implementation for the tour feature). Furthermore, we plan to do this by completing the epics of Near Protocol, Find Protocol, Find Type, and Find Where. These will allow the user to choose a place by clicking or entering the latitude and longitude, and it will return a dropdown menu of potential places that the user can select from the list. 

### Epics completed
* Find Protocol: This epic will create a search feature that returns a list of places matching a user-entered keyword such as the name, or latitude and longitude. 


### Epics not completed
* Near Protocol: This epic will allow the user to find places near a coordinate on the map using bounding boxes and distance filtering. 
* Find Type: This epic will enhance the search by letting users limit results to certain types (e.g., cities, airports...)
* Find Where: This epic improves geographic filtering in search results, letting users restrict searches to places within certain countries. 


## Retrospective
### Things that went well
* We did a better job at communicating and appearing for meetings.
### Things that we need to improve
* We need to actively all work on it throughout the week instead of simply one day. We were a bit sporadic in what we were working on so we weren't able to complete tasks until others were done.
### One thing we will change next time
* We will have all members work on the sprint more throughout the week. 
