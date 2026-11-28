package coil3;

import android.content.Context;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 implements NUIvmoc {
    public static final /* synthetic */ AtomicIntegerFieldUpdater dUI84 = AtomicIntegerFieldUpdater.newUpdater(Jg4Z0Io9.class, "osx7Pl0E");
    public final QLaNltKD aXYSYCVY;
    public final coil3.util.IMpOqqn eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public volatile /* synthetic */ int osx7Pl0E;
    public final aa9a0.VI3TfJlk zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ aa9a0.XbU7b $request;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ Jg4Z0Io9 this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ aa9a0.XbU7b $request;
            int label;
            final /* synthetic */ Jg4Z0Io9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Jg4Z0Io9 jg4Z0Io9, aa9a0.XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = jg4Z0Io9;
                this.$request = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$request, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Jg4Z0Io9 jg4Z0Io9 = this.this$0;
                aa9a0.XbU7b xbU7b = this.$request;
                this.label = 1;
                Object objOsx7Pl0E = jg4Z0Io9.osx7Pl0E(xbU7b, 1, this);
                return objOsx7Pl0E == coroutine_suspended ? coroutine_suspended : objOsx7Pl0E;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super aa9a0.HicDZW> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(aa9a0.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$request = xbU7b;
            this.this$0 = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$request, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ZTkvew3 zTkvew3EszJ2B0a = RkdvoZ.eLbhX59K(this.$request, kotlinx.coroutines.Lx1jI.aXYSYCVY((QLaNltKD) this.L$0, Q5YIo.eLbhX59K().cn2fu(), null, new MY3jR(this.this$0, this.$request, null), 2, null)).eszJ2B0a();
            this.label = 1;
            Object objRjljd6i = zTkvew3EszJ2B0a.rjljd6i(this);
            return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super aa9a0.HicDZW> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ SFMiYa $cachedPlaceholder;
        final /* synthetic */ JQAVH $eventListener;
        final /* synthetic */ aa9a0.XbU7b $request;
        final /* synthetic */ bk1xwvoq.XbU7b $size;
        int label;
        final /* synthetic */ Jg4Z0Io9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(aa9a0.XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9, bk1xwvoq.XbU7b xbU7b2, JQAVH jqavh, SFMiYa sFMiYa, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$request = xbU7b;
            this.this$0 = jg4Z0Io9;
            this.$size = xbU7b2;
            this.$eventListener = jqavh;
            this.$cachedPlaceholder = sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$request, this.this$0, this.$size, this.$eventListener, this.$cachedPlaceholder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            coil3.intercept.N1vNRFSd n1vNRFSd = new coil3.intercept.N1vNRFSd(this.$request, this.this$0.getComponents().dUI84(), 0, this.$request, this.$size, this.$eventListener, this.$cachedPlaceholder != null);
            this.label = 1;
            Object objDUI84 = n1vNRFSd.dUI84(this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super aa9a0.HicDZW> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final aa9a0.XbU7b.AAnYcst aXYSYCVY;
        public final Lazy eLbhX59K;
        public final Context eszJ2B0a;
        public final JQAVH.RFQ3AA8 ivfTYNl;
        public final GU39Hcg osx7Pl0E;
        public final Lazy zDWsfFRp;

        public MY3jR(Context context, aa9a0.XbU7b.AAnYcst aAnYcst, Lazy lazy, Lazy lazy2, JQAVH.RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg, coil3.util.O5Z56VT6 o5z56vt6) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = lazy;
            this.zDWsfFRp = lazy2;
            this.ivfTYNl = rfq3aa8;
            this.osx7Pl0E = gU39Hcg;
        }

        public final GU39Hcg aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final Lazy dUI84() {
            return this.eLbhX59K;
        }

        public final aa9a0.XbU7b.AAnYcst eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public final Context eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return ((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31;
        }

        public final JQAVH.RFQ3AA8 ivfTYNl() {
            return this.ivfTYNl;
        }

        public final coil3.util.O5Z56VT6 osx7Pl0E() {
            return null;
        }

        public String toString() {
            return "Options(application=" + this.eszJ2B0a + ", defaults=" + this.aXYSYCVY + ", memoryCacheLazy=" + this.eLbhX59K + ", diskCacheLazy=" + this.zDWsfFRp + ", eventListenerFactory=" + this.ivfTYNl + ", componentRegistry=" + this.osx7Pl0E + ", logger=" + ((Object) null) + ')';
        }

        public final Lazy zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.osx7Pl0E(null, 0, this);
        }
    }

    public Jg4Z0Io9(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        mY3jR.osx7Pl0E();
        this.aXYSYCVY = LksRT6.eLbhX59K(null);
        coil3.util.IMpOqqn iMpOqqnEszJ2B0a = coil3.util.PGzD6265.eszJ2B0a(this);
        this.eLbhX59K = iMpOqqnEszJ2B0a;
        mY3jR.osx7Pl0E();
        aa9a0.VI3TfJlk vI3TfJlkEszJ2B0a = aa9a0.Gyx10a.eszJ2B0a(this, iMpOqqnEszJ2B0a, null);
        this.zDWsfFRp = vI3TfJlkEszJ2B0a;
        mY3jR.dUI84();
        mY3jR.zDWsfFRp();
        GU39Hcg.MY3jR mY3jRIvfTYNl = LksRT6.ivfTYNl(PGzD6265.eszJ2B0a(IMpOqqn.eszJ2B0a(RkdvoZ.eszJ2B0a(LksRT6.osx7Pl0E(mY3jR.aXYSYCVY().qLLw0g(), mY3jR), mY3jR), mY3jR), mY3jR));
        mY3jR.osx7Pl0E();
        this.ivfTYNl = mY3jRIvfTYNl.oZ7qYn(new coil3.intercept.MY3jR(this, iMpOqqnEszJ2B0a, vI3TfJlkEszJ2B0a, null)).mTWLV();
    }

    @Override // coil3.NUIvmoc
    public aa9a0.XbU7b.AAnYcst aXYSYCVY() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public final MY3jR dUI84() {
        return this.eszJ2B0a;
    }

    @Override // coil3.NUIvmoc
    public b0p387t.LNd998w eLbhX59K() {
        return (b0p387t.LNd998w) this.eszJ2B0a.dUI84().getValue();
    }

    @Override // coil3.NUIvmoc
    public coil3.disk.MY3jR eszJ2B0a() {
        return (coil3.disk.MY3jR) this.eszJ2B0a.zDWsfFRp().getValue();
    }

    @Override // coil3.NUIvmoc
    public GU39Hcg getComponents() {
        return this.ivfTYNl;
    }

    public final void oZ7qYn(aa9a0.XbU7b xbU7b, JQAVH jqavh) {
        this.eszJ2B0a.osx7Pl0E();
        jqavh.eLbhX59K(xbU7b);
        aa9a0.XbU7b.LNd998w lNd998wMTWLV = xbU7b.mTWLV();
        if (lNd998wMTWLV != null) {
            lNd998wMTWLV.eLbhX59K(xbU7b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0154  */
    /* JADX WARN: Code duplicated, block: B:78:0x015e A[Catch: all -> 0x0044, TryCatch #3 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0158, B:78:0x015e, B:79:0x0169, B:81:0x016d, B:84:0x017b, B:85:0x0180, B:22:0x005f), top: B:107:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0169 A[Catch: all -> 0x0044, TryCatch #3 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0158, B:78:0x015e, B:79:0x0169, B:81:0x016d, B:84:0x017b, B:85:0x0180, B:22:0x005f), top: B:107:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x016d A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #3 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0158, B:78:0x015e, B:79:0x0169, B:81:0x016d, B:84:0x017b, B:85:0x0180, B:22:0x005f), top: B:107:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x017b A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #3 {all -> 0x0044, blocks: (B:15:0x003f, B:76:0x0158, B:78:0x015e, B:79:0x0169, B:81:0x016d, B:84:0x017b, B:85:0x0180, B:22:0x005f), top: B:107:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:94:0x0193 A[Catch: all -> 0x01a2, TRY_LEAVE, TryCatch #2 {all -> 0x01a2, blocks: (B:92:0x018f, B:94:0x0193, B:99:0x01a4, B:100:0x01a7), top: B:106:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a4 A[Catch: all -> 0x01a2, TRY_ENTER, TryCatch #2 {all -> 0x01a2, blocks: (B:92:0x018f, B:94:0x0193, B:99:0x01a4, B:100:0x01a7), top: B:106:0x018f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [coil3.Jg4Z0Io9] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [coil3.JQAVH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [coil3.JQAVH] */
    /* JADX WARN: Type inference failed for: r3v21, types: [coil3.JQAVH] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4, types: [coil3.JQAVH] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [aa9a0.XbU7b] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [coil3.JQAVH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [aa9a0.U080F] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object osx7Pl0E(aa9a0.XbU7b xbU7b, int i10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        aa9a0.U080F u080fAXYSYCVY;
        aa9a0.XbU7b xbU7b2;
        ?? r10;
        aa9a0.U080F u080f;
        SFMiYa sFMiYaAXYSYCVY;
        aa9a0.U080F u080f2;
        ?? r11;
        aa9a0.XbU7b xbU7b3;
        b0p387t.LNd998w lNd998wELbhX59K;
        b0p387t.LNd998w.RFQ3AA8 rfq3aa8EszJ2B0a;
        aa9a0.XbU7b xbU7b4;
        Object objDUI84;
        ?? r12;
        aa9a0.U080F u080f3;
        aa9a0.XbU7b xbU7b5;
        aa9a0.HicDZW hicDZW;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object obj = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r13 = rfq3aa9.label;
        ?? r14 = 2;
        ?? r15 = 1;
        try {
            try {
                if (r13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    u080fAXYSYCVY = this.zDWsfFRp.aXYSYCVY(xbU7b, FtzTzIH2.yxejkub(rfq3aa9.get$context()), i10 == 0);
                    u080fAXYSYCVY.gA0EO();
                    aa9a0.XbU7b xbU7bIvfTYNl = this.zDWsfFRp.ivfTYNl(xbU7b);
                    JQAVH jqavhEszJ2B0a = this.eszJ2B0a.ivfTYNl().eszJ2B0a(xbU7bIvfTYNl);
                    try {
                        if (Intrinsics.areEqual(xbU7bIvfTYNl.zDWsfFRp(), aa9a0.Lx1jI.eszJ2B0a)) {
                            throw new aa9a0.Bv3FS();
                        }
                        u080fAXYSYCVY.start();
                        if (i10 == 0) {
                            rfq3aa9.L$0 = u080fAXYSYCVY;
                            rfq3aa9.L$1 = xbU7bIvfTYNl;
                            rfq3aa9.L$2 = jqavhEszJ2B0a;
                            rfq3aa9.label = 1;
                            if (u080fAXYSYCVY.fk0tr(rfq3aa9) != coroutine_suspended) {
                                xbU7b2 = xbU7bIvfTYNl;
                                r10 = jqavhEszJ2B0a;
                                u080f = u080fAXYSYCVY;
                                u080fAXYSYCVY = u080f;
                                r13 = r10;
                            }
                        } else {
                            xbU7b2 = xbU7bIvfTYNl;
                            r13 = jqavhEszJ2B0a;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        r15 = u080fAXYSYCVY;
                        r14 = xbU7bIvfTYNl;
                        r13 = jqavhEszJ2B0a;
                        if (!(th instanceof CancellationException)) {
                            oZ7qYn(r14, r13);
                            throw th;
                        }
                        aa9a0.N1vNRFSd n1vNRFSdELbhX59K = coil3.util.GMtmhHQ.eLbhX59K(r14, th);
                        rjljd6i(n1vNRFSdELbhX59K, r14.eImdmIyv(), r13);
                        r15.ivfTYNl();
                        return n1vNRFSdELbhX59K;
                    }
                }
                if (r13 != 1) {
                    if (r13 == 2) {
                        sFMiYaAXYSYCVY = (SFMiYa) rfq3aa9.L$3;
                        JQAVH jqavh = (JQAVH) rfq3aa9.L$2;
                        aa9a0.XbU7b xbU7b6 = (aa9a0.XbU7b) rfq3aa9.L$1;
                        aa9a0.U080F u080f4 = (aa9a0.U080F) rfq3aa9.L$0;
                        ResultKt.throwOnFailure(obj);
                        r11 = jqavh;
                        xbU7b3 = xbU7b6;
                        u080f2 = u080f4;
                        SFMiYa sFMiYa = sFMiYaAXYSYCVY;
                        try {
                            bk1xwvoq.XbU7b xbU7b7 = (bk1xwvoq.XbU7b) obj;
                            r11.uTIfLNK0(xbU7b3, xbU7b7);
                            CoroutineContext coroutineContextYxejkub = xbU7b3.yxejkub();
                            xbU7b4 = xbU7b3;
                            try {
                                LNd998w lNd998w = new LNd998w(xbU7b4, this, xbU7b7, r11, sFMiYa, null);
                                rfq3aa9.L$0 = u080f2;
                                rfq3aa9.L$1 = xbU7b4;
                                rfq3aa9.L$2 = r11;
                                rfq3aa9.L$3 = null;
                                rfq3aa9.label = 3;
                                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextYxejkub, lNd998w, rfq3aa9);
                                if (objDUI84 != coroutine_suspended) {
                                    r12 = r11;
                                    u080f3 = u080f2;
                                    xbU7b5 = xbU7b4;
                                    obj = objDUI84;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th3) {
                                th = th3;
                                r13 = r11;
                                r15 = u080f2;
                                r14 = xbU7b4;
                                try {
                                    if (!(th instanceof CancellationException)) {
                                        oZ7qYn(r14, r13);
                                        throw th;
                                    }
                                    aa9a0.N1vNRFSd n1vNRFSdELbhX59K2 = coil3.util.GMtmhHQ.eLbhX59K(r14, th);
                                    rjljd6i(n1vNRFSdELbhX59K2, r14.eImdmIyv(), r13);
                                    r15.ivfTYNl();
                                    return n1vNRFSdELbhX59K2;
                                } catch (Throwable th4) {
                                    r15.ivfTYNl();
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            xbU7b4 = xbU7b3;
                        }
                    } else {
                        if (r13 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        JQAVH jqavh2 = (JQAVH) rfq3aa9.L$2;
                        xbU7b5 = (aa9a0.XbU7b) rfq3aa9.L$1;
                        u080f3 = (aa9a0.U080F) rfq3aa9.L$0;
                        ResultKt.throwOnFailure(obj);
                        r12 = jqavh2;
                    }
                    hicDZW = (aa9a0.HicDZW) obj;
                    if (hicDZW instanceof aa9a0.NUIvmoc) {
                        zPJpxWz((aa9a0.NUIvmoc) hicDZW, xbU7b5.eImdmIyv(), r12);
                    } else {
                        if (hicDZW instanceof aa9a0.N1vNRFSd) {
                            throw new NoWhenBranchMatchedException();
                        }
                        rjljd6i((aa9a0.N1vNRFSd) hicDZW, xbU7b5.eImdmIyv(), r12);
                    }
                    u080f3.ivfTYNl();
                    return hicDZW;
                }
                r13 = (JQAVH) rfq3aa9.L$2;
                xbU7b2 = (aa9a0.XbU7b) rfq3aa9.L$1;
                u080f = (aa9a0.U080F) rfq3aa9.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    r10 = r13;
                    u080fAXYSYCVY = u080f;
                    r13 = r10;
                } catch (Throwable th6) {
                    th = th6;
                    r14 = xbU7b2;
                    r15 = u080f;
                    if (!(th instanceof CancellationException)) {
                        oZ7qYn(r14, r13);
                        throw th;
                    }
                    aa9a0.N1vNRFSd n1vNRFSdELbhX59K3 = coil3.util.GMtmhHQ.eLbhX59K(r14, th);
                    rjljd6i(n1vNRFSdELbhX59K3, r14.eImdmIyv(), r13);
                    r15.ivfTYNl();
                    return n1vNRFSdELbhX59K3;
                }
                b0p387t.LNd998w.AAnYcst aAnYcstN84TFkA9 = xbU7b2.n84TFkA9();
                sFMiYaAXYSYCVY = (aAnYcstN84TFkA9 == null || (lNd998wELbhX59K = eLbhX59K()) == null || (rfq3aa8EszJ2B0a = lNd998wELbhX59K.eszJ2B0a(aAnYcstN84TFkA9)) == null) ? null : rfq3aa8EszJ2B0a.aXYSYCVY();
                a0pnrl77.MY3jR mY3jREImdmIyv = xbU7b2.eImdmIyv();
                if (mY3jREImdmIyv != null) {
                    mY3jREImdmIyv.eszJ2B0a(sFMiYaAXYSYCVY == null ? xbU7b2.nyeBEo() : sFMiYaAXYSYCVY);
                }
                r13.zDWsfFRp(xbU7b2);
                aa9a0.XbU7b.LNd998w lNd998wMTWLV = xbU7b2.mTWLV();
                if (lNd998wMTWLV != null) {
                    lNd998wMTWLV.zDWsfFRp(xbU7b2);
                }
                bk1xwvoq.GU39Hcg gU39HcgC1pvtY = xbU7b2.c1pvtY();
                r13.uYRSwDm(xbU7b2, gU39HcgC1pvtY);
                rfq3aa9.L$0 = u080fAXYSYCVY;
                rfq3aa9.L$1 = xbU7b2;
                rfq3aa9.L$2 = r13;
                rfq3aa9.L$3 = sFMiYaAXYSYCVY;
                rfq3aa9.label = 2;
                Object objZDWsfFRp = gU39HcgC1pvtY.zDWsfFRp(rfq3aa9);
                if (objZDWsfFRp != coroutine_suspended) {
                    u080f2 = u080fAXYSYCVY;
                    obj = objZDWsfFRp;
                    r11 = r13;
                    xbU7b3 = xbU7b2;
                    SFMiYa sFMiYa2 = sFMiYaAXYSYCVY;
                    bk1xwvoq.XbU7b xbU7b8 = (bk1xwvoq.XbU7b) obj;
                    r11.uTIfLNK0(xbU7b3, xbU7b8);
                    CoroutineContext coroutineContextYxejkub2 = xbU7b3.yxejkub();
                    xbU7b4 = xbU7b3;
                    LNd998w lNd998w2 = new LNd998w(xbU7b4, this, xbU7b8, r11, sFMiYa2, null);
                    rfq3aa9.L$0 = u080f2;
                    rfq3aa9.L$1 = xbU7b4;
                    rfq3aa9.L$2 = r11;
                    rfq3aa9.L$3 = null;
                    rfq3aa9.label = 3;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextYxejkub2, lNd998w2, rfq3aa9);
                    if (objDUI84 != coroutine_suspended) {
                        r12 = r11;
                        u080f3 = u080f2;
                        xbU7b5 = xbU7b4;
                        obj = objDUI84;
                        hicDZW = (aa9a0.HicDZW) obj;
                        if (hicDZW instanceof aa9a0.NUIvmoc) {
                            zPJpxWz((aa9a0.NUIvmoc) hicDZW, xbU7b5.eImdmIyv(), r12);
                        } else {
                            if (hicDZW instanceof aa9a0.N1vNRFSd) {
                                throw new NoWhenBranchMatchedException();
                            }
                            rjljd6i((aa9a0.N1vNRFSd) hicDZW, xbU7b5.eImdmIyv(), r12);
                        }
                        u080f3.ivfTYNl();
                        return hicDZW;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th7) {
                th = th7;
                r14 = xbU7b2;
                r15 = u080fAXYSYCVY;
                if (!(th instanceof CancellationException)) {
                    oZ7qYn(r14, r13);
                    throw th;
                }
                aa9a0.N1vNRFSd n1vNRFSdELbhX59K4 = coil3.util.GMtmhHQ.eLbhX59K(r14, th);
                rjljd6i(n1vNRFSdELbhX59K4, r14.eImdmIyv(), r13);
                r15.ivfTYNl();
                return n1vNRFSdELbhX59K4;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    public final void rjljd6i(aa9a0.N1vNRFSd n1vNRFSd, a0pnrl77.MY3jR mY3jR, JQAVH jqavh) {
        aa9a0.XbU7b request = n1vNRFSd.getRequest();
        this.eszJ2B0a.osx7Pl0E();
        if (mY3jR instanceof vg4mw.XbU7b) {
            vg4mw.N1vNRFSd n1vNRFSdEszJ2B0a = aa9a0.GU39Hcg.q1ORKN(n1vNRFSd.getRequest()).eszJ2B0a((vg4mw.XbU7b) mY3jR, n1vNRFSd);
            if (n1vNRFSdEszJ2B0a instanceof vg4mw.LNd998w) {
                mY3jR.zDWsfFRp(n1vNRFSd.sgXstV());
            } else {
                jqavh.jAM6dcNA(n1vNRFSd.getRequest(), n1vNRFSdEszJ2B0a);
                n1vNRFSdEszJ2B0a.eszJ2B0a();
                jqavh.rJCQt16(n1vNRFSd.getRequest(), n1vNRFSdEszJ2B0a);
            }
        } else if (mY3jR != null) {
            mY3jR.zDWsfFRp(n1vNRFSd.sgXstV());
        }
        jqavh.aXYSYCVY(request, n1vNRFSd);
        aa9a0.XbU7b.LNd998w lNd998wMTWLV = request.mTWLV();
        if (lNd998wMTWLV != null) {
            lNd998wMTWLV.aXYSYCVY(request, n1vNRFSd);
        }
    }

    @Override // coil3.NUIvmoc
    public Object zDWsfFRp(aa9a0.XbU7b xbU7b, Continuation continuation) {
        return !RkdvoZ.zDWsfFRp(xbU7b) ? osx7Pl0E(xbU7b, 1, continuation) : YcaGN.dUI84(new AAnYcst(xbU7b, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    public final void zPJpxWz(aa9a0.NUIvmoc nUIvmoc, a0pnrl77.MY3jR mY3jR, JQAVH jqavh) {
        aa9a0.XbU7b request = nUIvmoc.getRequest();
        nUIvmoc.eszJ2B0a();
        this.eszJ2B0a.osx7Pl0E();
        if (mY3jR instanceof vg4mw.XbU7b) {
            vg4mw.N1vNRFSd n1vNRFSdEszJ2B0a = aa9a0.GU39Hcg.q1ORKN(nUIvmoc.getRequest()).eszJ2B0a((vg4mw.XbU7b) mY3jR, nUIvmoc);
            if (n1vNRFSdEszJ2B0a instanceof vg4mw.LNd998w) {
                mY3jR.eLbhX59K(nUIvmoc.sgXstV());
            } else {
                jqavh.jAM6dcNA(nUIvmoc.getRequest(), n1vNRFSdEszJ2B0a);
                n1vNRFSdEszJ2B0a.eszJ2B0a();
                jqavh.rJCQt16(nUIvmoc.getRequest(), n1vNRFSdEszJ2B0a);
            }
        } else if (mY3jR != null) {
            mY3jR.eLbhX59K(nUIvmoc.sgXstV());
        }
        jqavh.eszJ2B0a(request, nUIvmoc);
        aa9a0.XbU7b.LNd998w lNd998wMTWLV = request.mTWLV();
        if (lNd998wMTWLV != null) {
            lNd998wMTWLV.eszJ2B0a(request, nUIvmoc);
        }
    }
}
