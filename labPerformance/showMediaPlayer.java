package labPerformance;
interface AudioPlayer{
    void playAudio();
}
interface videoaplayer{
    void playVideo();
}
 class MediaPlayer implements AudioPlayer,videoaplayer {
    public void playAudio(){
        System.out.println("Play Autdio .ha ha");
    }
    public void playVideo(){
                System.out.println("play video .ha ha ha");

    }
    
}
public class showMediaPlayer {

    public static void main(String[] args) {
        MediaPlayer m1 = new MediaPlayer();
        m1.playAudio();
        m1.playVideo();
    }
}
