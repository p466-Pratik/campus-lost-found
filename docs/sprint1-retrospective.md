# Sprint 1 Review and Retrospective

## Completed
- Account registration
- Login/logout
- Report found item
- Browse found items
- SQLite persistence
- Validation
- Automated controller/repository tests

## Planned but not completed
All stories committed to Sprint 1 were completed. Features from the larger MVP, such as item search, claims, claim approval, notifications, and staff pickup processing, were intentionally left in the backlog for later sprints because they were outside the scope of this initial vertical slice.

## What went well
Keeping Sprint 1 focused on one complete end-to-end workflow worked well. It allowed the application to connect the user interface, Spring MVC controllers, repositories, SQLite database, validation, and Thymeleaf views without trying to build the entire MVP at once. Breaking the work into a small set of related stories also made it easier to test the workflow from account creation through reporting and viewing a found item.

## What caused difficulty
The main difficulty was getting the project configuration and persistence layer working correctly, especially the SQLite and JPA setup. Some time was also spent making sure the Maven configuration, validation, database persistence, and tests all worked together correctly before the stories could be considered complete.

## Improvement next sprint
For the next sprint, each committed user story will be broken into smaller implementation tasks before coding begins. Those tasks will be tracked more actively in Jira as they move from To Do to In Progress to Done. This should make progress easier to monitor, expose blockers earlier, and make the remaining work for each story clearer throughout the sprint.
