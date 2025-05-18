# Sprint 3
Product Goal: **An easy-to-use, mobile, trip planning application that satisfies a global audience.**

Sprint Goal: The goal for this sprint is to correct the summation of our distances (Continuation from Sprint 2) and to produce shorter trips utilizing the Tour design using a greedy search algorithm.

Sprint Leader: Adelle Ferris

## Definition of Done
* The Increment release for v3.3 was created as a GitHub Release and deployed on black-bottle under SPRINT.
* The sprint wiki document is updated with planned epics, scrums, metrics, reviews, retrospectives, and designs.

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
* Planned: [5] epics, [16] tasks, [21] story points
* Completed: [2] epics,  [13] tasks,  [13] story points

## Planned Epics
* Construction: The goal is to create a nearest neighbor algorithm which re-orders a list of places to create a tour with a shorter cumulative distance.
* Concurrency: Concurrency increases the speed of optimization algorithms. The construction and improvement for each starting city is a separate task preformed on a separate thread. Concurrency will also be used in the threeOpt algorithm. 
* twoOpt: An improvement algorithm that reduces the cumulative distance in the tour. It works slower than the nearest neighbor algorithm but faster than threeOpt. Works by reversing segments until no further improvements can be made. Time complexity is O(n^3).
* threeOpt: Another improvement algorithm that reduces the distance of a tour. It is slower than twoOpt. Works by reversing two segments simultaneously until no further improvements can be found. Time complexity is O(n^4).

##
![RestfulAPIsequence drawio](https://github.com/CSU-CS-314-Spring-2025/product/raw/main/images/TourRequestUML25sp.drawio.png)

## AI Use
There was no use of AI in our sprint 3.
## Scrums
Complete a new entry for each scrum. Enter the individual task numbers from GitHub, not just the total number of tasks. You may include the team member's initials with each task to track individual progress.


|weekday | mm/dd | Tasks completed | Tasks in progress | Impediments|
|--------|-------|-----------------|-------------------|------------|
|Tuesday|3/5|created Issues and updated Wiki assigned first tasks (Entire team)|||
|Tuesday|3/11||||
|Wednesday|3/12||||
|Tuesday|3/25|#222,#221, #224, #231, #223, #226, #225, #239, #238, #240, #227|#228||
|Wednesday|3/26| #253, #254, #255, #256, #257|#258||
|Thursday|3/27|#258, #259|||

## Review
### Epics completed
* Distances (Sprint 2 - fixed) 
* Protocol
- This epic implements the basic request-response structure for tour generation without optimizing the tour order. 
* Construction
- This epic builds a shorter tour using the nearest neighbor by creating a fast greedy solution to the TSP. 
### Epics not completed
* Improvement 2-opt
- This epic enhances the tours that are generated in the construction phase by applying a second optimization check, which removes route crossing.
* Improvement 3-opt
- This epic improves the tours even more by iteratively finding out the best route but takes longer.
* Shorter: Concurency
- This speeds up the tour calculations by running it across multiple processors via threading. 

## Retrospective
### Things that went well
We really utilized other groups this time to gain a better understanding of our task. This is what got us through this sprint. We also met with Dave to fix our Vincenty calculator. Additionally, we are good at letting the other know when they have a PR and being respectful around each others time. 
### Things that we need to improve
We didn't meet too frequently, and our original chosen sprint leader was MIA. Additionally, having multiple eyes on code instead of a glance and merging it will allow errors to be corrected and improvements to not have to be made in the middle of a sprint or at the start of one. 
### One thing we will change next time.
Next time we will actually look at one another's code and if it makes sense in terms of the greater project in lieu of simply a quick look over and merging it. 