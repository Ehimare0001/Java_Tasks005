import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary = new Diary("Ehis", "1234");

    @Test
    public void shouldLockDiaryAutomaticallyWhenANewDiaryIsCreated() {
        assertTrue(diary.isLocked());
    }

    @Test
    public void shouldUnlockDiarySuccessfullyWhenUnlockDiaryMethodIsCalled() {
        diary.unlockDiary();

        assertFalse(diary.isLocked());
    }

    @Test
    public void shouldCreateNewDiaryEntrySuccessfullyWhenDiaryIsUnlocked() {
        diary.unlockDiary();

        diary.createEntry("School", "I attended my Java class.");

        Entry entry = diary.findEntryById(1);

        assertNotNull(entry);
        assertEquals("School", entry.getTitle());
        assertEquals("I attended my Java class.", entry.getBody());
    }

    @Test
    public void shouldFindDiaryEntrySuccessfullyWhenAValidEntryIdIsProvided() {
        diary.unlockDiary();

        diary.createEntry("School", "I attended my Java class.");

        Entry entry = diary.findEntryById(1);

        assertNotNull(entry);
        assertEquals(1, entry.getId());
    }

    @Test
    public void shouldRecordDateAndTimeAutomaticallyWhenANewEntryIsCreated() {
        diary.unlockDiary();

        diary.createEntry("School", "I attended my Java class.");

        Entry entry = diary.findEntryById(1);

        assertNotNull(entry.getDateCreated());
    }

    @Test
    public void shouldUpdateExistingDiaryEntrySuccessfullyWhenNewDetailsAreProvided() {
        diary.unlockDiary();

        diary.createEntry("School", "I attended my Java class.");

        diary.updateEntry(1, "My School", "I learned Java today.");

        Entry updatedEntry = diary.findEntryById(1);

        assertEquals("My School", updatedEntry.getTitle());
        assertEquals("I learned Java today.", updatedEntry.getBody());
    }

    @Test
    public void shouldDeleteExistingDiaryEntrySuccessfullyWhenAValidEntryIdIsProvided() {
        diary.unlockDiary();

        diary.createEntry("School", "I attended my Java class.");

        diary.deleteEntry(1);

        assertNull(diary.findEntryById(1));
    }

    @Test
    public void shouldLockDiarySuccessfullyWhenLockDiaryMethodIsCalled() {
        diary.unlockDiary();

        diary.lockDiary();

        assertTrue(diary.isLocked());
    }
}
