package com.paytm.android.chat.managers.syncing;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.O0DWnU;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static volatile LNd998w qLLw0g;
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final int zPJpxWz = 8;
    public final QLaNltKD aXYSYCVY;
    public IDClkQ0 dUI84;
    public final QLaNltKD eLbhX59K;
    public final QChIE25g eszJ2B0a;
    public final ConcurrentHashMap ivfTYNl;
    public final com.paytm.android.chat.utils.coroutine.MY3jR oZ7qYn;
    public final p187g3.MY3jR osx7Pl0E;
    public final ConcurrentHashMap zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst {
        public com.paytm.android.chat.managers.syncing.RFQ3AA8 eszJ2B0a;

        public AAnYcst(com.paytm.android.chat.managers.syncing.RFQ3AA8 work) {
            Intrinsics.checkNotNullParameter(work, "work");
            this.eszJ2B0a = work;
        }

        public final void aXYSYCVY(com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8) {
            Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
            this.eszJ2B0a = rfq3aa8;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                return Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }
            return false;
        }

        public final com.paytm.android.chat.managers.syncing.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0987LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.chat.managers.syncing.RFQ3AA8 $work;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0987LNd998w(com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8, Continuation<? super C0987LNd998w> continuation) {
            super(2, continuation);
            this.$work = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0987LNd998w(this.$work, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.$work.zDWsfFRp();
                com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8 = this.$work;
                this.label = 1;
                obj = rfq3aa8.eLbhX59K(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$work.zDWsfFRp();
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR> continuation) {
            return ((C0987LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a() {
            LNd998w lNd998w;
            LNd998w lNd998w2 = LNd998w.qLLw0g;
            if (lNd998w2 != null) {
                return lNd998w2;
            }
            synchronized (this) {
                lNd998w = new LNd998w(null);
                LNd998w.qLLw0g = lNd998w;
            }
            return lNd998w;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.qLLw0g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final Exception eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Exception reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.eszJ2B0a = reason;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Cancelled(reason=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.LNd998w$RFQ3AA8$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0988LNd998w extends RFQ3AA8 {
            public final Throwable eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0988LNd998w(Throwable reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.eszJ2B0a = reason;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0988LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((C0988LNd998w) obj).eszJ2B0a);
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends RFQ3AA8 {
            public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

            public N1vNRFSd() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.LNd998w$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0989RFQ3AA8 extends RFQ3AA8 {
            public static final C0989RFQ3AA8 eszJ2B0a = new C0989RFQ3AA8();

            public C0989RFQ3AA8() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends RFQ3AA8 {
            public static final XbU7b eszJ2B0a = new XbU7b();

            public XbU7b() {
                super(null);
            }
        }

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.LNd998w$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0990MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ String $group;
                final /* synthetic */ ConcurrentLinkedQueue<AAnYcst> $works;
                int label;
                final /* synthetic */ LNd998w this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0990MY3jR(LNd998w lNd998w, String str, ConcurrentLinkedQueue<AAnYcst> concurrentLinkedQueue, Continuation<? super C0990MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = lNd998w;
                    this.$group = str;
                    this.$works = concurrentLinkedQueue;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0990MY3jR(this.this$0, this.$group, this.$works, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        LNd998w lNd998w = this.this$0;
                        String str = this.$group;
                        ConcurrentLinkedQueue<AAnYcst> concurrentLinkedQueue = this.$works;
                        this.label = 1;
                        if (lNd998w.qLLw0g(str, concurrentLinkedQueue, this) == coroutine_suspended) {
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
                    return ((C0990MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                ConcurrentHashMap concurrentHashMap = this.this$0.zDWsfFRp;
                LNd998w lNd998w = this.this$0;
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) entry.getValue();
                    if (!concurrentLinkedQueue.isEmpty()) {
                        Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C0990MY3jR(lNd998w, str, concurrentLinkedQueue, null), 3, null);
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.utils.coroutine.MY3jR mY3jR = LNd998w.this.oZ7qYn;
                MY3jR mY3jR2 = new MY3jR(LNd998w.this, null);
                this.label = 1;
                if (mY3jR.ivfTYNl(mY3jR2, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Object uTIfLNK0(LNd998w lNd998w, com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return lNd998w.q1ORKN(rfq3aa8, str, z10);
    }

    public final UjGBKKw dUI84() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        return Ctz0A.eLbhX59K(executorServiceNewFixedThreadPool);
    }

    public final void eszJ2B0a(String str, boolean z10) {
        String str2 = "Sync and all works aborted. Reason: " + (str == null ? SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN : str);
        try {
            IDClkQ0 iDClkQ0 = this.dUI84;
            if (iDClkQ0 != null) {
                HUx1xD.osx7Pl0E(iDClkQ0, str2, null, 2, null);
            }
            FtzTzIH2.oZ7qYn(this.aXYSYCVY.getCoroutineContext(), new CancellationException(str2));
            FtzTzIH2.oZ7qYn(this.eLbhX59K.getCoroutineContext(), new CancellationException(str2));
            p187g3.MY3jR mY3jR = this.osx7Pl0E;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mY3jR.entrySet()) {
                if ((z10 && (entry.getValue() instanceof RFQ3AA8.XbU7b)) || (entry.getValue() instanceof RFQ3AA8.MY3jR)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                rJCQt16((String) ((Map.Entry) it2.next()).getKey(), new RFQ3AA8.AAnYcst(new Exception(str)));
            }
            if (z10) {
                this.zDWsfFRp.clear();
                this.ivfTYNl.clear();
                this.osx7Pl0E.clear();
            }
        } catch (Exception unused) {
        }
    }

    public final void mTWLV() {
        this.dUI84 = Lx1jI.zDWsfFRp(this.aXYSYCVY, null, null, new W7Cnq5(null), 3, null);
    }

    public final ZTkvew3 oZ7qYn(com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8) {
        return Lx1jI.aXYSYCVY(this.eLbhX59K, null, null, new C0987LNd998w(rfq3aa8, null), 3, null);
    }

    public final synchronized Object q1ORKN(com.paytm.android.chat.managers.syncing.RFQ3AA8 work, String str, boolean z10) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(work, "work");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (str != null) {
                yxejkub(str, z10, work);
            } else {
                uYRSwDm(work, z10);
            }
            rJCQt16(work.ivfTYNl(), RFQ3AA8.XbU7b.eszJ2B0a);
            if (work.eszJ2B0a()) {
                mTWLV();
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return objM429constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0094 A[LOOP:0: B:15:0x0048->B:23:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0080 -> B:22:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object qLLw0g(java.lang.String r6, java.util.Queue r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r6 = r8 instanceof com.paytm.android.chat.managers.syncing.LNd998w.N1vNRFSd
            if (r6 == 0) goto L13
            r6 = r8
            com.paytm.android.chat.managers.syncing.LNd998w$N1vNRFSd r6 = (com.paytm.android.chat.managers.syncing.LNd998w.N1vNRFSd) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r6.label = r0
            goto L18
        L13:
            com.paytm.android.chat.managers.syncing.LNd998w$N1vNRFSd r6 = new com.paytm.android.chat.managers.syncing.LNd998w$N1vNRFSd
            r6.<init>(r8)
        L18:
            java.lang.Object r8 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r7 = r6.L$2
            kotlinx.coroutines.ZTkvew3 r7 = (kotlinx.coroutines.ZTkvew3) r7
            java.lang.Object r1 = r6.L$1
            com.paytm.android.chat.managers.syncing.RFQ3AA8 r1 = (com.paytm.android.chat.managers.syncing.RFQ3AA8) r1
            java.lang.Object r3 = r6.L$0
            java.util.Iterator r3 = (java.util.Iterator) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto L83
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.size()
            java.util.Iterator r7 = r7.iterator()
            r3 = r7
        L48:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto La1
            java.lang.Object r7 = r3.next()
            com.paytm.android.chat.managers.syncing.LNd998w$AAnYcst r7 = (com.paytm.android.chat.managers.syncing.LNd998w.AAnYcst) r7
            com.paytm.android.chat.managers.syncing.RFQ3AA8 r1 = r7.eszJ2B0a()
            boolean r7 = r1.eszJ2B0a()
            if (r7 == 0) goto L94
            java.lang.String r7 = r1.ivfTYNl()
            com.paytm.android.chat.managers.syncing.LNd998w$RFQ3AA8$N1vNRFSd r8 = com.paytm.android.chat.managers.syncing.LNd998w.RFQ3AA8.N1vNRFSd.eszJ2B0a
            r5.rJCQt16(r7, r8)
            kotlinx.coroutines.ZTkvew3 r7 = r5.oZ7qYn(r1)
            java.util.concurrent.ConcurrentHashMap r8 = r5.ivfTYNl
            java.lang.String r4 = r1.ivfTYNl()
            r8.put(r4, r7)
            r6.L$0 = r3
            r6.L$1 = r1
            r6.L$2 = r7
            r6.label = r2
            java.lang.Object r8 = r7.rjljd6i(r6)
            if (r8 != r0) goto L83
            return r0
        L83:
            com.paytm.android.chat.managers.syncing.RFQ3AA8$MY3jR r8 = (com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR) r8
            com.paytm.android.chat.managers.syncing.LNd998w$RFQ3AA8 r7 = r5.zPJpxWz(r7, r8)
            java.lang.String r8 = r1.ivfTYNl()
            r5.rJCQt16(r8, r7)
            r3.remove()
            goto L48
        L94:
            r1.zDWsfFRp()
            java.lang.String r7 = r1.ivfTYNl()
            com.paytm.android.chat.managers.syncing.LNd998w$RFQ3AA8$MY3jR r8 = com.paytm.android.chat.managers.syncing.LNd998w.RFQ3AA8.MY3jR.eszJ2B0a
            r5.rJCQt16(r7, r8)
            goto L48
        La1:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.syncing.LNd998w.qLLw0g(java.lang.String, java.util.Queue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void rJCQt16(String workId, RFQ3AA8 state) {
        Intrinsics.checkNotNullParameter(workId, "workId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.osx7Pl0E.put(workId, state);
    }

    public final Queue rjljd6i(String str) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.zDWsfFRp.get(str);
        if (concurrentLinkedQueue != null) {
            return concurrentLinkedQueue;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
        this.zDWsfFRp.put(str, concurrentLinkedQueue2);
        return concurrentLinkedQueue2;
    }

    public final void uYRSwDm(com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8, boolean z10) {
        com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8EszJ2B0a;
        rfq3aa8.zDWsfFRp();
        Queue queueRjljd6i = rjljd6i(rfq3aa8.ivfTYNl());
        if (!queueRjljd6i.isEmpty() && z10) {
            rfq3aa8.zDWsfFRp();
            AAnYcst aAnYcst = (AAnYcst) CollectionsKt.firstOrNull(queueRjljd6i);
            IDClkQ0 iDClkQ0 = (IDClkQ0) this.ivfTYNl.get((aAnYcst == null || (rfq3aa8EszJ2B0a = aAnYcst.eszJ2B0a()) == null) ? null : rfq3aa8EszJ2B0a.ivfTYNl());
            if (iDClkQ0 != null && iDClkQ0.isActive()) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            queueRjljd6i.remove(new AAnYcst(rfq3aa8));
        }
        queueRjljd6i.add(new AAnYcst(rfq3aa8));
    }

    public final void yxejkub(String str, boolean z10, com.paytm.android.chat.managers.syncing.RFQ3AA8 rfq3aa8) {
        Object next;
        Queue queueRjljd6i = rjljd6i(str);
        Iterator it2 = queueRjljd6i.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((AAnYcst) next).eszJ2B0a().ivfTYNl(), rfq3aa8.ivfTYNl()));
        AAnYcst aAnYcst = (AAnYcst) next;
        if (aAnYcst == null || !z10) {
            rfq3aa8.zDWsfFRp();
            queueRjljd6i.add(new AAnYcst(rfq3aa8));
            return;
        }
        IDClkQ0 iDClkQ0 = (IDClkQ0) this.ivfTYNl.get(rfq3aa8.ivfTYNl());
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            rfq3aa8.zDWsfFRp();
            aAnYcst.aXYSYCVY(rfq3aa8);
        } else {
            rfq3aa8.zDWsfFRp();
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            queueRjljd6i.add(new AAnYcst(rfq3aa8));
        }
    }

    public final RFQ3AA8 zPJpxWz(ZTkvew3 zTkvew3, com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR mY3jR) {
        if (zTkvew3.isCancelled()) {
            return new RFQ3AA8.AAnYcst(zTkvew3.eTQUrp());
        }
        if (!(mY3jR instanceof com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.C1001MY3jR)) {
            if (mY3jR instanceof com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.AAnYcst) {
                return RFQ3AA8.C0989RFQ3AA8.eszJ2B0a;
            }
            throw new NoWhenBranchMatchedException();
        }
        com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.C1001MY3jR c1001MY3jR = (com.paytm.android.chat.managers.syncing.RFQ3AA8.MY3jR.C1001MY3jR) mY3jR;
        Throwable cause = c1001MY3jR.eszJ2B0a().getCause();
        if (cause == null) {
            cause = c1001MY3jR.eszJ2B0a();
        }
        return new RFQ3AA8.C0988LNd998w(cause);
    }

    public LNd998w() {
        XbU7b xbU7b = new XbU7b(QChIE25g.mK94T);
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(dUI84()).plus(xbU7b).plus(new O0DWnU("WORK_SCHEDULER")));
        this.eLbhX59K = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(dUI84()).plus(new O0DWnU("WORK_SCHEDULER_TASK")));
        this.zDWsfFRp = new ConcurrentHashMap();
        this.ivfTYNl = new ConcurrentHashMap();
        this.osx7Pl0E = new p187g3.MY3jR(new ConcurrentHashMap());
        this.oZ7qYn = new com.paytm.android.chat.utils.coroutine.MY3jR();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AbstractCoroutineContextElement implements QChIE25g {
        public XbU7b(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
