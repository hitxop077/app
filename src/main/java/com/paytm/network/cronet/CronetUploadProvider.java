package com.paytm.network.cronet;

import com.paytm.network.utils.NetworkModule;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/network/cronet/CronetUploadProvider;", "Lorg/chromium/net/UploadDataProvider;", "data", "", "cronetMatrices", "Lcom/paytm/network/cronet/CronetMatrices;", "retryPolicy", "Lcom/paytm/network/cronet/CronetRetryPolicy;", "<init>", "([BLcom/paytm/network/cronet/CronetMatrices;Lcom/paytm/network/cronet/CronetRetryPolicy;)V", RkpDetection.RKP_TAG, "", "isWriteTimerStarted", "", "mUploadBuffer", "Ljava/nio/ByteBuffer;", "getLength", "", p497q7.SFMiYa.READ, "", "uploadDataSink", "Lorg/chromium/net/UploadDataSink;", "byteBuffer", "rewind", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetUploadProvider extends UploadDataProvider {
    private final String TAG;
    private final CronetMatrices cronetMatrices;
    private boolean isWriteTimerStarted;
    private ByteBuffer mUploadBuffer;
    private final CronetRetryPolicy retryPolicy;

    public CronetUploadProvider(byte[] data, CronetMatrices cronetMatrices, CronetRetryPolicy retryPolicy) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cronetMatrices, "cronetMatrices");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.cronetMatrices = cronetMatrices;
        this.retryPolicy = retryPolicy;
        this.TAG = "CronetUploadProvider";
        this.mUploadBuffer = ByteBuffer.wrap(data, 0, data.length).slice();
    }

    @Override // org.chromium.net.UploadDataProvider
    public long getLength() {
        return this.mUploadBuffer.limit();
    }

    @Override // org.chromium.net.UploadDataProvider
    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(uploadDataSink, "uploadDataSink");
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        if (!this.isWriteTimerStarted) {
            this.retryPolicy.startWriteTimer();
            this.isWriteTimerStarted = true;
        }
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }
        if (byteBuffer.remaining() >= this.mUploadBuffer.remaining()) {
            byteBuffer.put(this.mUploadBuffer);
            this.cronetMatrices.setRequestSent(true);
            if (NetworkModule.isIsRequestPersistence()) {
                this.cronetMatrices.setWasRequestSentEverTrue(true);
            }
            if (this.cronetMatrices.getRetryNumber() != 0) {
                int retryNumber = this.cronetMatrices.getRetryNumber();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("RETRY_");
                sb2.append(retryNumber);
            }
            this.cronetMatrices.getUrl();
            this.cronetMatrices.isRequestSent();
            this.cronetMatrices.getWasRequestSentEverTrue();
            this.mUploadBuffer.remaining();
            byteBuffer.remaining();
        } else {
            this.mUploadBuffer.remaining();
            byteBuffer.remaining();
            int iLimit = this.mUploadBuffer.limit();
            ByteBuffer byteBuffer2 = this.mUploadBuffer;
            byteBuffer2.limit(byteBuffer.remaining() + byteBuffer2.position());
            byteBuffer.put(this.mUploadBuffer);
            this.mUploadBuffer.limit(iLimit);
        }
        uploadDataSink.onReadSucceeded(false);
        byteBuffer.remaining();
    }

    @Override // org.chromium.net.UploadDataProvider
    public void rewind(UploadDataSink uploadDataSink) {
        Intrinsics.checkNotNullParameter(uploadDataSink, "uploadDataSink");
        this.mUploadBuffer.position(0);
        uploadDataSink.onRewindSucceeded();
        this.mUploadBuffer.remaining();
    }
}
