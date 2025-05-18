t26 Summary
Read the instructions at the end of this page first!


Category Area | Level 1 | Level 2 | Level 3 | INI
-- | -- | -- | -- | --
Configuration Management | Always | Usually | - | AF |
Technical Solution | Always | Always | Usually | AH |
Production Integration | Always | Usually | Usually | AH |
Verification and Validation | Always  | Usually  | Usually | ED |
Peer Reviews | Always | Usually |  Usually | ED | |
Requirements Development & Management | Always | Usually | Usually | AH |
Estimation | Always | Always | Always | AF |
Planning | Always  |  Always | Usually | ED |
Monitor and Control | Always  |  Usually | Usually  | EH |
Process Quality Assurance |  Always | Usually  | Always | EH |

### Evidence

#### Configuration Management

#.# | Supporting Evidence | INI
-- | -- | --
1.1 | We use GitHub to track code via pull requests on separate branches and teammate reviews before merging the code into the main branch. | AF
2.1 | We host team meetings to discuss what needs to be done and create descriptions for tasks to decide what needs to be done. | AF
2.2 | We have kept each sprint's Wiki updated in GitHub and the main code updated as work has been done. | AF
2.3 | We release a new version (v1.1, v2,2, ...) after each sprint (both at halfway and finish) to check feature operation and client use. | AF
2.4 | GitHub issues are utilized to identify implementations and changes needed within the source code. | AF
2.5 | GitHub Wiki has been updated as we've gone along, making sure that the table reflects what everyone has done and when it was completed. | AF
2.6 | Code inspections are conducted each sprint to clean up code and identify any errors within a segment or file, these are listed in the GitHub Wiki in the side table. | AF

#### Technical Solution
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | solutions to meet requirements were done for all sprints, and requirements were fully met in sprints 1 and 2 as seen in the releases | AH
2.1 | The design aspect of this was already completed by the cs314 staff. We just needed to bring their design to realization | AH
2.2 | As a team we always communicated about are understanding of the design. One such issue that was identified and fixed was to change the improvement method to return type Places | AH
2.3 | Whenever someone was unclear about how a certain area of our code worked, we were able to talk with a teammate who had already finished their part, or use their code as reference | AH
3.1 | The cs314 staff provided criteria for the design decisions they made and provided to us. | AH
3.2 | We often had to develop alternative solutions such as changing return types, or creating helper methods | AH
3.3 | We often used build or reuse analyses whether it was creating the calculator methods by hand or re-using parts of one optimizer that another teammate created to help build two optimizer | AH
3.4 | We did not usually select different solutions for the overall design itself | AH
3.5 | The cs314 team was responsible for providing any necessary information needed to implement the design, not us | AH
3.6 | Designing the interfaces on the client side was something we were not responsible for | AH

#### Product Integration
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | Sprint one calculators, one optimization, find epic, are all solutions that were assembled and delivered to the customer | AH
2.1 | The integration strategy of testing, connecting to the API, and adding to supported features was always used for every supported feature added to our code | AH
2.2 | the integration environment was maintained and updated for every added feature, we do indeed use it as well | AH
2.3 | the integrations environment was always maintained and updated for new procedures and components this can be seen in all our releases | AH
2.4 | Tests for each file are made and no program is merged to main endless it has been verified and tested for | AH
2.5 | The integrated components are always tested beforehand to ensure that they work with the overall design, this is seen in our postman tests | AH
2.6 | Just as was said for 2.1: The integration strategy of testing, connecting to the API, and adding to supported features was always used for every supported feature added to our code | AH
3.1 | The coverage, completeness, and consistency was examined in our code review and is also checked in our git repo thanks to the cs314 team | AH
3.2 | This was not done by us, the cs314 team is in charge of client side interfaces and connection to blackbottle | AH
3.3 | This was done by every sprint leader before the demo, they would check to insure the new features are integrated correctly by trying them out on their personal machine | AH
#### Verification and Validation

#.# | Supporting Evidence | INI
-- | -- | --
1.1| Automated unit tests, Postman integration tests, and JUnit tests | ED  
1.2| JUnit tests run on the client side | ED
2.1| Deliberately chose which components to verify/validate by making unit tests to test individual methods| ED
2.2| JUnit tests are run before client launches and is merged with main. | ED
2.3| Verification and Validation were followed most of the time. Postman weren't implemented very often.| ED
3.1| Provided by TAs and 314 course. | ED
3.2| Provided by TAs and 314 course. | ED
#### Peer Reviews
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | Issues and pull request| ED
2.1 | Team Meetings every Sunday, Tuesday and Thurday as well as Wiki updated| AF
2.2 | The project board, including the burndown chart| AF
2.3 | GitHub assignments for peer reviews| AF
2.4 | GitHub merging must be reviewed by a peer before it's allowed to pass and be merged to main| AF
3.1 | Class attendance where we go over team issues, common errors, and the Spaghetti awards at each demo. | AF

#### Requirements Management and Development

#.# | Supporting Evidence | INI
-- | -- | --
1.1 | The requirements were recorded in the student/guide repository | --
2.1 | We did not discuss what the stakeholders' needs were, instead the cs314 staff did and gave us instructions | AH
2.2 | The cs314 staff after examining stakeholder needs gave us requirements. This was not done by us | AH
2.3 | Everyone on our team gained an understanding of the requirements before they started coding. It is impossible to write code for something you don't understand. | AH
2.4 | Our team "Obtained commitment" from each other when we marked ourselves down as an assignee for a task | AH
2.5 | Github automatically records the trackability for requirements, activities, and work products. If there was ever an issue we could always find where that issue first arrived | AH
2.6 | We always ensured that our plans and activities regarding the code remained consistent with requirements. We never made any dummy tasks to try to cheat the system | AH
3.1 | The cs314 staff kept requirements for each sprint updated | AH
3.2 | We developed "operational concepts and scenarios" when we implemented our postman tests into the code | AH
3.3 | For assignments regarding our sprint plans we had to allocate all the requirements to our project board in our git repo | AH
3.4 | The cs314 staff was responsible for the client-side interface and black bottle | AH
3.5 | The cs314 staff was responsible for ensuring the requirements they gave us were correct | AH
3.6 | The cs314 staff was responsible for balancing stakeholder needs and constraints | AH
3.7 | the cs314 staff was responsible for ensuring that the requirements they gave us were correct | AH

#### Estimation
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | In each task, we assign a number based on how much code has to be written, giving everyone an idea of how difficult that task will be due to the attached story point. | AF
2.1 | Full itinerary of what will be completed in the Sprint # pages in the GitHub Wiki, updates are applied to the project board as needed. | AF
2.2 | In the scrum table, we identify what has been completed and what is in progress. The story points on the project board reflect the current work and how large of an assignment it is. | AF
2.3 | We meet every Sunday, Tuesday, and Thursday outside of class scrums to discuss what we are doing and what we will do. We edit the tasks in these meetings as needed to reflect the work associated with each task, which includes creating new tasks as needed. | AF
3.1 | Story points in GitHub are used to record the amount of work necessary and the length of code associated. | AF
3.2 | Using the sprint-specific Burnup chart, we can track how many tasks have been completed in each sprint and sprint half, allowing for continuity within our work and an idea of how to break up features. | AF


#### Planning
| #.# | Supporting Evidence | INI |
| --- | --- | --- |
| 1.1 | Tasks were created as issues ahead of time and updated on the project storyboard. | ED |
| 1.2 | Tasks were assigned throughout each sprint before being completed. | ED |
| 2.1 | Completed tasks were transferred to the in-progress and completed column of the storyboard | ED |
| 2.2 | Guide Wiki provided topics and relevant diagrams for required knowledge in each Sprint. | ED |
| 2.3 | Storyboard is kept organized and up-to-date with completed tasks. | ED |
| 2.4 | Scheduled reviews with different stakeholders every week to monitor progress | ED |
| 2.5 | Team meetings every Sunday, Tuesday and Thursday | AF |
| 2.6 | Tasks are broken into small objectives to ensure they can be easily achieved in a reasonable amount of time | ED |
| 2.7 | UML Diagrams are created to ensure consistent structure and uniform variable names and logic | ED |
| 2.8 | Class attendance where we go over common team errors, how teams are performing and demos with stakeholders | AF |
| 3.1 | Followed UML Diagrams and procedures illustrated in the guide wiki | ED |
| 3.2 | Project task board and the burndown chart | AF |
| 3.3 | Improvement meetings for code | AF |
| 3.3 | Sprint plans and Wiki updates at the start of a sprint | AF |

#### Monitor and Control
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | Complete tasks are moved from the 'Backlog' to the 'Task Complete' section.| EH
1.2 | During team meetings we discuss any bugs or problems we run into, and if needed create new tasks to fix them. | EH
2.1 | Wiki page has a tasks/story points planned vs tasks/story points completed section. | EH
2.2 | Each team member is assigned a similar number of tasks to complete each sprint| EH
2.3 | Make multiple releases for halfway and finish, and update wiki with the current release version | EH
2.4 | Move tasks that will not be completed from 'Backlog' to 'Icebox' so that they can be finished in a future sprint. | EH
3.1 | Create tasks in the backlog that reflect the plan, and document the plan in the Wiki by listing the epic descriptions and their UML diagrams.| EH
3.2 | Note in tasks when other tasks must be completed first. | EH
3.3 | Unit testing and Postman to identify the server works as expected | EH
3.4 | Discuss areas where we lost points in the mid-sprint grading during Scrum meetings and create Github issues to resolve them.| EH

#### Process Quality Assurance
#.# | Supporting Evidence | INI
-- | -- | --
1.1 | In the sprint retrospective section of the wiki we identify areas where we found process issues and propose how we could resolve this in future sprints.| EH
2.1 | Use Postman to validate schema compliance | EH
2.2 | Qlty bot flags linting errors, and Postman tests verifying functional requirements | EH
2.3 | Pull Request approvals to review UML and Qlty compliance, and comments if followup is needed| EH
2.4 | Code inspections to find and resolve code faults.| EH
3.1 | We update the wiki page with areas in which we could improve, and how we could perform better in future sprints.| EH
### Improvements


#### Configuration Management
#.# | Supporting Evidence | INI
-- | -- | --
2.3 | Ensure that everyone creates a release | AF
2.5 | There should be better descriptions under the tasks so we're informed about what must be done | AF

#### Technical Solution

#.# | Supporting Evidence | INI
-- | -- | --
2.1 | to improve this we could get started on code earlier | AH
2.2 | take a closer look to ensure we dont need to add tasks later | AH
2.3 | The team could have communicated more if they think they can help others | AH
3.2 | No improvment needed, we often changed things to make them work | AH
3.3 | no improvement, endless we want to pay someones AI to do it all | AH


#### Product Integration
#.# | Supporting Evidence | INI
-- | -- | --
2.1 | We could have adhered to the code strategies instead of re-working a solution | AH
2.3 | add tests before code implementation | AH
2.4 | no improvements, after i messed up vincenty we did not repeat my mistake | AH
2.6 | could have adhered to the guide more instead of making our own solutions | AH



#### Verification and Validation
#.# | Supporting Evidence | INI
-- | -- | --
2.3 | There were times where we would occasionally forget to ensure validation with others and accidentally merge or not look at the code carefully before merging to main which we had to fix later.  | AF
3.1 | We had to meet eventually to reevaluate how we verified and validated things because our code was not performing well on the testing end of things. | AF

#### Peer Reviews
#.# | Supporting Evidence | INI
-- | -- | --
2.3 | We had to meet with Dave eventually because we were not accurately reviewing each others work which was leading to errors in our code. After which, things got better.  | AF
3.1 | We could have communicated with our teammates more regarding what was wrong in our code and what should be fixed. | AF

#### Requirements Management and Development
#.# | Supporting Evidence | INI
-- | -- | --
2.2 | We could improve by making sure all the tasks are accurate off the bat | AH
2.4 | no improvements, everyone does what they say they will do | AH
2.6 | We should read the guide more thoroughly | AH
3.2 | we did this in co-brews etc | AH
3.3 | We should read the guide more thoroughly | AH

#### Estimation
#.# | Supporting Evidence | INI
-- | -- | --
2.1 | Ensure one is informed as to the scale of the task and update if needed | AF


#### Planning
#.# | Supporting Evidence | INI
-- | -- | --
2.5 | I don't know if we planned the transitions very well, it felt like we were rushed to finish sprints a lot or had to icebox certain items because of time constraints so that could have been managed better. | AF
3.2 | We created the Sprint plan each sprint but sometimes we didn't follow certain aspects of clean code which hurt us in the long run as we had to fix it later. | AF
#### Monitor and Control
#.# | Supporting Evidence | INI
-- | -- | --
2.4 | Be more consistent with evaluating when a task will not get completed so we can move it to the backlog and work on other tasks | EH
3.3 | Each team member create more Postman tests; be more thorough in testing to help catch bugs | EH

#### Process Quality Assurance
#.# | Supporting Evidence | INI
-- | -- | --
2.1 | Each team member create more Postman tests to check for bugs | EH
2.2 | When we see Qlty flags, create fixes for them to ensure compliance with coding standards | EH
2.3 | Pull request reviewers could more thoroughly scrutinize code for bugs and Qlty errors and request fixes before merges. | EH
### Instructions
This appraisal captures the team's level of achievement, supporting evidence, and possible improvements of the expected practices for each process area. Each team should copy this form to the team wiki in GitHub. Identify a facilitator for each process area and place their initials in the INI column of the table.

**Before lectures**\
Each student should enter supporting evidence for each process area in this form before the team discussion in class. This information may be duplicates or overlapped. Online students should provide their input on the form before class when possible. Students should comment on all process areas.\
Process artifacts are recorded in GitHub, ZenHub, CodeClimate, or Postman. Do more than just list the tool; you should identify the artifacts created and maintained with it.\
Affirmations by team members of processes performed to produce those artifacts.\
**During lecture**\
The facilitators should lead a discussion of the evidence for their process areas and the team should agree on a rating for each level for that process area, which the facilitator should enter in the table in the Summary section of the form. The levels of achievement should be recorded in the table in the Summary section. The 1.x practices correspond to Level 1, the 2.x practices correspond to Level 2, and the 3.x practices correspond to Level 3. Do not enter a rating for level 3 of Configuration Management since there are no practices. The possible levels you may enter in the table include:\
**Always** > 90% of the time\
**Usually** > 50% of the time\
**Seldom** < 50% of the time\
**Never** < 10% of the time\
The facilitator should lead a discussion of possible improvements for the process area and enter them in the Improvement section of the form