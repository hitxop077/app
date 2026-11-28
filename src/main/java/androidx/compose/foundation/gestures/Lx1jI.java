package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ZQB7k;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.foundation.relocation.GU39Hcg, androidx.compose.ui.node.IMpOqqn, androidx.compose.ui.node.GU39Hcg {
    public final QLaNltKD cOkM2;
    public boolean gzG2nSGx;
    public androidx.compose.ui.layout.Jg4Z0Io9 kEFka3;
    public final boolean lw3QOa;
    public boolean lxTJQA;
    public fu36n3.HicDZW nhkrxQ;
    public boolean sRtu3PUY;
    public AliKj1I xnFvJEz;
    public HicDZW ytgMq;
    public final GU39Hcg qLTwSRg = new GU39Hcg();
    public long aunfN = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AliKj1I.values().length];
            try {
                iArr[AliKj1I.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AliKj1I.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final kotlinx.coroutines.SFMiYa aXYSYCVY;
        public final Function0 eszJ2B0a;

        public MY3jR(Function0 function0, kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = sFMiYa;
        }

        public final Function0 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final kotlinx.coroutines.SFMiYa eszJ2B0a() {
            return this.aXYSYCVY;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0050  */
        public String toString() {
            String str;
            kotlinx.coroutines.O0DWnU o0DWnU = (kotlinx.coroutines.O0DWnU) this.aXYSYCVY.get$context().get(kotlinx.coroutines.O0DWnU.vo5p9AUA);
            String strJAM6dcNA = o0DWnU != null ? o0DWnU.jAM6dcNA() : null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Request@");
            String string = Integer.toString(hashCode(), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb2.append(string);
            if (strJAM6dcNA != null) {
                str = '[' + strJAM6dcNA + "](";
                if (str == null) {
                    str = "(";
                }
            } else {
                str = "(";
            }
            sb2.append(str);
            sb2.append("currentBounds()=");
            sb2.append(this.eszJ2B0a.invoke());
            sb2.append(", continuation=");
            sb2.append(this.aXYSYCVY);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ ECK8f $animationState;
        final /* synthetic */ HicDZW $bringIntoViewSpec;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IDClkQ0 $animationJob;
            final /* synthetic */ ECK8f $animationState;
            final /* synthetic */ HicDZW $bringIntoViewSpec;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ ECK8f $animationState;
                final /* synthetic */ HicDZW $bringIntoViewSpec;
                final /* synthetic */ Lx1jI this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(Lx1jI lx1jI, ECK8f eCK8f, HicDZW hicDZW) {
                    super(0);
                    this.this$0 = lx1jI;
                    this.$animationState = eCK8f;
                    this.$bringIntoViewSpec = hicDZW;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m71invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m71invoke() {
                    GU39Hcg gU39Hcg = this.this$0.qLTwSRg;
                    Lx1jI lx1jI = this.this$0;
                    while (true) {
                        if (!gU39Hcg.eszJ2B0a.eImdmIyv()) {
                            break;
                        }
                        fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) ((MY3jR) gU39Hcg.eszJ2B0a.mK94T()).aXYSYCVY().invoke();
                        if (!(hicDZW == null ? true : Lx1jI.wbdsoq(lx1jI, hicDZW, 0L, 1, null))) {
                            break;
                        } else {
                            ((MY3jR) gU39Hcg.eszJ2B0a.jdF33N(gU39Hcg.eszJ2B0a.bsO5Vo() - 1)).eszJ2B0a().resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                        }
                    }
                    if (this.this$0.gzG2nSGx) {
                        fu36n3.HicDZW hicDZWRoOlr = this.this$0.roOlr();
                        if (hicDZWRoOlr != null && Lx1jI.wbdsoq(this.this$0, hicDZWRoOlr, 0L, 1, null)) {
                            this.this$0.gzG2nSGx = false;
                        }
                    }
                    this.$animationState.zPJpxWz(this.this$0.lfkSI(this.$bringIntoViewSpec));
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Lx1jI$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0337MY3jR extends Lambda implements Function1 {
                final /* synthetic */ PGzD6265 $$this$scroll;
                final /* synthetic */ IDClkQ0 $animationJob;
                final /* synthetic */ ECK8f $animationState;
                final /* synthetic */ Lx1jI this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0337MY3jR(Lx1jI lx1jI, ECK8f eCK8f, IDClkQ0 iDClkQ0, PGzD6265 pGzD6265) {
                    super(1);
                    this.this$0 = lx1jI;
                    this.$animationState = eCK8f;
                    this.$animationJob = iDClkQ0;
                    this.$$this$scroll = pGzD6265;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(float f10) {
                    float f11 = this.this$0.sRtu3PUY ? 1.0f : -1.0f;
                    QLaNltKD qLaNltKD = this.this$0.cOkM2;
                    float fETQUrp = f11 * qLaNltKD.eTQUrp(qLaNltKD.n84TFkA9(this.$$this$scroll.aXYSYCVY(qLaNltKD.n84TFkA9(qLaNltKD.nyeBEo(f11 * f10)), androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY())));
                    if (Math.abs(fETQUrp) < Math.abs(f10)) {
                        HUx1xD.osx7Pl0E(this.$animationJob, "Scroll animation cancelled because scroll was not consumed (" + fETQUrp + " < " + f10 + ')', null, 2, null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ECK8f eCK8f, Lx1jI lx1jI, HicDZW hicDZW, IDClkQ0 iDClkQ0, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$animationState = eCK8f;
                this.this$0 = lx1jI;
                this.$bringIntoViewSpec = hicDZW;
                this.$animationJob = iDClkQ0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$animationState, this.this$0, this.$bringIntoViewSpec, this.$animationJob, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    PGzD6265 pGzD6265 = (PGzD6265) this.L$0;
                    this.$animationState.zPJpxWz(this.this$0.lfkSI(this.$bringIntoViewSpec));
                    ECK8f eCK8f = this.$animationState;
                    C0337MY3jR c0337MY3jR = new C0337MY3jR(this.this$0, eCK8f, this.$animationJob, pGzD6265);
                    AAnYcst aAnYcst = new AAnYcst(this.this$0, this.$animationState, this.$bringIntoViewSpec);
                    this.label = 1;
                    if (eCK8f.oZ7qYn(c0337MY3jR, aAnYcst, this) == coroutine_suspended) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ECK8f eCK8f, HicDZW hicDZW, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$animationState = eCK8f;
            this.$bringIntoViewSpec = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = Lx1jI.this.new RFQ3AA8(this.$animationState, this.$bringIntoViewSpec, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        IDClkQ0 iDClkQ0Yxejkub = FtzTzIH2.yxejkub(((kotlinx.coroutines.QLaNltKD) this.L$0).getCoroutineContext());
                        Lx1jI.this.lxTJQA = true;
                        QLaNltKD qLaNltKD = Lx1jI.this.cOkM2;
                        ZQB7k zQB7k = ZQB7k.Default;
                        MY3jR mY3jR = new MY3jR(this.$animationState, Lx1jI.this, this.$bringIntoViewSpec, iDClkQ0Yxejkub, null);
                        this.label = 1;
                        if (qLaNltKD.bsO5Vo(zQB7k, mY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Lx1jI.this.qLTwSRg.zDWsfFRp();
                    Lx1jI.this.lxTJQA = false;
                    Lx1jI.this.qLTwSRg.aXYSYCVY(null);
                    Lx1jI.this.gzG2nSGx = false;
                    return Unit.INSTANCE;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Lx1jI.this.lxTJQA = false;
                Lx1jI.this.qLTwSRg.aXYSYCVY(null);
                Lx1jI.this.gzG2nSGx = false;
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(AliKj1I aliKj1I, QLaNltKD qLaNltKD, boolean z10, HicDZW hicDZW) {
        this.xnFvJEz = aliKj1I;
        this.cOkM2 = qLaNltKD;
        this.sRtu3PUY = z10;
        this.ytgMq = hicDZW;
    }

    public static /* synthetic */ boolean wbdsoq(Lx1jI lx1jI, fu36n3.HicDZW hicDZW, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = lx1jI.aunfN;
        }
        return lx1jI.nMgzJAb(hicDZW, j10);
    }

    public final long cSLNcU(fu36n3.HicDZW hicDZW, long j10) {
        long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(j10);
        int i10 = AAnYcst.eszJ2B0a[this.xnFvJEz.ordinal()];
        if (i10 == 1) {
            return fu36n3.GU39Hcg.eszJ2B0a(0.0f, hLnhOuCL().aXYSYCVY(hicDZW.q1ORKN(), hicDZW.ivfTYNl() - hicDZW.q1ORKN(), fu36n3.VVpVRy.dUI84(jIvfTYNl)));
        }
        if (i10 == 2) {
            return fu36n3.GU39Hcg.eszJ2B0a(hLnhOuCL().aXYSYCVY(hicDZW.rjljd6i(), hicDZW.zPJpxWz() - hicDZW.rjljd6i(), fu36n3.VVpVRy.rjljd6i(jIvfTYNl)), 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.lw3QOa;
    }

    public final long e6rmnLZn() {
        return this.aunfN;
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void hFmLjv(long j10) {
        fu36n3.HicDZW hicDZWRoOlr;
        long j11 = this.aunfN;
        this.aunfN = j10;
        if (nuVNgEgU(j10, j11) < 0 && (hicDZWRoOlr = roOlr()) != null) {
            fu36n3.HicDZW hicDZW = this.nhkrxQ;
            if (hicDZW == null) {
                hicDZW = hicDZWRoOlr;
            }
            if (!this.lxTJQA && !this.gzG2nSGx && nMgzJAb(hicDZW, j11) && !nMgzJAb(hicDZWRoOlr, j10)) {
                this.gzG2nSGx = true;
                rjEcYLh();
            }
            this.nhkrxQ = hicDZWRoOlr;
        }
    }

    public final HicDZW hLnhOuCL() {
        HicDZW hicDZW = this.ytgMq;
        return hicDZW == null ? (HicDZW) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, JQAVH.eszJ2B0a()) : hicDZW;
    }

    public final fu36n3.HicDZW jG8vLKI(fu36n3.HicDZW hicDZW, long j10) {
        return hicDZW.oyaOvpOs(fu36n3.W7Cnq5.n84TFkA9(cSLNcU(hicDZW, j10)));
    }

    public final void kD6QDVn(AliKj1I aliKj1I, boolean z10, HicDZW hicDZW) {
        this.xnFvJEz = aliKj1I;
        this.sRtu3PUY = z10;
        this.ytgMq = hicDZW;
    }

    public final float lfkSI(HicDZW hicDZW) {
        if (fxz8mb.NUIvmoc.ivfTYNl(this.aunfN, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
            return 0.0f;
        }
        fu36n3.HicDZW hicDZWYFlnvGrD = yFlnvGrD();
        if (hicDZWYFlnvGrD == null) {
            hicDZWYFlnvGrD = this.gzG2nSGx ? roOlr() : null;
            if (hicDZWYFlnvGrD == null) {
                return 0.0f;
            }
        }
        long jIvfTYNl = fxz8mb.O5Z56VT6.ivfTYNl(this.aunfN);
        int i10 = AAnYcst.eszJ2B0a[this.xnFvJEz.ordinal()];
        if (i10 == 1) {
            return hicDZW.aXYSYCVY(hicDZWYFlnvGrD.q1ORKN(), hicDZWYFlnvGrD.ivfTYNl() - hicDZWYFlnvGrD.q1ORKN(), fu36n3.VVpVRy.dUI84(jIvfTYNl));
        }
        if (i10 == 2) {
            return hicDZW.aXYSYCVY(hicDZWYFlnvGrD.rjljd6i(), hicDZWYFlnvGrD.zPJpxWz() - hicDZWYFlnvGrD.rjljd6i(), fu36n3.VVpVRy.rjljd6i(jIvfTYNl));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.compose.foundation.relocation.GU39Hcg
    public Object mdZSo(Function0 function0, Continuation continuation) throws Throwable {
        fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) function0.invoke();
        if (hicDZW == null || wbdsoq(this, hicDZW, 0L, 1, null)) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (this.qLTwSRg.eLbhX59K(new MY3jR(function0, vI3TfJlk)) && !this.lxTJQA) {
            rjEcYLh();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final boolean nMgzJAb(fu36n3.HicDZW hicDZW, long j10) {
        long jCSLNcU = cSLNcU(hicDZW, j10);
        return Math.abs(fu36n3.W7Cnq5.uTIfLNK0(jCSLNcU)) <= 0.5f && Math.abs(fu36n3.W7Cnq5.uYRSwDm(jCSLNcU)) <= 0.5f;
    }

    public final int nuVNgEgU(long j10, long j11) {
        int i10 = AAnYcst.eszJ2B0a[this.xnFvJEz.ordinal()];
        if (i10 == 1) {
            return Intrinsics.compare(fxz8mb.NUIvmoc.osx7Pl0E(j10), fxz8mb.NUIvmoc.osx7Pl0E(j11));
        }
        if (i10 == 2) {
            return Intrinsics.compare(fxz8mb.NUIvmoc.dUI84(j10), fxz8mb.NUIvmoc.dUI84(j11));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void pOWyalWZ(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.kEFka3 = jg4Z0Io9;
    }

    public final void rjEcYLh() {
        HicDZW hicDZWHLnhOuCL = hLnhOuCL();
        if (this.lxTJQA) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new RFQ3AA8(new ECK8f(hicDZWHLnhOuCL.eszJ2B0a()), hicDZWHLnhOuCL, null), 1, null);
    }

    public final fu36n3.HicDZW roOlr() {
        if (!aaT6EaG()) {
            return null;
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9QLLw0g = androidx.compose.ui.node.Lx1jI.qLLw0g(this);
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.kEFka3;
        if (jg4Z0Io9 != null) {
            if (!jg4Z0Io9.oyaOvpOs()) {
                jg4Z0Io9 = null;
            }
            if (jg4Z0Io9 != null) {
                return jg4Z0Io9QLLw0g.f4bPf(jg4Z0Io9, false);
            }
        }
        return null;
    }

    @Override // androidx.compose.foundation.relocation.GU39Hcg
    public fu36n3.HicDZW sxIF4R1(fu36n3.HicDZW hicDZW) {
        if (fxz8mb.NUIvmoc.ivfTYNl(this.aunfN, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return jG8vLKI(hicDZW, this.aunfN);
    }

    public final int xh7Miikf(long j10, long j11) {
        int i10 = AAnYcst.eszJ2B0a[this.xnFvJEz.ordinal()];
        if (i10 == 1) {
            return Float.compare(fu36n3.VVpVRy.dUI84(j10), fu36n3.VVpVRy.dUI84(j11));
        }
        if (i10 == 2) {
            return Float.compare(fu36n3.VVpVRy.rjljd6i(j10), fu36n3.VVpVRy.rjljd6i(j11));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final fu36n3.HicDZW yFlnvGrD() {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.qLTwSRg.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        fu36n3.HicDZW hicDZW = null;
        if (iBsO5Vo > 0) {
            int i10 = iBsO5Vo - 1;
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            do {
                fu36n3.HicDZW hicDZW2 = (fu36n3.HicDZW) ((MY3jR) objArrOyaOvpOs[i10]).aXYSYCVY().invoke();
                if (hicDZW2 != null) {
                    if (xh7Miikf(hicDZW2.qLLw0g(), fxz8mb.O5Z56VT6.ivfTYNl(this.aunfN)) > 0) {
                        return hicDZW == null ? hicDZW2 : hicDZW;
                    }
                    hicDZW = hicDZW2;
                }
                i10--;
            } while (i10 >= 0);
        }
        return hicDZW;
    }
}
