package com.paytm.network.sse;

import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/paytm/network/sse/SseConnectionImpl$sourceListener$1", "Lar/AAnYcst;", "Lar/MY3jR;", "eventSource", "", "what", "", "isStale", "(Lar/MY3jR;Ljava/lang/String;)Z", "Lokhttp3/Response;", "response", "", "onOpen", "(Lar/MY3jR;Lokhttp3/Response;)V", "id", "type", "data", "onEvent", "(Lar/MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "t", "onFailure", "(Lar/MY3jR;Ljava/lang/Throwable;Lokhttp3/Response;)V", "onClosed", "(Lar/MY3jR;)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SseConnectionImpl$sourceListener$1 extends p030ar.AAnYcst {
    final /* synthetic */ SseConnectionImpl this$0;

    public SseConnectionImpl$sourceListener$1(SseConnectionImpl sseConnectionImpl) {
        this.this$0 = sseConnectionImpl;
    }

    private final boolean isStale(p030ar.MY3jR eventSource, String what) {
        if (eventSource == this.this$0.currentSource) {
            return false;
        }
        String unused = this.this$0.logPrefix;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailure$lambda$8(SseConnectionImpl sseConnectionImpl) {
        sseConnectionImpl.onNetworkAvailable();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailure$lambda$9(SseConnectionImpl sseConnectionImpl) {
        sseConnectionImpl.onNetworkLost();
        return Unit.INSTANCE;
    }

    @Override // p030ar.AAnYcst
    public void onClosed(p030ar.MY3jR eventSource) {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        if (isStale(eventSource, "sse.onClosed")) {
            return;
        }
        Object obj = this.this$0.state.get();
        SseConnectionImpl.State state = SseConnectionImpl.State.OPEN;
        if (obj != state) {
            String unused = this.this$0.logPrefix;
            Objects.toString(this.this$0.state.get());
            return;
        }
        if (androidx.camera.view.H8UuVVi.eszJ2B0a(this.this$0.state, state, SseConnectionImpl.State.CLOSED)) {
            String unused2 = this.this$0.logPrefix;
            int unused3 = this.this$0.attemptNumber;
            String unused4 = this.this$0.lastEventId;
            if (this.this$0.connectionOpenedAtMs > 0) {
                this.this$0.emitTerminal("SSE-close", 200, null);
            }
            this.this$0.teardown();
            SseConnectionImpl sseConnectionImpl = this.this$0;
            Executor executor = sseConnectionImpl.executor;
            if (executor == null || (paytmSseConnectionListener = sseConnectionImpl.listener) == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$sourceListener$1$onClosed$$inlined$dispatch$1
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener.onClosed();
                }
            });
        }
    }

    @Override // p030ar.AAnYcst
    public void onEvent(p030ar.MY3jR eventSource, final String id2, final String type, String data) {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.this$0.state.get() != SseConnectionImpl.State.OPEN) {
            String unused = this.this$0.logPrefix;
            Objects.toString(this.this$0.state.get());
            return;
        }
        if (isStale(eventSource, "sse.onEvent")) {
            return;
        }
        if (id2 != null) {
            this.this$0.lastEventId = id2;
        }
        final byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String unused2 = this.this$0.logPrefix;
        int length = bytes.length;
        String unused3 = this.this$0.lastEventId;
        SseConnectionImpl sseConnectionImpl = this.this$0;
        Executor executor = sseConnectionImpl.executor;
        if (executor == null || (paytmSseConnectionListener = sseConnectionImpl.listener) == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$sourceListener$1$onEvent$$inlined$dispatch$1
            @Override // java.lang.Runnable
            public final void run() {
                paytmSseConnectionListener.onEvent(id2, type, bytes);
            }
        });
    }

    @Override // p030ar.AAnYcst
    public void onOpen(p030ar.MY3jR eventSource, Response response) {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.this$0.state.get() != SseConnectionImpl.State.OPEN) {
            String unused = this.this$0.logPrefix;
            Objects.toString(this.this$0.state.get());
            return;
        }
        if (isStale(eventSource, "sse.onOpen")) {
            return;
        }
        boolean z10 = this.this$0.retryCount > 0;
        String unused2 = this.this$0.logPrefix;
        int unused3 = this.this$0.attemptNumber;
        if (z10) {
            int i10 = this.this$0.retryCount;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" (retry counter reset from ");
            sb2.append(i10);
            sb2.append(" → 0)");
        }
        long unused4 = this.this$0.ceilingMinutes;
        this.this$0.retryCount = 0;
        if (this.this$0.connectionOpenedAtMs == 0) {
            this.this$0.connectionOpenedAtMs = System.currentTimeMillis();
            this.this$0.emitOpen(response.code());
        } else {
            this.this$0.finalizeDowntime();
        }
        this.this$0.scheduleForceReconnectCeiling();
        SseConnectionImpl sseConnectionImpl = this.this$0;
        Executor executor = sseConnectionImpl.executor;
        if (executor == null || (paytmSseConnectionListener = sseConnectionImpl.listener) == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$sourceListener$1$onOpen$$inlined$dispatch$1
            @Override // java.lang.Runnable
            public final void run() {
                paytmSseConnectionListener.onOpen();
            }
        });
    }

    @Override // p030ar.AAnYcst
    public void onFailure(p030ar.MY3jR eventSource, final Throwable t10, Response response) {
        final PaytmSseConnectionListener paytmSseConnectionListener;
        final PaytmSseConnectionListener paytmSseConnectionListener2;
        String str;
        String str2;
        String str3;
        String strHeader$default;
        String strHeader$default2;
        String strHeader$default3;
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        if (this.this$0.state.get() != SseConnectionImpl.State.OPEN) {
            String unused = this.this$0.logPrefix;
            Objects.toString(this.this$0.state.get());
            return;
        }
        if (isStale(eventSource, "sse.onFailure")) {
            return;
        }
        this.this$0.cancelCeilingTask();
        if (t10 == null) {
            SseConnectionImpl sseConnectionImpl = this.this$0;
            Integer numValueOf = response != null ? Integer.valueOf(response.code()) : null;
            String strDecodeErrorBodyPreview$networkmodule_release = sseConnectionImpl.decodeErrorBodyPreview$networkmodule_release(response);
            if (response == null || (strHeader$default3 = Response.header$default(response, "x-error-reason", null, 2, null)) == null) {
                str = null;
            } else {
                str = "x-error-reason=" + strHeader$default3;
            }
            if (response == null || (strHeader$default2 = Response.header$default(response, "x-request-id", null, 2, null)) == null) {
                str2 = null;
            } else {
                str2 = "x-request-id=" + strHeader$default2;
            }
            if (response == null || (strHeader$default = Response.header$default(response, SDKConstants.content_type, null, 2, null)) == null) {
                str3 = null;
            } else {
                str3 = "content-type=" + strHeader$default;
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, str2, str3}), ", ", null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "<no diagnostic headers>";
            }
            t10 = new RuntimeException("SSE transport failure (response=" + numValueOf + "; headers: " + strJoinToString$default + "; body=" + strDecodeErrorBodyPreview$networkmodule_release + ")");
        }
        final Integer numValueOf2 = response != null ? Integer.valueOf(response.code()) : null;
        String unused2 = this.this$0.logPrefix;
        int unused3 = this.this$0.attemptNumber;
        t10.getMessage();
        this.this$0.recordBreak(t10, numValueOf2);
        if (this.this$0.isNonRetryable(t10, response)) {
            String unused4 = this.this$0.logPrefix;
            if (!(t10 instanceof SSLException)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(lOwuPvixBgDWa.ZRQzVrfSfKnn);
                sb2.append(numValueOf2);
                sb2.append(" auth error");
            }
            this.this$0.emitFatal(t10, numValueOf2);
            return;
        }
        if (!((Boolean) this.this$0.isOnlineSupplier.invoke()).booleanValue()) {
            SseNetworkMonitor sseNetworkMonitor = this.this$0.networkMonitor;
            final SseConnectionImpl sseConnectionImpl2 = this.this$0;
            Function0<Unit> function0 = new Function0() { // from class: com.paytm.network.sse.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SseConnectionImpl$sourceListener$1.onFailure$lambda$8(sseConnectionImpl2);
                }
            };
            final SseConnectionImpl sseConnectionImpl3 = this.this$0;
            sseNetworkMonitor.start(function0, new Function0() { // from class: com.paytm.network.sse.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SseConnectionImpl$sourceListener$1.onFailure$lambda$9(sseConnectionImpl3);
                }
            });
            if (this.this$0.waitingForNetwork) {
                String unused5 = this.this$0.logPrefix;
                return;
            }
            this.this$0.waitingForNetwork = true;
            String unused6 = this.this$0.logPrefix;
            int unused7 = this.this$0.attemptNumber;
            int unused8 = this.this$0.retryCount;
            int unused9 = this.this$0.maxRetries;
            SseConnectionImpl sseConnectionImpl4 = this.this$0;
            Executor executor = sseConnectionImpl4.executor;
            if (executor == null || (paytmSseConnectionListener2 = sseConnectionImpl4.listener) == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$sourceListener$1$onFailure$$inlined$dispatch$1
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener2.onError(true, t10, null);
                }
            });
            return;
        }
        if (this.this$0.retryCount >= this.this$0.maxRetries) {
            String unused10 = this.this$0.logPrefix;
            int unused11 = this.this$0.maxRetries;
            int unused12 = this.this$0.maxRetries;
            this.this$0.emitFatal(t10, numValueOf2);
            return;
        }
        long j10 = ((long) (this.this$0.retryCount + 1)) * ((long) this.this$0.backoffStepSec);
        this.this$0.retryCount++;
        String unused13 = this.this$0.logPrefix;
        int unused14 = this.this$0.retryCount;
        int unused15 = this.this$0.maxRetries;
        SseConnectionImpl sseConnectionImpl5 = this.this$0;
        Executor executor2 = sseConnectionImpl5.executor;
        if (executor2 != null && (paytmSseConnectionListener = sseConnectionImpl5.listener) != null) {
            executor2.execute(new Runnable() { // from class: com.paytm.network.sse.SseConnectionImpl$sourceListener$1$onFailure$$inlined$dispatch$2
                @Override // java.lang.Runnable
                public final void run() {
                    paytmSseConnectionListener.onError(true, t10, numValueOf2);
                }
            });
        }
        SseConnectionImpl sseConnectionImpl6 = this.this$0;
        ScheduledExecutorService scheduler = sseConnectionImpl6.getScheduler();
        final SseConnectionImpl sseConnectionImpl7 = this.this$0;
        sseConnectionImpl6.pendingRetryTask = scheduler.schedule(new Runnable() { // from class: com.paytm.network.sse.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                SseConnectionImpl.access$startAttempt(sseConnectionImpl7);
            }
        }, j10, TimeUnit.SECONDS);
    }
}
