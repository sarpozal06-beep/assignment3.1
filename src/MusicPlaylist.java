/**
 * A music playlist implemented as a doubly linked list.
 */
public class MusicPlaylist {
    private SongNode head;
    private SongNode tail;
    private SongNode current;

    public MusicPlaylist() {
        head = null;
        tail = null;
        current = null;
    }

    /** Adds a song to the end of the playlist. */
    public void addSong(String title) {
        SongNode newNode = new SongNode(title);
        if (head == null) {
            head = tail = current = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    /** Removes the first song with the given title. */
    public void removeSong(String title) {
        SongNode node = head;
        while (node != null && !node.getTitle().equals(title)) {
            node = node.next;
        }
        if (node == null) {
            System.out.println("The song isn't in the playlist");
            return;
        }

        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;

        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;

        if (current == node) current = node.next != null ? node.next : node.prev;
        node.prev = null;
        node.next = null;
        System.out.println("Removed: " + title);
    }

    /** Moves to the next song, if one exists. */
    public void nextSong() {
        if (current != null && current.next != null) {
            current = current.next;
        } else {
            System.out.println("Already at the last song of the playlist.");
        }
    }

    /** Moves to the previous song, if one exists. */
    public void previousSong() {
        if (current != null && current.prev != null) {
            current = current.prev;
        } else {
            System.out.println("Already at the first song of the playlist.");
        }
    }

    /** Displays the currently selected song. */
    public void displayCurrentSong() {
        if (current == null) System.out.println("No song is currently playing.");
        else System.out.println("Current Song: " + current.getTitle());
    }

    /** Displays all songs from head to tail. */
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("The playlist is empty.");
            return;
        }
        SongNode node = head;
        while (node != null) {
            System.out.print(node.getTitle());
            if (node.next != null) System.out.print(" <-> ");
            node = node.next;
        }
        System.out.println(" <-> END");
    }
}
