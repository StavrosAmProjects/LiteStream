package androidx.media3.datasource;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface HttpDataSource extends DataSource {
    class HttpDataSourceException extends IOException {
        public HttpDataSourceException(String message, Throwable cause) { super(message, cause); }
    }

    final class InvalidResponseCodeException extends HttpDataSourceException {
        public final int responseCode;
        public final String responseMessage;
        public final Map<String, List<String>> headerFields;

        public InvalidResponseCodeException(int responseCode, String responseMessage, IOException cause, Map<String, List<String>> headerFields) {
            super("Response code: " + responseCode, cause);
            this.responseCode = responseCode;
            this.responseMessage = responseMessage;
            this.headerFields = headerFields;
        }
    }
}
