package androidx.media3.exoplayer;

public interface Renderer {
    int getTrackType();
    void render(long positionUs, long elapsedRealtimeUs);
}
