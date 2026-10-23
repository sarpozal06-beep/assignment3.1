/**
 * Represents a song in a playlist.
 */
public class SongNode {
    private final String title;
    SongNode prev;
    SongNode next;

    public SongNode(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Song title cannot be empty.");
        }
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
