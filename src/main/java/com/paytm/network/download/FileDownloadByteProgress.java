package com.paytm.network.download;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/paytm/network/download/FileDownloadByteProgress;", "", "totalBytesToReceive", "", "<init>", "(J)V", "getTotalBytesToReceive", "()J", "value", "totalBytesReceived", "getTotalBytesReceived", "updateBytesReceived", "", "bytesReceived", "", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadByteProgress {
    private long totalBytesReceived;
    private final long totalBytesToReceive;

    public FileDownloadByteProgress(long j10) {
        this.totalBytesToReceive = j10;
    }

    public final long getTotalBytesReceived() {
        return this.totalBytesReceived;
    }

    public final long getTotalBytesToReceive() {
        return this.totalBytesToReceive;
    }

    public final void updateBytesReceived(int bytesReceived) {
        this.totalBytesReceived += (long) bytesReceived;
    }
}
