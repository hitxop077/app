package com.paytm.network.cronet;

import com.paytm.network.NetworkRetryPolicy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0002+,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR$\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R(\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/paytm/network/cronet/CronetRetryPolicy;", "", "Lcom/paytm/network/NetworkRetryPolicy;", "retryPolicy", "<init>", "(Lcom/paytm/network/NetworkRetryPolicy;)V", "Lcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;", "timeoutType", "", "shouldTimeOut", "(Lcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCurrentRetryAttempt", "()I", "", "delayTime", "", "setTimerUsingCoroutine", "(JLcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;)V", "Lorg/chromium/net/UrlRequest;", "request", "startConnectionTimer", "(Lorg/chromium/net/UrlRequest;)V", "startReadTimer", "()V", "startWriteTimer", "cancelTimer", "Lcom/paytm/network/NetworkRetryPolicy;", "startTime", "J", "Lorg/chromium/net/UrlRequest;", "value", "requestFailureDueToTimeout", "Z", "getRequestFailureDueToTimeout", "()Z", "timeoutReason", "Lcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;", "getTimeoutReason", "()Lcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;", "Lkotlinx/coroutines/IDClkQ0;", "job", "Lkotlinx/coroutines/IDClkQ0;", "Companion", "TimeoutType", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetRetryPolicy {
    private static final String TAG = "CronetRetryPolicy";
    private IDClkQ0 job;
    private UrlRequest request;
    private boolean requestFailureDueToTimeout;
    private final NetworkRetryPolicy retryPolicy;
    private final long startTime;
    private TimeoutType timeoutReason;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/paytm/network/cronet/CronetRetryPolicy$TimeoutType;", "", "msg", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "CONNECTION", "READ", "WRITE", "getMessage", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum TimeoutType {
        CONNECTION("connection timeout"),
        READ("read timeout"),
        WRITE("write timeout");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String msg;

        TimeoutType(String str) {
            this.msg = str;
        }

        public static EnumEntries<TimeoutType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getMessage, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        public final String getMsg() {
            return this.msg;
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.cronet.CronetRetryPolicy$setTimerUsingCoroutine$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.cronet.CronetRetryPolicy$setTimerUsingCoroutine$1", f = "CronetRetryPolicy.kt", i = {}, l = {p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, p497q7.SFMiYa.REQUEST_CODE_IMAGE_CROP}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayTime;
        final /* synthetic */ TimeoutType $timeoutType;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CronetRetryPolicy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TimeoutType timeoutType, CronetRetryPolicy cronetRetryPolicy, long j10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timeoutType = timeoutType;
            this.this$0 = cronetRetryPolicy;
            this.$delayTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutType, this.this$0, this.$delayTime, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r7 == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L43
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.QLaNltKD r7 = (kotlinx.coroutines.QLaNltKD) r7
                boolean r7 = kotlinx.coroutines.YcaGN.rjljd6i(r7)
                if (r7 == 0) goto L87
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r7 = r6.$timeoutType
                java.lang.System.currentTimeMillis()
                com.paytm.network.cronet.CronetRetryPolicy r1 = r6.this$0
                com.paytm.network.cronet.CronetRetryPolicy.access$getStartTime$p(r1)
                java.util.Objects.toString(r7)
                long r4 = r6.$delayTime
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L43
                goto L5c
            L43:
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r7 = r6.$timeoutType
                java.lang.System.currentTimeMillis()
                com.paytm.network.cronet.CronetRetryPolicy r1 = r6.this$0
                com.paytm.network.cronet.CronetRetryPolicy.access$getStartTime$p(r1)
                java.util.Objects.toString(r7)
                com.paytm.network.cronet.CronetRetryPolicy r7 = r6.this$0
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r1 = r6.$timeoutType
                r6.label = r2
                java.lang.Object r7 = com.paytm.network.cronet.CronetRetryPolicy.access$shouldTimeOut(r7, r1, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L82
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r7 = r6.$timeoutType
                java.util.Objects.toString(r7)
                com.paytm.network.cronet.CronetRetryPolicy r7 = r6.this$0
                org.chromium.net.UrlRequest r7 = com.paytm.network.cronet.CronetRetryPolicy.access$getRequest$p(r7)
                if (r7 == 0) goto L75
                r7.cancel()
            L75:
                com.paytm.network.cronet.CronetRetryPolicy r7 = r6.this$0
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r0 = r6.$timeoutType
                com.paytm.network.cronet.CronetRetryPolicy.access$setTimeoutReason$p(r7, r0)
                com.paytm.network.cronet.CronetRetryPolicy r7 = r6.this$0
                com.paytm.network.cronet.CronetRetryPolicy.access$setRequestFailureDueToTimeout$p(r7, r3)
                goto L87
            L82:
                com.paytm.network.cronet.CronetRetryPolicy$TimeoutType r7 = r6.$timeoutType
                java.util.Objects.toString(r7)
            L87:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.cronet.CronetRetryPolicy.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CronetRetryPolicy(NetworkRetryPolicy retryPolicy) {
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        this.retryPolicy = retryPolicy;
        this.startTime = System.currentTimeMillis();
    }

    private final int getCurrentRetryAttempt() {
        return 0;
    }

    private final void setTimerUsingCoroutine(long delayTime, TimeoutType timeoutType) {
        this.job = kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AnonymousClass1(timeoutType, this, delayTime, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object shouldTimeOut(final TimeoutType timeoutType, Continuation<? super Boolean> continuation) throws Throwable {
        final kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        UrlRequest urlRequest = this.request;
        if (urlRequest != null) {
            urlRequest.getStatus(new UrlRequest.StatusListener() { // from class: com.paytm.network.cronet.CronetRetryPolicy$shouldTimeOut$2$1

                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[CronetRetryPolicy.TimeoutType.values().length];
                        try {
                            iArr[CronetRetryPolicy.TimeoutType.CONNECTION.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[CronetRetryPolicy.TimeoutType.WRITE.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[CronetRetryPolicy.TimeoutType.READ.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:18:0x0028  */
                @Override // org.chromium.net.UrlRequest.StatusListener
                public void onStatus(int status) {
                    int i10 = WhenMappings.$EnumSwitchMapping$0[timeoutType.ordinal()];
                    boolean z10 = true;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (status != 14) {
                                z10 = false;
                            }
                        } else if (status != 12) {
                            z10 = false;
                        }
                    } else if (1 > status || status >= 12) {
                        z10 = false;
                    }
                    if (FtzTzIH2.jAM6dcNA(vI3TfJlk.get$context())) {
                        vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.valueOf(z10)));
                    }
                }
            });
        } else if (FtzTzIH2.jAM6dcNA(vI3TfJlk.get$context())) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(Boxing.boxBoolean(true)));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void cancelTimer() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            return;
        }
        System.currentTimeMillis();
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
    }

    public final boolean getRequestFailureDueToTimeout() {
        return this.requestFailureDueToTimeout;
    }

    public final TimeoutType getTimeoutReason() {
        return this.timeoutReason;
    }

    public final void startConnectionTimer(UrlRequest request) {
        this.request = request;
        cancelTimer();
        setTimerUsingCoroutine(this.retryPolicy.hasEnhancedPolicies() ? this.retryPolicy.getConnectTimeout() : this.retryPolicy.getConnectTimeout(), TimeoutType.CONNECTION);
    }

    public final void startReadTimer() {
        cancelTimer();
        setTimerUsingCoroutine(this.retryPolicy.hasEnhancedPolicies() ? this.retryPolicy.getReadTimeout() : this.retryPolicy.getReadTimeout(), TimeoutType.READ);
    }

    public final void startWriteTimer() {
        cancelTimer();
        setTimerUsingCoroutine(this.retryPolicy.hasEnhancedPolicies() ? this.retryPolicy.getWriteTimeout() : this.retryPolicy.getWriteTimeout(), TimeoutType.WRITE);
    }
}
