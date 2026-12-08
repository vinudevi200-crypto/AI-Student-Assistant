# Manual Test Plan

## Navigation
- Open every sidebar/mobile navigation item.
- Confirm the active state and page heading update.
- Repeat at 375x812, 768x1024, and 1366x768.

## Dashboard
- Confirm note, pending-task, and session counts match saved records.
- Confirm upcoming sessions and recent notes render or show empty states.

## Notes
- Create a note with title, subject, and content.
- Reload and confirm persistence.
- Search and filter by subject.
- View and delete with confirmation.
- Submit blank required fields and confirm validation.

## Quiz
- Select Java or Python.
- Confirm correct answers are absent before submission.
- Submit mixed answers and compare the result totals.
- Confirm explanation review and restart behavior.

## Planner
- Add a valid session.
- Confirm invalid end time and overlaps are rejected.
- Complete, reopen, and delete a session.

## Tasks
- Add, complete, reopen, and delete a task.
- Confirm pending/completed counts update.

## Profile
- Save name, email, course, and year.
- Reload and confirm persistence.
- Submit invalid email and confirm validation.

## Browser
- Check Chrome, Edge, and Firefox.
- Confirm no major console errors or horizontal overflow.
