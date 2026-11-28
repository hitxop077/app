package com.paytm.network.download.utils;

import com.paytm.network.download.FileDownloadRequest;
import com.paytm.network.download.cronet.CronetFileDownload;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\u000e\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0002\b\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0001¢\u0006\u0002\b\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/paytm/network/download/utils/RequestQueueManager;", "", "<init>", "()V", "requestQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/paytm/network/download/FileDownloadRequest;", "activeRequestQueue", "Lcom/paytm/network/download/cronet/CronetFileDownload;", "addRequest", "", "request", "cancelRequest", "finishRequest", "processNextRequest", "addRequestToActiveQueue", "getRequestQueue", "getRequestQueue$networkmodule_release", "getActiveRequestQueue", "getActiveRequestQueue$networkmodule_release", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestQueueManager {
    private static final String TAG = "RequestQueueManager";
    private final ConcurrentLinkedQueue<FileDownloadRequest> requestQueue = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<CronetFileDownload> activeRequestQueue = new ConcurrentLinkedQueue<>();

    private final void addRequestToActiveQueue(FileDownloadRequest request) {
        CronetFileDownload cronetFileDownload = new CronetFileDownload(request, null, 2, 0 == true ? 1 : 0);
        cronetFileDownload.startDownload();
        this.activeRequestQueue.add(cronetFileDownload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean finishRequest$lambda$2(FileDownloadRequest fileDownloadRequest, CronetFileDownload cronetFileDownload) {
        return Intrinsics.areEqual(cronetFileDownload.getRequest(), fileDownloadRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean finishRequest$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void processNextRequest() {
        synchronized (this.requestQueue) {
            FileDownloadRequest fileDownloadRequestPeek = this.requestQueue.peek();
            if (fileDownloadRequestPeek != null) {
                addRequestToActiveQueue(fileDownloadRequestPeek);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void addRequest(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Objects.toString(request);
        synchronized (this.requestQueue) {
            try {
                this.requestQueue.add(request);
                if (this.requestQueue.size() == 1) {
                    processNextRequest();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cancelRequest(FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        for (CronetFileDownload cronetFileDownload : this.activeRequestQueue) {
            if (Intrinsics.areEqual(cronetFileDownload.getRequest(), request)) {
                cronetFileDownload.cancelDownload();
            }
        }
        finishRequest(request);
    }

    public final void finishRequest(final FileDownloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Objects.toString(request);
        this.requestQueue.remove(request);
        ConcurrentLinkedQueue<CronetFileDownload> concurrentLinkedQueue = this.activeRequestQueue;
        final Function1 function1 = new Function1() { // from class: com.paytm.network.download.utils.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RequestQueueManager.finishRequest$lambda$2(request, (CronetFileDownload) obj));
            }
        };
        concurrentLinkedQueue.removeIf(new Predicate() { // from class: com.paytm.network.download.utils.AAnYcst
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return RequestQueueManager.finishRequest$lambda$3(function1, obj);
            }
        });
        processNextRequest();
    }

    public final ConcurrentLinkedQueue<CronetFileDownload> getActiveRequestQueue$networkmodule_release() {
        return this.activeRequestQueue;
    }

    public final ConcurrentLinkedQueue<FileDownloadRequest> getRequestQueue$networkmodule_release() {
        return this.requestQueue;
    }
}
