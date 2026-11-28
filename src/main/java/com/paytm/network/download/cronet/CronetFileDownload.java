package com.paytm.network.download.cronet;

import android.webkit.URLUtil;
import com.paytm.network.download.BaseResponse;
import com.paytm.network.download.ErrorType;
import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.download.FileDownloadResponseListener;
import com.paytm.network.download.IBaseFileDownload;
import com.paytm.network.download.IBaseFileDownloadOperation;
import com.paytm.network.download.PostDownloadAction;
import com.paytm.network.download.RetryListener;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.network.utils.UrlUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00112\u000e\u0010\u001c\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/paytm/network/download/cronet/CronetFileDownload;", "Lcom/paytm/network/download/IBaseFileDownload;", "Lcom/paytm/network/download/IBaseFileDownloadOperation;", "Lcom/paytm/network/download/RetryListener;", "request", "Lcom/paytm/network/download/FileDownloadRequest;", "downloadDataHandler", "Lcom/paytm/network/download/cronet/DownloadDataHandler;", "<init>", "(Lcom/paytm/network/download/FileDownloadRequest;Lcom/paytm/network/download/cronet/DownloadDataHandler;)V", "getRequest", "()Lcom/paytm/network/download/FileDownloadRequest;", "cronetRequest", "Lorg/chromium/net/UrlRequest;", "startDownload", "", "cancelDownload", "", "executeConnection", "", "addUserAgent", "requestBuilder", "Lorg/chromium/net/UrlRequest$Builder;", "addHeaders", "addCacheSettings", "getFinalUrl", "", "retry", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "shouldRetry", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetFileDownload implements IBaseFileDownload, IBaseFileDownloadOperation, RetryListener {
    private static final String TAG = "CronetFileDownload";
    private UrlRequest cronetRequest;
    private final DownloadDataHandler downloadDataHandler;
    private final FileDownloadRequest request;

    /* JADX INFO: renamed from: com.paytm.network.download.cronet.CronetFileDownload$executeConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.cronet.CronetFileDownload$executeConnection$1", f = "CronetFileDownload.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CronetFileDownload.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadDataHandler downloadDataHandler = CronetFileDownload.this.downloadDataHandler;
                this.label = 1;
                if (downloadDataHandler.waitForDownloadToFinishAndLogOnHawkeye(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CronetFileDownload(FileDownloadRequest request, DownloadDataHandler downloadDataHandler) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(downloadDataHandler, "downloadDataHandler");
        this.request = request;
        this.downloadDataHandler = downloadDataHandler;
    }

    private final void addCacheSettings(UrlRequest.Builder requestBuilder, FileDownloadRequest request) {
        if (request.getPostDownloadAction() instanceof PostDownloadAction.SaveToPath) {
            requestBuilder.disableCache();
        }
    }

    private final void addHeaders(UrlRequest.Builder requestBuilder) {
        Map<String, String> mRequestHeaders = this.request.getMRequestHeaders();
        if (mRequestHeaders == null) {
            mRequestHeaders = new HashMap<>();
        }
        MapsKt.plus(mRequestHeaders, CommonRequestUtils.INSTANCE.getAdditionalHeaders(this.request.getFinalUrl(), FileDownloadManager.INSTANCE.getContext$networkmodule_release()));
        for (Map.Entry<String, String> entry : mRequestHeaders.entrySet()) {
            requestBuilder.addHeader(entry.getKey(), entry.getValue());
        }
    }

    private final void addUserAgent(UrlRequest.Builder requestBuilder) {
        String userAgent = FileDownloadManager.INSTANCE.getUserAgent();
        if (userAgent != null) {
            requestBuilder.addHeader("User-Agent", userAgent);
        }
    }

    private final String getFinalUrl() throws IllegalArgumentException {
        String strConstructUrl = UrlUtil.INSTANCE.constructUrl(this.request.getFinalUrl(), null, FileDownloadManager.INSTANCE.getContext$networkmodule_release(), this.request.getRequestQueryParamsMap(), this.request.isDefaultParamsNeeded(), this.request.getAppendSimSubscriptionId());
        if (strConstructUrl == null || !URLUtil.isValidUrl(strConstructUrl)) {
            throw new IllegalArgumentException(CommonRequestUtils.INVALID_PARAM_URL_POST_PROCESSED);
        }
        return strConstructUrl;
    }

    @Override // com.paytm.network.download.IBaseFileDownload
    public boolean cancelDownload() {
        UrlRequest urlRequest = this.cronetRequest;
        if (urlRequest == null) {
            return true;
        }
        urlRequest.cancel();
        return true;
    }

    @Override // com.paytm.network.download.IBaseFileDownloadOperation
    public void executeConnection() {
        try {
            CronetDownloadModule cronetDownloadModule = CronetDownloadModule.INSTANCE;
            CronetEngine cronetEngine = cronetDownloadModule.getCronetEngine();
            try {
                if (cronetEngine == null) {
                    throw new IllegalArgumentException("CronetEngine Not Initialised");
                }
                UrlRequest.Builder builderNewUrlRequestBuilder = cronetEngine.newUrlRequestBuilder(getFinalUrl(), new CronetDownloadCallback(this.request, this, this.downloadDataHandler.getFileDownloadReceiveCallback(), null, 8, null), cronetDownloadModule.getFileDownloadExecutor().getValue());
                builderNewUrlRequestBuilder.setRequestFinishedListener(new CronetDownloadFinishedListener(cronetDownloadModule.getFileDownloadExecutor().getValue(), this.downloadDataHandler.getFileDownloadInfoCallback()));
                Intrinsics.checkNotNull(builderNewUrlRequestBuilder);
                addCacheSettings(builderNewUrlRequestBuilder, this.request);
                addHeaders(builderNewUrlRequestBuilder);
                addUserAgent(builderNewUrlRequestBuilder);
                UrlRequest urlRequestBuild = builderNewUrlRequestBuilder.build();
                this.cronetRequest = urlRequestBuild;
                if (urlRequestBuild == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cronetRequest");
                    urlRequestBuild = null;
                }
                urlRequestBuild.start();
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(null), 3, null);
                return;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        e.getMessage();
        FileDownloadResponseListener responseListener = this.request.getResponseListener();
        ErrorType errorType = ErrorType.DOWNLOAD_ERROR;
        String message = e.getMessage();
        if (message == null) {
            message = "unknown error on execute connection";
        }
        responseListener.onFailed(new BaseResponse.FileDownloadError(errorType, message, new BaseResponse.FileDownloadResponse(-1, MapsKt.emptyMap())));
        FileDownloadManager.INSTANCE.getFileDownloadSerializer$networkmodule_release().finishRequest$networkmodule_release(this.request);
    }

    public final FileDownloadRequest getRequest() {
        return this.request;
    }

    @Override // com.paytm.network.download.RetryListener
    public boolean retry(Exception exception) {
        if (!shouldRetry()) {
            return false;
        }
        DownloadDataHandler downloadDataHandler = this.downloadDataHandler;
        downloadDataHandler.setRetryCount(downloadDataHandler.getRetryCount() + 1);
        this.downloadDataHandler.getRetryCount();
        startDownload();
        return true;
    }

    @Override // com.paytm.network.download.RetryListener
    public boolean shouldRetry() {
        return this.downloadDataHandler.getRetryCount() < Math.min(this.request.getNetworkRetryPolicy().getMaxNumRetries(), 3);
    }

    @Override // com.paytm.network.download.IBaseFileDownload
    public long startDownload() {
        executeConnection();
        return System.currentTimeMillis();
    }

    public /* synthetic */ CronetFileDownload(FileDownloadRequest fileDownloadRequest, DownloadDataHandler downloadDataHandler, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        FileDownloadRequest fileDownloadRequest2;
        if ((i10 & 2) != 0) {
            fileDownloadRequest2 = fileDownloadRequest;
            downloadDataHandler = new DownloadDataHandler(fileDownloadRequest2, null, null, 0, 14, null);
        } else {
            fileDownloadRequest2 = fileDownloadRequest;
        }
        this(fileDownloadRequest2, downloadDataHandler);
    }
}
