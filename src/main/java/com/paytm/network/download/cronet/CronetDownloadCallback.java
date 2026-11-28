package com.paytm.network.download.cronet;

import com.paytm.network.download.CronetFileDownloadResponseHandler;
import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.download.FileDownloaderDefaultValues;
import com.paytm.network.download.RetryListener;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.AliKj1I;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u001c\u0010\u0017J-\u0010\u001f\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!¨\u0006#"}, d2 = {"Lcom/paytm/network/download/cronet/CronetDownloadCallback;", "Lorg/chromium/net/UrlRequest$Callback;", "Lcom/paytm/network/download/FileDownloadRequest;", "networkDownloadRequest", "Lcom/paytm/network/download/RetryListener;", "retryListener", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/network/download/BaseResponse;", "fileDownloadReceiveCallback", "Lcom/paytm/network/download/CronetFileDownloadResponseHandler;", "cronetFileDownloadResponseHandler", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/RetryListener;Lkotlinx/coroutines/flow/AliKj1I;Lcom/paytm/network/download/CronetFileDownloadResponseHandler;)V", "Lorg/chromium/net/UrlRequest;", "request", "Lorg/chromium/net/UrlResponseInfo;", SFMiYa.KEY_SEATS_INFO, "", "newLocationUrl", "", "onRedirectReceived", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/lang/String;)V", "onResponseStarted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "onReadCompleted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/nio/ByteBuffer;)V", "onSucceeded", "Lorg/chromium/net/CronetException;", AddMoneyConstants.THIRD_PARTY_ERROR, "onFailed", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Lorg/chromium/net/CronetException;)V", "Lcom/paytm/network/download/CronetFileDownloadResponseHandler;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetDownloadCallback extends UrlRequest.Callback {
    private static final String TAG = "CronetDownloadCallback";
    private final CronetFileDownloadResponseHandler cronetFileDownloadResponseHandler;

    public /* synthetic */ CronetDownloadCallback(FileDownloadRequest fileDownloadRequest, RetryListener retryListener, AliKj1I aliKj1I, CronetFileDownloadResponseHandler cronetFileDownloadResponseHandler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileDownloadRequest, retryListener, aliKj1I, (i10 & 8) != 0 ? new CronetFileDownloadResponseHandler(fileDownloadRequest, retryListener, aliKj1I) : cronetFileDownloadResponseHandler);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onFailed(UrlRequest request, UrlResponseInfo info, CronetException error) {
        if (error != null) {
            error.getMessage();
        }
        this.cronetFileDownloadResponseHandler.onFailed(error);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(UrlRequest request, UrlResponseInfo info, ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        this.cronetFileDownloadResponseHandler.onResponseReceived(info, byteBuffer);
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        if (request != null) {
            request.read(byteBuffer);
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(UrlRequest request, UrlResponseInfo info, String newLocationUrl) {
        if (request != null) {
            request.followRedirect();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onResponseStarted(UrlRequest request, UrlResponseInfo info) {
        StringsKt.trimIndent("\n            {\n              \"url\":\"" + (info != null ? info.getUrl() : null) + "\",\n              \"statusCode\": \"" + (info != null ? Integer.valueOf(info.getHttpStatusCode()) : null) + "\",\n              \"protocol\": \"" + (info != null ? info.getNegotiatedProtocol() : null) + "\",\n              \"headers\": \"" + (info != null ? info.getAllHeaders() : null) + "\",\n              \"wasCached\": \"" + (info != null ? Boolean.valueOf(info.wasCached()) : null) + "\"\n            }\n            ");
        if (!this.cronetFileDownloadResponseHandler.onConnectionEstablished(request, info)) {
            this.cronetFileDownloadResponseHandler.onCancelled();
        } else if (request != null) {
            request.read(ByteBuffer.allocateDirect(FileDownloaderDefaultValues.BUFFER_SIZE));
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onSucceeded(UrlRequest request, UrlResponseInfo info) {
        this.cronetFileDownloadResponseHandler.onCompleted();
    }

    public CronetDownloadCallback(FileDownloadRequest networkDownloadRequest, RetryListener retryListener, AliKj1I fileDownloadReceiveCallback, CronetFileDownloadResponseHandler cronetFileDownloadResponseHandler) {
        Intrinsics.checkNotNullParameter(networkDownloadRequest, "networkDownloadRequest");
        Intrinsics.checkNotNullParameter(retryListener, "retryListener");
        Intrinsics.checkNotNullParameter(fileDownloadReceiveCallback, "fileDownloadReceiveCallback");
        Intrinsics.checkNotNullParameter(cronetFileDownloadResponseHandler, "cronetFileDownloadResponseHandler");
        this.cronetFileDownloadResponseHandler = cronetFileDownloadResponseHandler;
    }
}
