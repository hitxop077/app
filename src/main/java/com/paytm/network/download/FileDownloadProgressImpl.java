package com.paytm.network.download;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\fJ\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/paytm/network/download/FileDownloadProgressImpl;", "", "progressListener", "Lcom/paytm/network/download/FileDownloadProgressListener;", "<init>", "(Lcom/paytm/network/download/FileDownloadProgressListener;)V", "value", "Lcom/paytm/network/download/FileDownloadByteProgress;", "networkDownloadByteProgress", "getNetworkDownloadByteProgress$networkmodule_release", "()Lcom/paytm/network/download/FileDownloadByteProgress;", "onConnectionEstablished", "", "totalBytesToReceive", "", "onBytesReceived", "bytesReceived", "", "onSaveCompleted", "getCalculatedProgress", "totalBytesReceived", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadProgressImpl {
    private FileDownloadByteProgress networkDownloadByteProgress;
    private final FileDownloadProgressListener progressListener;

    public FileDownloadProgressImpl(FileDownloadProgressListener progressListener) {
        Intrinsics.checkNotNullParameter(progressListener, "progressListener");
        this.progressListener = progressListener;
        this.networkDownloadByteProgress = new FileDownloadByteProgress(0L);
    }

    private final int getCalculatedProgress(long totalBytesReceived, long totalBytesToReceive) {
        double d10 = totalBytesReceived / totalBytesToReceive;
        double d11 = 100;
        int progress = FileDownloadProgress.DOWNLOAD_COMPLETED.getProgress();
        FileDownloadProgress fileDownloadProgress = FileDownloadProgress.DOWNLOAD_STARTED;
        return MathKt.roundToInt((((d10 * d11) * ((double) (progress - fileDownloadProgress.getProgress()))) / d11) + ((double) fileDownloadProgress.getProgress()));
    }

    /* JADX INFO: renamed from: getNetworkDownloadByteProgress$networkmodule_release, reason: from getter */
    public final FileDownloadByteProgress getNetworkDownloadByteProgress() {
        return this.networkDownloadByteProgress;
    }

    public final void onBytesReceived(int bytesReceived) {
        this.networkDownloadByteProgress.updateBytesReceived(bytesReceived);
        this.progressListener.onProgress(getCalculatedProgress(this.networkDownloadByteProgress.getTotalBytesReceived(), this.networkDownloadByteProgress.getTotalBytesToReceive()));
    }

    public final void onConnectionEstablished(long totalBytesToReceive) {
        this.networkDownloadByteProgress = new FileDownloadByteProgress(totalBytesToReceive);
        this.progressListener.onProgress(FileDownloadProgress.CONNECTION_ESTABLISHED.getProgress());
    }

    public final void onSaveCompleted() {
        this.progressListener.onProgress(FileDownloadProgress.ALL_COMPLETED.getProgress());
    }
}
