package com.ashish.lld.Iterator;
import java.util.*;

public class Playlist implements Iterable<Song> {
    private ArrayList<Song> songs;

    public Playlist(ArrayList<Song> songs) {
        this.songs = songs;
    }

    @Override
    public Iterator<Song> iterator() {
        return new PlaylistIterator();
    }

    private class PlaylistIterator extends Iterator<Song> {
        private Integer currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < songs.size();
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                System.out.println("No more songs in the playlist.");
                return null;
            }
            return songs.get(currentIndex++);
        }
    }
}
