package practice10;

abstract class MediaItem {
    protected String title;
    protected double sizeMb;
    public MediaItem(String title, double sizeMb) {
        this.title = title;
        this.sizeMb = sizeMb;
    }
    public String getTitle() {
        return title;
    }
    public double getSizeMb() {
        return sizeMb;
    }
}
class VideoFile extends MediaItem {
    private int resolutionHeight;
    private int durationSec;
    public VideoFile(String title, double sizeMb,
                     int resolutionHeight, int durationSec) {
        super(title, sizeMb);
        this.resolutionHeight = resolutionHeight;
        this.durationSec = durationSec;
    }
    public boolean is4K() {
        return resolutionHeight >= 2160;
    }
}
class AudioFile extends MediaItem {
    private int bitrateKbps;
    public AudioFile(String title, double sizeMb, int bitrateKbps) {
        super(title, sizeMb);
        this.bitrateKbps = bitrateKbps;
    }
    public boolean isLossless() {
        return bitrateKbps >= 1000;
    }
}
class EBookFile extends MediaItem {
    private int pageCount;
    public EBookFile(String title, double sizeMb, int pageCount) {
        super(title, sizeMb);
        this.pageCount = pageCount;
    }
}
public class task29 {
    public static double calculatePremiumMediaSize(MediaItem[] items) {
        double totalSize = 0;
        for (MediaItem item : items) {
            if (item instanceof VideoFile video && video.is4K()) {
                System.out.println("Знайдено 4K-відео: " + video.getTitle());
                totalSize += video.getSizeMb();
            }
            else if (item instanceof AudioFile audio && audio.isLossless()) {
                System.out.println("Знайдено Lossless-аудіо: " + audio.getTitle());
                totalSize += audio.getSizeMb();
            }
        }
        return totalSize;
    }
    public static void main(String[] args) {
        MediaItem[] library = {
                new VideoFile("Фільм 4K", 2500, 2160, 7200),
                new VideoFile("Звичайне відео", 800, 1080, 3600),
                new AudioFile("Музика FLAC", 120, 1411),
                new AudioFile("Музика MP3", 15, 320),
                new EBookFile("Java підручник", 8, 450),
                new VideoFile("Фільм Ultra HD", 3000, 4320, 9000)
        };
        double totalSize = calculatePremiumMediaSize(library);
        System.out.println("--------------------------------");
        System.out.println("Сумарний обсяг: " + totalSize + " МБ");
    }
}

