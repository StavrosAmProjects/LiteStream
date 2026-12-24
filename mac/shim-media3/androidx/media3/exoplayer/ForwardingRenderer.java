package androidx.media3.exoplayer;

public class ForwardingRenderer implements Renderer {
    private final Renderer renderer;
    public ForwardingRenderer(Renderer renderer) { this.renderer = renderer; }
    @Override public int getTrackType() { return renderer.getTrackType(); }
    @Override public void render(long positionUs, long elapsedRealtimeUs) { renderer.render(positionUs, elapsedRealtimeUs); }
}
