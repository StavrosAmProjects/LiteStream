package androidx.media3.exoplayer.upstream;

public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {
    private final int minLoadableRetryCount;
    public DefaultLoadErrorHandlingPolicy() { this(3); }
    public DefaultLoadErrorHandlingPolicy(int minLoadableRetryCount) { this.minLoadableRetryCount = minLoadableRetryCount; }

    @Override public long getRetryDelayMsFor(LoadErrorInfo info) {
        if (info.errorCount > minLoadableRetryCount) return Long.MIN_VALUE + 1; // C.TIME_UNSET
        return Math.min((info.errorCount - 1) * 1000L, 5000L);
    }
}
