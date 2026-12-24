package androidx.media3.exoplayer.upstream;

import java.io.IOException;

public interface LoadErrorHandlingPolicy {
    final class LoadErrorInfo {
        public final IOException exception;
        public final int errorCount;
        public LoadErrorInfo(IOException exception, int errorCount) { this.exception = exception; this.errorCount = errorCount; }
    }

    /** Delay before the next try in ms; C.TIME_UNSET (no retry). */
    long getRetryDelayMsFor(LoadErrorInfo loadErrorInfo);
}
