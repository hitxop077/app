package com.paytm.network.download;

import com.paytm.network.download.writer.FileStoreManager;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.flow.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J%\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/paytm/network/download/FileDownloadResponseHandler;", "Lcom/paytm/network/download/IBaseFileDownloadResponse;", "Lcom/paytm/network/download/FileDownloadRequest;", "networkDownloadRequest", "Lcom/paytm/network/download/RetryListener;", "retryListener", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/network/download/BaseResponse;", "fileDownloadReceiveCallback", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/RetryListener;Lkotlinx/coroutines/flow/AliKj1I;)V", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "networkResponse", "", "isStatusCodeValid", "(Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;)Z", "isContentLengthValid", "onConnectionEstablished", "Ljava/nio/ByteBuffer;", "byteBuffer", "", "writeByteBuffer", "(Ljava/nio/ByteBuffer;)V", "onCompleted", "()V", "", "exceptionMessage", "onFailed", "(Ljava/lang/String;)V", "onCancelled", "Lcom/paytm/network/download/ErrorType;", "errorType", "response", "Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "createNetworkDownloadError", "(Lcom/paytm/network/download/ErrorType;Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;Ljava/lang/String;)Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "Lcom/paytm/network/download/FileDownloadRequest;", "getNetworkDownloadRequest", "()Lcom/paytm/network/download/FileDownloadRequest;", "Lcom/paytm/network/download/RetryListener;", "Lkotlinx/coroutines/flow/AliKj1I;", "", "networkStartTime", "J", "Lcom/paytm/network/download/FileDownloadProgressImpl;", "networkDownloadProgress", "Lcom/paytm/network/download/FileDownloadProgressImpl;", "networkDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "getNetworkDownloadResponse", "()Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "setNetworkDownloadResponse", "(Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;)V", "Lcom/paytm/network/download/writer/FileStoreManager;", "fileStoreManager", "Lcom/paytm/network/download/writer/FileStoreManager;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FileDownloadResponseHandler implements IBaseFileDownloadResponse {
    private final AliKj1I fileDownloadReceiveCallback;
    private FileStoreManager fileStoreManager;
    private FileDownloadProgressImpl networkDownloadProgress;
    private final FileDownloadRequest networkDownloadRequest;
    private BaseResponse.FileDownloadResponse networkDownloadResponse;
    private long networkStartTime;
    private final RetryListener retryListener;

    public FileDownloadResponseHandler(FileDownloadRequest networkDownloadRequest, RetryListener retryListener, AliKj1I fileDownloadReceiveCallback) {
        Intrinsics.checkNotNullParameter(networkDownloadRequest, "networkDownloadRequest");
        Intrinsics.checkNotNullParameter(retryListener, "retryListener");
        Intrinsics.checkNotNullParameter(fileDownloadReceiveCallback, "fileDownloadReceiveCallback");
        this.networkDownloadRequest = networkDownloadRequest;
        this.retryListener = retryListener;
        this.fileDownloadReceiveCallback = fileDownloadReceiveCallback;
        this.networkStartTime = System.currentTimeMillis();
        FileDownloadProgressListener progressListener = networkDownloadRequest.getProgressListener();
        this.networkDownloadProgress = progressListener != null ? new FileDownloadProgressImpl(progressListener) : null;
    }

    private final boolean isContentLengthValid(BaseResponse.FileDownloadResponse networkResponse) {
        LongRange longRange = new LongRange(0L, FileDownloadManager.INSTANCE.getFileDownloadMaxLengthSize());
        Long contentLength = networkResponse.getContentLength();
        return contentLength != null && longRange.contains(contentLength.longValue());
    }

    private final boolean isStatusCodeValid(BaseResponse.FileDownloadResponse networkResponse) {
        int statusCode = networkResponse.getStatusCode();
        return 200 <= statusCode && statusCode < 400;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onConnectionEstablished$lambda$1(FileDownloadResponseHandler fileDownloadResponseHandler, int i10) {
        FileDownloadProgressImpl fileDownloadProgressImpl = fileDownloadResponseHandler.networkDownloadProgress;
        if (fileDownloadProgressImpl != null) {
            fileDownloadProgressImpl.onBytesReceived(i10);
        }
        return Unit.INSTANCE;
    }

    public final BaseResponse.FileDownloadError createNetworkDownloadError(ErrorType errorType, BaseResponse.FileDownloadResponse response, String exceptionMessage) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        response.setResponseTime$networkmodule_release(System.currentTimeMillis() - this.networkStartTime);
        return new BaseResponse.FileDownloadError(errorType, exceptionMessage, response);
    }

    public final FileDownloadRequest getNetworkDownloadRequest() {
        return this.networkDownloadRequest;
    }

    public final BaseResponse.FileDownloadResponse getNetworkDownloadResponse() {
        return this.networkDownloadResponse;
    }

    @Override // com.paytm.network.download.IBaseFileDownloadResponse
    public void onCancelled() {
        FileStoreManager fileStoreManager = this.fileStoreManager;
        if (fileStoreManager != null) {
            fileStoreManager.cancel();
        }
    }

    @Override // com.paytm.network.download.IBaseFileDownloadResponse
    public void onCompleted() {
        BaseResponse.FileDownloadResponse fileDownloadResponse = this.networkDownloadResponse;
        if (fileDownloadResponse != null) {
            FileStoreManager fileStoreManager = this.fileStoreManager;
            if (fileStoreManager != null) {
                fileStoreManager.setResultAndClose(fileDownloadResponse);
            }
            FileDownloadProgressImpl fileDownloadProgressImpl = this.networkDownloadProgress;
            if (fileDownloadProgressImpl != null) {
                fileDownloadProgressImpl.onSaveCompleted();
            }
            fileDownloadResponse.setResponseTime$networkmodule_release(System.currentTimeMillis() - this.networkStartTime);
            FileDownload.INSTANCE.sendSuccess(this.networkDownloadRequest, fileDownloadResponse);
            this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadResponse);
        }
    }

    @Override // com.paytm.network.download.IBaseFileDownloadResponse
    public boolean onConnectionEstablished(BaseResponse.FileDownloadResponse networkResponse) {
        Long contentLength;
        if (networkResponse == null) {
            BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError = createNetworkDownloadError(ErrorType.CONNECTION_ERROR, new BaseResponse.FileDownloadResponse(-1, MapsKt.emptyMap()), "Response is null");
            FileDownload.INSTANCE.sendError(this.networkDownloadRequest, fileDownloadErrorCreateNetworkDownloadError);
            this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError);
            return false;
        }
        if (!isStatusCodeValid(networkResponse)) {
            BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError2 = createNetworkDownloadError(ErrorType.DOWNLOAD_ERROR, networkResponse, "Error Status code is " + networkResponse.getStatusCode());
            FileDownload.INSTANCE.sendError(this.networkDownloadRequest, fileDownloadErrorCreateNetworkDownloadError2);
            this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError2);
            return false;
        }
        if (!isContentLengthValid(networkResponse)) {
            BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError3 = createNetworkDownloadError(ErrorType.LARGE_FILE_ERROR, networkResponse, "Response Content length(" + networkResponse.getContentLength() + ") is above " + FileDownloadManager.INSTANCE.getFileDownloadMaxLengthSize());
            FileDownload.INSTANCE.sendError(this.networkDownloadRequest, fileDownloadErrorCreateNetworkDownloadError3);
            this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError3);
            return false;
        }
        try {
            this.networkDownloadResponse = networkResponse;
            FileStoreManager fileStoreManager = new FileStoreManager(this.networkDownloadRequest, networkResponse, new Function1() { // from class: com.paytm.network.download.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileDownloadResponseHandler.onConnectionEstablished$lambda$1(this.njNibPNp, ((Integer) obj).intValue());
                }
            });
            this.fileStoreManager = fileStoreManager;
            fileStoreManager.createWriter();
            FileDownloadProgressImpl fileDownloadProgressImpl = this.networkDownloadProgress;
            if (fileDownloadProgressImpl == null) {
                return true;
            }
            BaseResponse.FileDownloadResponse fileDownloadResponse = this.networkDownloadResponse;
            fileDownloadProgressImpl.onConnectionEstablished((fileDownloadResponse == null || (contentLength = fileDownloadResponse.getContentLength()) == null) ? 1L : contentLength.longValue());
            return true;
        } catch (Exception e10) {
            ErrorType errorType = ErrorType.DOWNLOAD_ERROR;
            String message = e10.getMessage();
            if (message == null) {
                message = "unknown error onConnectionEstablished";
            }
            BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError4 = createNetworkDownloadError(errorType, networkResponse, message);
            FileDownload.INSTANCE.sendError(this.networkDownloadRequest, fileDownloadErrorCreateNetworkDownloadError4);
            this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError4);
            return false;
        }
    }

    @Override // com.paytm.network.download.IBaseFileDownloadResponse
    public void onFailed(String exceptionMessage) {
        Intrinsics.checkNotNullParameter(exceptionMessage, "exceptionMessage");
        if (this.retryListener.shouldRetry()) {
            this.retryListener.retry(null);
            return;
        }
        ErrorType errorType = ErrorType.DOWNLOAD_ERROR;
        BaseResponse.FileDownloadResponse fileDownloadResponse = this.networkDownloadResponse;
        if (fileDownloadResponse == null) {
            fileDownloadResponse = new BaseResponse.FileDownloadResponse(-1, MapsKt.emptyMap());
        }
        BaseResponse.FileDownloadError fileDownloadErrorCreateNetworkDownloadError = createNetworkDownloadError(errorType, fileDownloadResponse, exceptionMessage);
        FileDownload.INSTANCE.sendError(this.networkDownloadRequest, fileDownloadErrorCreateNetworkDownloadError);
        this.fileDownloadReceiveCallback.eLbhX59K(fileDownloadErrorCreateNetworkDownloadError);
    }

    public final void setNetworkDownloadResponse(BaseResponse.FileDownloadResponse fileDownloadResponse) {
        this.networkDownloadResponse = fileDownloadResponse;
    }

    public final void writeByteBuffer(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
        FileStoreManager fileStoreManager = this.fileStoreManager;
        if (fileStoreManager != null) {
            fileStoreManager.writeNext(byteBuffer);
        }
    }
}
