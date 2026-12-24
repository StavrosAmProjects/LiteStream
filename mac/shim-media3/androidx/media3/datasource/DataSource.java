package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface DataSource {
    interface Factory { DataSource createDataSource(); }

    void addTransferListener(TransferListener transferListener);
    long open(DataSpec dataSpec) throws IOException;
    int read(byte[] buffer, int offset, int length) throws IOException;
    Uri getUri();
    default Map<String, List<String>> getResponseHeaders() { return Collections.emptyMap(); }
    void close() throws IOException;
}
