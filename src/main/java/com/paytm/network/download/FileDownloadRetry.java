package com.paytm.network.download;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/network/download/FileDownloadRetry;", "", "connectTimeout", "", "writeTimeout", "readTimeout", "maxNumRetries", "backoffMultiplier", "", "<init>", "(IIIIF)V", "getConnectTimeout", "()I", "getWriteTimeout", "getReadTimeout", "getMaxNumRetries", "getBackoffMultiplier", "()F", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadRetry {
    private final float backoffMultiplier;
    private final int connectTimeout;
    private final int maxNumRetries;
    private final int readTimeout;
    private final int writeTimeout;

    public FileDownloadRetry() {
        this(0, 0, 0, 0, 0.0f, 31, null);
    }

    public final float getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final int getMaxNumRetries() {
        return this.maxNumRetries;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public FileDownloadRetry(int i10, int i11, int i12, int i13, float f10) {
        this.connectTimeout = i10;
        this.writeTimeout = i11;
        this.readTimeout = i12;
        this.maxNumRetries = i13;
        this.backoffMultiplier = f10;
    }

    public /* synthetic */ FileDownloadRetry(int i10, int i11, int i12, int i13, float f10, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 60000 : i10, (i14 & 2) != 0 ? 60000 : i11, (i14 & 4) != 0 ? 60000 : i12, (i14 & 8) != 0 ? FileDownloaderDefaultValues.INSTANCE.getDEFAULT_RETRIES() : i13, (i14 & 16) != 0 ? 1.0f : f10);
    }
}
