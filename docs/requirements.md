# Requirements

**v0.1 · December 21, 2026** — Agreed discovery requirements and clarified rules. MVP scope and implementation decisions remain open; features below are not claims of completed work.

[Problem & use cases](problem.md) · [Project overview](../README.md)

## Functional requirements

### Capture & organize

- **FR-01:** Create, view, edit, and soft-delete notes.
- **FR-02:** Assign multiple tags to a note.
- **FR-03:** Create notes from predefined or custom templates, such as plain text, checklists, and lesson notes.
- **FR-04:** Create, view, edit, and delete tags.
- **FR-05:** Organize tags in a hierarchy with multiple parents.
- **FR-06:** Browse tags and associated notes; opening a parent displays descendant tags. Descendant-note filtering remains open.
- **FR-07:** Configure reminders for each untagged note.
- **FR-08:** Create, view, edit, and delete custom templates.

### Recover & find

- **FR-09:** Move soft-deleted notes to trash.
- **FR-10:** View, restore, or permanently delete trashed notes.
- **FR-11:** Automatically delete notes permanently after 30 days in trash.
- **FR-12:** Search note titles and contents.

### Future capabilities — priority undecided

- **FR-13:** Write notes using rich text and blocks.
- **FR-14:** Turn audio into notes using speech recognition and AI.
- **FR-15:** Polish notes with AI assistance.
- **FR-16:** Receive AI suggestions for applying saved knowledge.
- **FR-17:** View the tag hierarchy graphically.
- **FR-18:** Receive spaced repetition reminders and mark them as reviewed.
- **FR-19:** Access PKS on web and mobile.
- **FR-20:** Synchronize data across platforms.

## Business rules

- **BR-01 · Tag parents:** A tag may have multiple parents.
- **BR-02 · Tag browsing:** Opening Health shows Sleep beneath it. Whether Health also includes all descendant notes needs confirmation.
- **BR-03 · Untagged reminders:** Schedule reminders independently for each untagged note, with configurable intervals.
- **BR-04 · Tag deletion:** Children inherit the deleted tag's parents. Remove the deleted tag from associated notes; notes left without tags become eligible for categorization reminders.
- **BR-05 · Trash:** Permanently delete notes after exactly 30 days in trash.
- **BR-06 · Template changes:** Editing a template never changes notes already created from it.
- **BR-07 · Review:** Notify the user to review a specific note and let them mark that reminder as reviewed. No quizzes, recall scoring, or additional assessments are required.

## Tag hierarchy example

```mermaid
graph TD
    Health[Health] --> Sleep[Sleep]
    Productivity[Productivity] --> Sleep
```

Sleep is one tag shared by two parents. This is not a strict tree; it would be a directed acyclic graph if cycles are prohibited.

## Open decisions

- **MVP:** Which requirements belong in the first release?
- **Cycles:** Prohibit circular tag relationships? Recommended, not yet approved.
- **Parent filtering:** Include all descendant notes, or only show descendant tags alongside directly tagged notes?
- **Tag deletion:** What happens to children when deleting a root tag? How should duplicate parent relationships be handled?
- **Review schedule:** What spaced repetition intervals should apply?

Source: [December 21 discovery decisions](https://app.notion.com/p/43c398c3eba1816cb4e8ead3b3e04734).
