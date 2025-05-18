# Sprint 2
Product Goal: **An easy-to-use, mobile, trip planning application that satisfies a global audience.**

Sprint Goal: The goal for this sprint was to add a distance feature to the brewery application.

Sprint Leader: Edward Duda

## Definition of Done
* The Increment release for v2.9 was created as a GitHub Release and deployed on black-bottle under SPRINT.
* The sprint wiki document is updated with planned epics, scrums, metrics, review, retrospective, and design.

## Policies
### Mobile First Design
* Design for mobile, tablet, laptop, and desktop in that order.
* Use ReactStrap for a consistent user experience (no HTML, CSS, style, etc.).

### Clean Code
* Code is well documented
* Variable naming scheme is lower snakeCase
* Method and Class naming scheme is upper SnakeCase
* Single responsibility principle

### Test Driven Development
In order for branches to be merged with the main branch, they underwent intensive tests like syntax and file extension verification to maintain compatibility. Changes to main were made incrementally. 

### Processes
* Main is never broken.
* All pull request builds and tests for Main are successful.
* All dependencies are managed using Maven, npm, and WebPack.
* GitHub etiquette is always followed.
* Javadocs are updated for each class. 

## Metrics
_These metrics from the burndown chart reflect what was planned at the start and what we completed by the end of the sprint._
* Planned: [2] epics, [53] tasks, [107] story points
* Completed: [1] epics, [38] tasks, [70] story points

## Planned Epics
# Distances Protocol
* The protocol epic implements the basic Restful API Request for distances using a Config Request that lists the features and formulas. The DistancesRequest class returns distances between locations provided in the request by utilizing a variety of parameters such as places, earthRadius, formula, and distances.
![RestfulAPIsequence drawio](https://github.com/user-attachments/assets/ccd62c22-1c9b-4a18-8523-4b8288eb81a1)
# Distances Formulas
* The formula epic implements different Great Circle Distance formulas to allow us to compare the formulas to choose the most suitable. The interface of Distance Calculator is comprised of the Vincenty Calculator, the Haversine Calculator, and the Cosines Calculator. All the calculators will be implemented using the distances protocol from the Distances Request. 
![DistancesRequestUML24sp2v2 drawio](https://github.com/user-attachments/assets/043615c7-d044-471c-a939-daf24272bbf1)

## AI Use
There was no use of AI in our sprint 2.
## Scrums
Complete a new entry for each scrum. Enter the individual task numbers from GitHub, not just the total number of tasks. You may include the team member's initials with each task to track individual progress.


|weekday | mm/dd | Tasks completed | Tasks in progress | Impediments|
|--------|-------|-----------------|-------------------|------------|
|Tuesday|2/11|created Issues (Entire team)|||
|Thursday|2/13| #120, 122, 123(LA)|Add places, dupe issues, errors with merges/ understanding running on server no errors, errors after push|
|Sunday|2/16|#133, 145, 137, 116(LA) #117(ED) #138(ED) |||
|Tuesday|2/18|#92,93,94 (LA) ||Bulk completed issues need to go back and recommit/pull to separate branches and upload|
|Thursday|2/20|#83(LA); #197(ED); #109, #107 (EH); #161, #102 (AF)|||
|Sunday|2/23||Going through the tasks and removing the test case tasks.||
|Tuesday|2/25||#120, #133 (LA); #188 (AH)||





## Review
### Epics completed
* Distances Formulas
### Epics not completed
* Distances Protocol

#  Distances Protocol
* The protocol epic implements the basic Restful API Request for distances using a Config Request that lists the features and formulas. The DistancesRequest class returns distances between locations provided in the request by utilizing a variety of parameters such as places, earthRadius, formula, and distances.
# Distances Formulas
* The formula epic implements different Great Circle Distance formulas to allow us to compare the formulas to choose the most suitable. The interface of Distance Calculator is comprised of the Vincenty Calculator, the Haversine Calculator, and the Cosines Calculator. All the calculators will be implemented using the distances protocol from the Distances Request. 

## Retrospective
### Things that went well
This sprint we all were able to communicate well, and worked with one another to troubleshoot any issues we were having. Despite having more tasks than we should have had, everyone on the team was able to successfully complete their assigned tasks with minimal issues. Everyone on the team also did well with communicating about pull requests, as well as updating any code that could not be immediately merged upon review. Overall, this sprint allowed us to improve our communication, as well as address any ways that we as a team would be able to work more efficiently in the future in regards to code coverage, communication, and division of tasks amongst team-members.

### Things that we need to improve
Throughout this sprint, we identified a couple of areas where improvements could be made. To begin, we realized that we were creating too many tasks and accidentally inflating our numbers for pull requests - which was not our intention. We merely thought that a separate task should have been made for each addition. Additionally, we ran into some trouble with testing. There were some instances where we coded the independently of the tasks by creating a separate task for it or simply lacked the test and did not code it. I believe this was due to a lack of understanding, which has now been rectified. Furthermore, the outlying issues we encountered was when certain classes were merged that inherited classes that were not yet completed, and when pull requests (PR) were merged that overwrote another's PR which made theirs nullified.

### One thing we will change next time.
In the sprints that follow, we will ensure that well-rounded tasks are created that include a background of what the task entails. These backgrounds will include information that includes but is not limited to: Where the task needs to be implemented, what additional factors must be considered and completed besides the larger issue (of what it's named), what tasks should be included and considered, and what features must be done **before** the completion of that issue. These improvements in our process will allow us to avoid confusion regarding what the task includes and avoid overwriting someone else's work that may be waiting to be merged. 