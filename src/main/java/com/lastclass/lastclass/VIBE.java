package com.lastclass.lastclass;

public class VIBE {
    private String song1;
    private String artist1;
    private String song2;
    private String artist2;
    private String song3;
    private String artist3;

    private String vibeName;
    private String vibeDescription;
    private String color;
    private int loveCount = 0;

    public void generateVibe() {
        String combined = (song1 + artist1 + song2 + artist2 + song3 + artist3).toLowerCase();

        if (containsAny(combined, "taylor", "swift")) {
            vibeName = "Lovercore 💕";
            vibeDescription = "Soft aesthetics, journals, late night deep thoughts, and main character energy.";
            color = "#ffc0cb";
        } else if (containsAny(combined, "drake", "the weeknd", "daniel caesar")) {
            vibeName = "Late Night Feels 🌙";
            vibeDescription = "You thrive at 1AM. Deep convos, chill vibes, emotional playlists.";
            color = "#a29bfe";
        } else if (containsAny(combined, "travis", "scott", "lil tecca", "lil mabu")) {
            vibeName = "Hype Beast Mode 🔥";
            vibeDescription = "You live for the drop. Energy at 100%, life of the party, and always on aux.";
            color = "#ff7675";
        } else if (containsAny(combined, "tyler the creator", "tyler", "earl", "frank ocean")) {
            vibeName = "Alt Cool 🧃";
            vibeDescription = "You’ve got unmatched style, creative mind, and you're lowkey iconic.";
            color = "#81ecec";
        } else if (containsAny(combined, "sza", "jhené", "kehlani")) {
            vibeName = "Soft but Powerful ✨";
            vibeDescription = "Emotional but in control. Self-love, healing, and R&B energy.";
            color = "#f9c6d3";
        } else if (containsAny(combined, "benson", "boone", "noah kahan", "lewis capaldi")) {
            vibeName = "Indie Sad Boi 🌧️";
            vibeDescription = "Feels everything deeply. A cozy hoodie, rainy window, and acoustic strumming type beat.";
            color = "#dfe6e9";
        } else {
            vibeName = "Mystery Mix 🌀";
            vibeDescription = "You don’t fit in a box. You vibe to whatever feels right, and that’s magic.";
            color = "#8fd3f4";
        }
    }

    // Helper method
    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    // Getters and Setters

    public String getSong1() { return song1; }
    public void setSong1(String song1) { this.song1 = song1; }

    public String getArtist1() { return artist1; }
    public void setArtist1(String artist1) { this.artist1 = artist1; }

    public String getSong2() { return song2; }
    public void setSong2(String song2) { this.song2 = song2; }

    public String getArtist2() { return artist2; }
    public void setArtist2(String artist2) { this.artist2 = artist2; }

    public String getSong3() { return song3; }
    public void setSong3(String song3) { this.song3 = song3; }

    public String getArtist3() { return artist3; }
    public void setArtist3(String artist3) { this.artist3 = artist3; }

    public String getVibeName() { return vibeName; }
    public void setVibeName(String vibeName) { this.vibeName = vibeName; }

    public String getVibeDescription() { return vibeDescription; }
    public void setVibeDescription(String vibeDescription) { this.vibeDescription = vibeDescription; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getLoveCount() { return loveCount; }
    public void setLoveCount(int loveCount) { this.loveCount = loveCount; }
    public void incrementLoveCount() { this.loveCount++; }
}
