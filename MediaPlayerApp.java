interface MediaPlayer {
    void play();
    void pause();
    void stop();
}

class AudioPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Audio: Playing music.");
        System.out.println("Status: " + status);
    }

    public void pause() {
        status = "Paused";
        System.out.println("Audio: Music paused.");
        System.out.println("Status: " + status);
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Audio: Music stopped.");
        System.out.println("Status: " + status);
    }
}

class VideoPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Video: Playing movie.");
        System.out.println("Status: " + status);
    }

    public void pause() {
        status = "Paused";
        System.out.println("Video: Movie paused.");
        System.out.println("Status: " + status);
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Video: Movie stopped.");
        System.out.println("Status: " + status);
    }
}

class OnlineStreamingPlayer implements MediaPlayer {
    String status = "Stopped";

    public void play() {
        status = "Playing";
        System.out.println("Streaming: Playing online content.");
        System.out.println("Status: " + status);
    }

    public void pause() {
        status = "Paused";
        System.out.println("Streaming: Online content paused.");
        System.out.println("Status: " + status);
    }

    public void stop() {
        status = "Stopped";
        System.out.println("Streaming: Online content stopped.");
        System.out.println("Status: " + status);
    }
}

public class MediaPlayerApp {
    public static void main(String[] args) {

        MediaPlayer audio = new AudioPlayer();
        MediaPlayer video = new VideoPlayer();
        MediaPlayer streaming = new OnlineStreamingPlayer();

        System.out.println("--- Audio Player ---");
        audio.play();
        audio.pause();
        audio.stop();

        System.out.println("\n--- Video Player ---");
        video.play();
        video.pause();
        video.stop();

        System.out.println("\n--- Online Streaming Player ---");
        streaming.play();
        streaming.pause();
        streaming.stop();
    }
}