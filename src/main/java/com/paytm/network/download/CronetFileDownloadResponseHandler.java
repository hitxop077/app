package com.paytm.network.download;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/paytm/network/download/CronetFileDownloadResponseHandler;", "Lcom/paytm/network/download/FileDownloadResponseHandler;", "Lcom/paytm/network/download/FileDownloadRequest;", "networkDownloadRequest", "Lcom/paytm/network/download/RetryListener;", "retryListener", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/network/download/BaseResponse;", "fileDownloadReceiveCallback", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/RetryListener;Lkotlinx/coroutines/flow/AliKj1I;)V", "Lorg/chromium/net/UrlRequest;", "request", "Lorg/chromium/net/UrlResponseInfo;", "response", "", "onConnectionEstablished", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;)Z", "Ljava/nio/ByteBuffer;", "byteBuffer", "onResponseReceived", "(Lorg/chromium/net/UrlResponseInfo;Ljava/nio/ByteBuffer;)Z", "Ljava/lang/Exception;", "exception", "", "onFailed", "(Ljava/lang/Exception;)V", "Lkotlinx/coroutines/flow/AliKj1I;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetFileDownloadResponseHandler extends FileDownloadResponseHandler {
    private final AliKj1I fileDownloadReceiveCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CronetFileDownloadResponseHandler(FileDownloadRequest networkDownloadRequest, RetryListener retryListener, AliKj1I fileDownloadReceiveCallback) {
        super(networkDownloadRequest, retryListener, fileDownloadReceiveCallback);
        Intrinsics.checkNotNullParameter(networkDownloadRequest, "networkDownloadRequest");
        Intrinsics.checkNotNullParameter(retryListener, "retryListener");
        Intrinsics.checkNotNullParameter(fileDownloadReceiveCallback, "fileDownloadReceiveCallback");
        this.fileDownloadReceiveCallback = fileDownloadReceiveCallback;
    }

    public final boolean onConnectionEstablished(UrlRequest request, UrlResponseInfo response) {
        boolean zOnConnectionEstablished = super.onConnectionEstablished(response != null ? BaseResponse.FileDownloadResponse.INSTANCE.getFileDownloadResponse(response) : null);
        if (!zOnConnectionEstablished && request != null) {
            request.cancel();
        }
        return zOnConnectionEstablished;
    }

    public final void onFailed(Exception exception) {
        String message;
        if (exception == null || (message = exception.getMessage()) == null) {
            message = "unknown error onFailed";
        }
        super.onFailed(message);
    }

    public final boolean onResponseReceived(UrlResponseInfo response, ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            writeByteBuffer(byteBuffer);
            return true;
        }
        ErrorType errorType = ErrorType.DOWNLOAD_ERROR;
        BaseResponse.FileDownloadResponse networkDownloadResponse = getNetworkDownloadResponse();
        if (networkDownloadResponse == null) {
            networkDownloadResponse = new BaseResponse.FileDownloadResponse(-1, MapsKt.emptyMap());
        }
        BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError = createNetworkDownloadError(errorType, networkDownloadResponse, "Response ByteBuffer is null");
        FileDownload.INSTANCE.sendError(getNetworkDownloadRequest(), fileDownloadErrorCreateNetworkDownloadError);
        this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError);
        return false;
    }
}
