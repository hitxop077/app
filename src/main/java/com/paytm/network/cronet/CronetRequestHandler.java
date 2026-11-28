package com.paytm.network.cronet;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import org.chromium.net.CronetEngine;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/paytm/network/cronet/CronetRequestHandler;", "", "Lcom/paytm/network/cronet/CronetEngineProvider;", "cronetEngineProvider", "", "shouldRecreateEngine", "Lkotlin/Lazy;", "Lkotlinx/coroutines/UjGBKKw;", "dispatcher", "Ljava/util/concurrent/Executor;", "enqueueExecutor", "<init>", "(Lcom/paytm/network/cronet/CronetEngineProvider;ZLkotlin/Lazy;Ljava/util/concurrent/Executor;)V", "", "executeAllPendingRequests", "()V", "Lcom/paytm/network/cronet/CronetRequest;", "request", "queueApiRequest", "(Lcom/paytm/network/cronet/CronetRequest;)V", "finishRequest$networkmodule_release", "finishRequest", "recreateEngine", "Lcom/paytm/network/cronet/CronetEngineProvider;", "Z", "Lkotlin/Lazy;", "Ljava/util/concurrent/Executor;", "", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicInteger;", "activeRequestCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/Queue;", "pendingRequests$delegate", "getPendingRequests", "()Ljava/util/Queue;", "pendingRequests", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetRequestHandler {
    private final String TAG;
    private final AtomicInteger activeRequestCount;
    private final CronetEngineProvider cronetEngineProvider;
    private final Lazy<UjGBKKw> dispatcher;
    private final Executor enqueueExecutor;

    /* JADX INFO: renamed from: pendingRequests$delegate, reason: from kotlin metadata */
    private final Lazy pendingRequests;
    private volatile boolean shouldRecreateEngine;

    /* JADX INFO: renamed from: com.paytm.network.cronet.CronetRequestHandler$recreateEngine$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.cronet.CronetRequestHandler$recreateEngine$1", f = "CronetRequestHandler.kt", i = {0, 0}, l = {137}, m = "invokeSuspend", n = {"attempts", "maxAttempts"}, s = {"I$0", "I$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CronetRequestHandler.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0037 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:18:0x0056  */
        /* JADX WARN: Code duplicated, block: B:19:0x005c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0045 -> B:16:0x0048). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i10;
            boolean zReinitializeCronet;
            int i11;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.label;
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj);
                CronetRequestHandler.this.shouldRecreateEngine = true;
                if (CronetRequestHandler.this.activeRequestCount.get() == 0) {
                    i10 = 10;
                    zReinitializeCronet = false;
                    i11 = 0;
                    if (zReinitializeCronet) {
                    }
                    if (zReinitializeCronet) {
                        String unused = CronetRequestHandler.this.TAG;
                    } else {
                        String unused2 = CronetRequestHandler.this.TAG;
                    }
                    CronetRequestHandler.this.shouldRecreateEngine = false;
                    CronetRequestHandler.this.executeAllPendingRequests();
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.I$1;
                i11 = this.I$0;
                ResultKt.throwOnFailure(obj);
                zReinitializeCronet = CronetRequestHandler.this.cronetEngineProvider.reinitializeCronet();
                i11++;
                if (!zReinitializeCronet || i11 >= i10) {
                    if (zReinitializeCronet) {
                        String unused3 = CronetRequestHandler.this.TAG;
                    } else {
                        String unused4 = CronetRequestHandler.this.TAG;
                    }
                    CronetRequestHandler.this.shouldRecreateEngine = false;
                    CronetRequestHandler.this.executeAllPendingRequests();
                } else {
                    this.I$0 = i11;
                    this.I$1 = i10;
                    this.label = 1;
                    if (VX4rr.aXYSYCVY(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zReinitializeCronet = CronetRequestHandler.this.cronetEngineProvider.reinitializeCronet();
                    i11++;
                    if (zReinitializeCronet) {
                    }
                    if (zReinitializeCronet) {
                        String unused5 = CronetRequestHandler.this.TAG;
                    } else {
                        String unused6 = CronetRequestHandler.this.TAG;
                    }
                    CronetRequestHandler.this.shouldRecreateEngine = false;
                    CronetRequestHandler.this.executeAllPendingRequests();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CronetRequestHandler(CronetEngineProvider cronetEngineProvider, boolean z10, Lazy<? extends UjGBKKw> dispatcher, Executor enqueueExecutor) {
        Intrinsics.checkNotNullParameter(cronetEngineProvider, "cronetEngineProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(enqueueExecutor, "enqueueExecutor");
        this.cronetEngineProvider = cronetEngineProvider;
        this.shouldRecreateEngine = z10;
        this.dispatcher = dispatcher;
        this.enqueueExecutor = enqueueExecutor;
        this.TAG = "CronetRequestHandler";
        this.activeRequestCount = new AtomicInteger(0);
        this.pendingRequests = LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CronetRequestHandler.pendingRequests_delegate$lambda$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(Runnable runnable) {
        PaytmCronet.INSTANCE.getCronetEnqueueExecutor().getValue().execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeAllPendingRequests() {
        if (!PaytmCronet.INSTANCE.shouldUseCronet()) {
            getPendingRequests().clear();
            return;
        }
        while (!getPendingRequests().isEmpty()) {
            CronetRequest cronetRequestPoll = getPendingRequests().poll();
            try {
                cronetRequestPoll.createRequest();
                cronetRequestPoll.startRequest();
                this.activeRequestCount.incrementAndGet();
            } catch (Throwable th2) {
                cronetRequestPoll.deliverCronetSetupFailure$networkmodule_release(th2);
            }
            getPendingRequests().size();
        }
    }

    private final Queue<CronetRequest> getPendingRequests() {
        return (Queue) this.pendingRequests.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedList pendingRequests_delegate$lambda$2() {
        return new LinkedList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queueApiRequest$lambda$3(CronetRequest cronetRequest, CronetRequestHandler cronetRequestHandler) {
        try {
            cronetRequest.createRequest();
            cronetRequest.startRequest();
            cronetRequestHandler.activeRequestCount.incrementAndGet();
        } catch (Throwable th2) {
            String str = cronetRequestHandler.TAG;
            cronetRequest.deliverCronetSetupFailure$networkmodule_release(th2);
        }
    }

    public final synchronized void finishRequest$networkmodule_release() {
        try {
            this.activeRequestCount.decrementAndGet();
            this.activeRequestCount.get();
            CronetEngine cronetEngine = this.cronetEngineProvider.getCronetEngine();
            if (cronetEngine != null) {
                cronetEngine.getActiveRequestCount();
            }
            if (this.shouldRecreateEngine && this.activeRequestCount.get() == 0) {
                recreateEngine();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void queueApiRequest(final CronetRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.shouldRecreateEngine) {
            getPendingRequests().add(request);
            getPendingRequests().size();
        } else {
            this.activeRequestCount.get();
            this.enqueueExecutor.execute(new Runnable() { // from class: com.paytm.network.cronet.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    CronetRequestHandler.queueApiRequest$lambda$3(request, this);
                }
            });
        }
    }

    public final void recreateEngine() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.dispatcher.getValue()), null, null, new AnonymousClass1(null), 3, null);
    }

    public /* synthetic */ CronetRequestHandler(CronetEngineProvider cronetEngineProvider, boolean z10, Lazy lazy, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cronetEngineProvider, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? LazyKt.lazy(new Function0() { // from class: com.paytm.network.cronet.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.aXYSYCVY();
            }
        }) : lazy, (i10 & 8) != 0 ? new Executor() { // from class: com.paytm.network.cronet.XbU7b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                CronetRequestHandler._init_$lambda$1(runnable);
            }
        } : executor);
    }
}
