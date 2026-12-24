package androidx.media3.datasource;

import java.util.ArrayList;

public abstract class BaseDataSource implements DataSource {
    private final boolean isNetwork;
    private final ArrayList<TransferListener> listeners = new ArrayList<>();
    private DataSpec dataSpec;

    protected BaseDataSource(boolean isNetwork) { this.isNetwork = isNetwork; }

    @Override public final void addTransferListener(TransferListener l) { if (!listeners.contains(l)) listeners.add(l); }

    protected final void transferInitializing(DataSpec ds) { dataSpec = ds; for (TransferListener l : listeners) l.onTransferInitializing(this, ds, isNetwork); }
    protected final void transferStarted(DataSpec ds) { dataSpec = ds; for (TransferListener l : listeners) l.onTransferStart(this, ds, isNetwork); }
    protected final void bytesTransferred(int n) { for (TransferListener l : listeners) l.onBytesTransferred(this, dataSpec, isNetwork, n); }
    protected final void transferEnded() { for (TransferListener l : listeners) l.onTransferEnd(this, dataSpec, isNetwork); }
}
