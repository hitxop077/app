package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.O0DWnU;
import androidx.compose.foundation.gestures.UvR31Td;
import androidx.compose.foundation.lazy.layout.BgOcqi;
import androidx.compose.foundation.lazy.layout.EY5bX;
import androidx.compose.foundation.lazy.layout.Qq2TyU2J;
import androidx.compose.foundation.lazy.layout.ZQB7k;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.layout.D4KLUvX;
import androidx.compose.ui.layout.KpPYc30;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AliKj1I implements UvR31Td {
    public final androidx.compose.foundation.lazy.layout.GU39Hcg aXYSYCVY;
    public final QwG7ExJ bsO5Vo;
    public final Qq2TyU2J c1pvtY;
    public final FjjWA4N ceTXybVl;
    public final FjjWA4N d3penA;
    public long dUI84;
    public final androidx.compose.foundation.lazy.layout.JQAVH eImdmIyv;
    public final H8UuVVi eLbhX59K;
    public final FjjWA4N eTQUrp;
    public final FjjWA4N egsKh;
    public final FjjWA4N eszJ2B0a;
    public final FjjWA4N fk0tr;
    public final FjjWA4N gA0EO;
    public int ivfTYNl;
    public fxz8mb.LNd998w jAM6dcNA;
    public final EY5bX jdF33N;
    public final androidx.compose.foundation.lazy.layout.AAnYcst mK94T;
    public boolean mTWLV;
    public final AjKBk n84TFkA9;
    public final KpPYc30 nyeBEo;
    public float oZ7qYn;
    public long osx7Pl0E;
    public final AjKBk oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public FjjWA4N rJCQt16;
    public float rjljd6i;
    public final androidx.compose.foundation.interaction.VVpVRy rtsRj;
    public final QwG7ExJ sMxPLer;
    public boolean uTIfLNK0;
    public int uYRSwDm;
    public long wtGiK9b;
    public Qq2TyU2J.AAnYcst yxejkub;
    public final FjjWA4N z3luKc;
    public int zDWsfFRp;
    public final UvR31Td zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.foundation.gestures.Qq2TyU2J) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, int i10) {
            AliKj1I.this.cn2fu(qq2TyU2J, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        public GU39Hcg() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int iBsO5Vo;
            if (!AliKj1I.this.eszJ2B0a()) {
                iBsO5Vo = AliKj1I.this.bsO5Vo();
            } else if (AliKj1I.this.ydGaB1bU() != -1) {
                iBsO5Vo = AliKj1I.this.ydGaB1bU();
            } else if (Math.abs(AliKj1I.this.sMxPLer()) >= Math.abs(AliKj1I.this.myMyVU())) {
                iBsO5Vo = AliKj1I.this.nyeBEo() ? AliKj1I.this.eImdmIyv() + 1 : AliKj1I.this.eImdmIyv();
            } else {
                iBsO5Vo = AliKj1I.this.bsO5Vo();
            }
            return Integer.valueOf(AliKj1I.this.rtsRj(iBsO5Vo));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AliKj1I.jNLC3lHE(AliKj1I.this, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        float F$0;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AliKj1I.this.uTIfLNK0(0, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ int $page;
        final /* synthetic */ float $pageOffsetFraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(float f10, int i10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$pageOffsetFraction = f10;
            this.$page = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AliKj1I.this.new N1vNRFSd(this.$pageOffsetFraction, this.$page, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = AliKj1I.this;
                this.label = 1;
                if (aliKj1I.rJCQt16(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            float f10 = this.$pageOffsetFraction;
            double d10 = f10;
            boolean z10 = false;
            if (-0.5d <= d10 && d10 <= 0.5d) {
                z10 = true;
            }
            if (z10) {
                AliKj1I.this.gbFHS2(AliKj1I.this.rtsRj(this.$page), this.$pageOffsetFraction, true);
                return Unit.INSTANCE;
            }
            throw new IllegalArgumentException(("pageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5").toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements KpPYc30 {
        public RFQ3AA8() {
        }

        @Override // androidx.compose.ui.layout.KpPYc30
        public void dUI84(D4KLUvX d4KLUvX) {
            AliKj1I.this.baBvqf(d4KLUvX);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        public W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(AliKj1I.this.eszJ2B0a() ? AliKj1I.this.sVizei() : AliKj1I.this.bsO5Vo());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public XbU7b() {
            super(1);
        }

        public final Float invoke(float f10) {
            return Float.valueOf(AliKj1I.this.bzHsCEa(f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }

    public AliKj1I(int i10, float f10, ZQB7k zQB7k) {
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5").toString());
        }
        this.eszJ2B0a = AWBQ0Hz.ivfTYNl(fu36n3.W7Cnq5.zDWsfFRp(fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K()), null, 2, null);
        this.aXYSYCVY = Gyx10a.eszJ2B0a(this);
        H8UuVVi h8UuVVi = new H8UuVVi(i10, f10, this);
        this.eLbhX59K = h8UuVVi;
        this.zDWsfFRp = i10;
        this.osx7Pl0E = LongCompanionObject.MAX_VALUE;
        this.zPJpxWz = O0DWnU.eszJ2B0a(new XbU7b());
        this.uTIfLNK0 = true;
        this.uYRSwDm = -1;
        this.rJCQt16 = SvaBAkIt.rjljd6i(ItX6BnZf.zPJpxWz(), SvaBAkIt.qLLw0g());
        this.jAM6dcNA = ItX6BnZf.eLbhX59K;
        this.rtsRj = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
        this.oyaOvpOs = ANdw3bYe.eszJ2B0a(-1);
        this.n84TFkA9 = ANdw3bYe.eszJ2B0a(i10);
        this.bsO5Vo = SvaBAkIt.zDWsfFRp(SvaBAkIt.oyaOvpOs(), new W7Cnq5());
        this.sMxPLer = SvaBAkIt.zDWsfFRp(SvaBAkIt.oyaOvpOs(), new GU39Hcg());
        this.c1pvtY = new Qq2TyU2J(zQB7k, null, 2, null);
        this.eImdmIyv = new androidx.compose.foundation.lazy.layout.JQAVH();
        this.mK94T = new androidx.compose.foundation.lazy.layout.AAnYcst();
        this.eTQUrp = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.nyeBEo = new RFQ3AA8();
        this.wtGiK9b = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);
        this.jdF33N = new EY5bX();
        h8UuVVi.zDWsfFRp();
        this.gA0EO = BgOcqi.eLbhX59K(null, 1, null);
        this.fk0tr = BgOcqi.eLbhX59K(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.z3luKc = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.egsKh = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.ceTXybVl = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.d3penA = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }

    private final void akPTh9t(boolean z10) {
        this.egsKh.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r8.osx7Pl0E(r6, r7, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object jNLC3lHE(androidx.compose.foundation.pager.AliKj1I r5, androidx.compose.foundation.ZQB7k r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.pager.AliKj1I.LNd998w
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.pager.AliKj1I$LNd998w r0 = (androidx.compose.foundation.pager.AliKj1I.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.AliKj1I$LNd998w r0 = new androidx.compose.foundation.pager.AliKj1I$LNd998w
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.pager.AliKj1I r5 = (androidx.compose.foundation.pager.AliKj1I) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.L$2
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.L$1
            r6 = r5
            androidx.compose.foundation.ZQB7k r6 = (androidx.compose.foundation.ZQB7k) r6
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.pager.AliKj1I r5 = (androidx.compose.foundation.pager.AliKj1I) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L4a:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.rJCQt16(r0)
            if (r8 != r1) goto L5c
            goto L7a
        L5c:
            boolean r8 = r5.eszJ2B0a()
            if (r8 != 0) goto L69
            int r8 = r5.bsO5Vo()
            r5.zlPyDfl(r8)
        L69:
            androidx.compose.foundation.gestures.UvR31Td r8 = r5.zPJpxWz
            r0.L$0 = r5
            r2 = 0
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.osx7Pl0E(r6, r7, r0)
            if (r6 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r6 = -1
            r5.pXVfQS(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.AliKj1I.jNLC3lHE(androidx.compose.foundation.pager.AliKj1I, androidx.compose.foundation.ZQB7k, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void mTWLV(AliKj1I aliKj1I, JmXmcSi jmXmcSi, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyMeasureResult");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        aliKj1I.yxejkub(jmXmcSi, z10);
    }

    private final void oqgjooY(boolean z10) {
        this.z3luKc.setValue(Boolean.valueOf(z10));
    }

    public static /* synthetic */ Object uYRSwDm(AliKj1I aliKj1I, int i10, float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateScrollToPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            hicDZW = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        }
        return aliKj1I.uTIfLNK0(i10, f10, hicDZW, continuation);
    }

    public static /* synthetic */ Object wZvYQ(AliKj1I aliKj1I, int i10, float f10, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToPage");
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        return aliKj1I.kOOHmYh(i10, f10, continuation);
    }

    public final D4KLUvX aNB31q() {
        return (D4KLUvX) this.eTQUrp.getValue();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public final boolean aXYSYCVY() {
        return ((Boolean) this.z3luKc.getValue()).booleanValue();
    }

    public final void baBvqf(D4KLUvX d4KLUvX) {
        this.eTQUrp.setValue(d4KLUvX);
    }

    public final int bsO5Vo() {
        return this.eLbhX59K.aXYSYCVY();
    }

    public final float bzHsCEa(float f10) {
        long jEszJ2B0a = LksRT6.eszJ2B0a(this);
        float f11 = this.oZ7qYn + f10;
        long jRoundToLong = MathKt.roundToLong(f11);
        this.oZ7qYn = f11 - jRoundToLong;
        if (Math.abs(f10) < 1.0E-4f) {
            return f10;
        }
        long j10 = jEszJ2B0a + jRoundToLong;
        long jCoerceIn = RangesKt.coerceIn(j10, this.dUI84, this.osx7Pl0E);
        boolean z10 = j10 != jCoerceIn;
        long j11 = jCoerceIn - jEszJ2B0a;
        float f12 = j11;
        this.rjljd6i = f12;
        if (Math.abs(j11) != 0) {
            this.ceTXybVl.setValue(Boolean.valueOf(f12 > 0.0f));
            this.d3penA.setValue(Boolean.valueOf(f12 < 0.0f));
        }
        JmXmcSi jmXmcSi = (JmXmcSi) this.rJCQt16.getValue();
        int i10 = (int) j11;
        if (jmXmcSi.bsO5Vo(-i10)) {
            yxejkub(jmXmcSi, true);
            BgOcqi.zDWsfFRp(this.gA0EO);
            this.q1ORKN++;
        } else {
            this.eLbhX59K.eszJ2B0a(i10);
            D4KLUvX d4KLUvXANB31q = aNB31q();
            if (d4KLUvXANB31q != null) {
                d4KLUvXANB31q.osx7Pl0E();
            }
            this.qLLw0g++;
        }
        return (z10 ? Long.valueOf(j11) : Float.valueOf(f10)).floatValue();
    }

    public final fxz8mb.LNd998w c1pvtY() {
        return this.jAM6dcNA;
    }

    public final int ceTXybVl() {
        return ((JmXmcSi) this.rJCQt16.getValue()).qLLw0g();
    }

    public final void cn2fu(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, int i10) {
        pXVfQS(rtsRj(i10));
    }

    public final EY5bX d3penA() {
        return this.jdF33N;
    }

    public final void dhljW(long j10) {
        this.wtGiK9b = j10;
    }

    public final int eImdmIyv() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public float eLbhX59K(float f10) {
        return this.zPJpxWz.eLbhX59K(f10);
    }

    public final androidx.compose.foundation.interaction.VVpVRy eTQUrp() {
        return this.rtsRj;
    }

    public final int egsKh() {
        return z3luKc() + ceTXybVl();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean eszJ2B0a() {
        return this.zPJpxWz.eszJ2B0a();
    }

    public final FjjWA4N f4bPf() {
        return this.gA0EO;
    }

    public final KpPYc30 fIz14cTt() {
        return this.nyeBEo;
    }

    public abstract int fk0tr();

    public final IntRange gA0EO() {
        return (IntRange) this.eLbhX59K.zDWsfFRp().getValue();
    }

    public final void gOqrBax(float f10, SFMiYa sFMiYa) {
        Qq2TyU2J.AAnYcst aAnYcst;
        Qq2TyU2J.AAnYcst aAnYcst2;
        Qq2TyU2J.AAnYcst aAnYcst3;
        if (this.uTIfLNK0 && !sFMiYa.zPJpxWz().isEmpty()) {
            boolean z10 = f10 > 0.0f;
            int index = z10 ? ((androidx.compose.foundation.pager.XbU7b) CollectionsKt.last(sFMiYa.zPJpxWz())).getIndex() + sFMiYa.q1ORKN() + 1 : (((androidx.compose.foundation.pager.XbU7b) CollectionsKt.first(sFMiYa.zPJpxWz())).getIndex() - sFMiYa.q1ORKN()) - 1;
            if (index < 0 || index >= fk0tr()) {
                return;
            }
            if (index != this.uYRSwDm) {
                if (this.mTWLV != z10 && (aAnYcst3 = this.yxejkub) != null) {
                    aAnYcst3.cancel();
                }
                this.mTWLV = z10;
                this.uYRSwDm = index;
                this.yxejkub = this.c1pvtY.ivfTYNl(index, this.wtGiK9b);
            }
            if (z10) {
                if ((((androidx.compose.foundation.pager.XbU7b) CollectionsKt.last(sFMiYa.zPJpxWz())).eszJ2B0a() + (sFMiYa.rjljd6i() + sFMiYa.qLLw0g())) - sFMiYa.ivfTYNl() >= f10 || (aAnYcst2 = this.yxejkub) == null) {
                    return;
                }
                aAnYcst2.eszJ2B0a();
                return;
            }
            if (sFMiYa.zDWsfFRp() - ((androidx.compose.foundation.pager.XbU7b) CollectionsKt.first(sFMiYa.zPJpxWz())).eszJ2B0a() >= (-f10) || (aAnYcst = this.yxejkub) == null) {
                return;
            }
            aAnYcst.eszJ2B0a();
        }
    }

    public final void gbFHS2(int i10, float f10, boolean z10) {
        this.eLbhX59K.osx7Pl0E(i10, f10);
        if (!z10) {
            BgOcqi.zDWsfFRp(this.fk0tr);
            return;
        }
        D4KLUvX d4KLUvXANB31q = aNB31q();
        if (d4KLUvXANB31q != null) {
            d4KLUvXANB31q.osx7Pl0E();
        }
    }

    public final boolean hOK23P5() {
        return ((int) fu36n3.W7Cnq5.uTIfLNK0(m7KrVcu())) == 0 && ((int) fu36n3.W7Cnq5.uYRSwDm(m7KrVcu())) == 0;
    }

    public final void htsFy(fxz8mb.LNd998w lNd998w) {
        this.jAM6dcNA = lNd998w;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public final boolean ivfTYNl() {
        return ((Boolean) this.egsKh.getValue()).booleanValue();
    }

    public final void jAM6dcNA(SFMiYa sFMiYa) {
        if (this.uYRSwDm == -1 || sFMiYa.zPJpxWz().isEmpty()) {
            return;
        }
        if (this.uYRSwDm != (this.mTWLV ? ((androidx.compose.foundation.pager.XbU7b) CollectionsKt.last(sFMiYa.zPJpxWz())).getIndex() + sFMiYa.q1ORKN() + 1 : (((androidx.compose.foundation.pager.XbU7b) CollectionsKt.first(sFMiYa.zPJpxWz())).getIndex() - sFMiYa.q1ORKN()) - 1)) {
            this.uYRSwDm = -1;
            Qq2TyU2J.AAnYcst aAnYcst = this.yxejkub;
            if (aAnYcst != null) {
                aAnYcst.cancel();
            }
            this.yxejkub = null;
        }
    }

    public final FjjWA4N jdF33N() {
        return this.fk0tr;
    }

    public final Object kOOHmYh(int i10, float f10, Continuation continuation) {
        Object objZDWsfFRp = UvR31Td.zDWsfFRp(this, null, new N1vNRFSd(f10, i10, null), continuation, 1, null);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final long m7KrVcu() {
        return ((fu36n3.W7Cnq5) this.eszJ2B0a.getValue()).bsO5Vo();
    }

    public final int mK94T() {
        return this.ivfTYNl;
    }

    public final float myMyVU() {
        return Math.min(this.jAM6dcNA.wsnPLH(ItX6BnZf.rjljd6i()), z3luKc() / 2.0f) / z3luKc();
    }

    public final androidx.compose.foundation.lazy.layout.JQAVH n84TFkA9() {
        return this.eImdmIyv;
    }

    public boolean nyeBEo() {
        return ((Boolean) this.ceTXybVl.getValue()).booleanValue();
    }

    public final void oFBLnx7(long j10) {
        this.eszJ2B0a.setValue(fu36n3.W7Cnq5.zDWsfFRp(j10));
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public Object osx7Pl0E(androidx.compose.foundation.ZQB7k zQB7k, Function2 function2, Continuation continuation) {
        return jNLC3lHE(this, zQB7k, function2, continuation);
    }

    public final androidx.compose.foundation.lazy.layout.AAnYcst oyaOvpOs() {
        return this.mK94T;
    }

    public final void pXVfQS(int i10) {
        this.oyaOvpOs.dUI84(i10);
    }

    public final Object rJCQt16(Continuation continuation) {
        Object objZDWsfFRp = this.mK94T.zDWsfFRp(continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final boolean rrOpSI(float f10) {
        if (wtGiK9b().eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Vertical) {
            if (Math.signum(f10) == Math.signum(-fu36n3.W7Cnq5.uYRSwDm(m7KrVcu()))) {
                return true;
            }
        } else if (Math.signum(f10) == Math.signum(-fu36n3.W7Cnq5.uTIfLNK0(m7KrVcu()))) {
            return true;
        }
        return hOK23P5();
    }

    public final int rtsRj(int i10) {
        if (fk0tr() > 0) {
            return RangesKt.coerceIn(i10, 0, fk0tr() - 1);
        }
        return 0;
    }

    public final float sMxPLer() {
        return this.eLbhX59K.eLbhX59K();
    }

    public final int sVizei() {
        return this.n84TFkA9.zDWsfFRp();
    }

    public final Qq2TyU2J sgXstV() {
        return this.c1pvtY;
    }

    public final void supclA(JmXmcSi jmXmcSi) {
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
        try {
            if (Math.abs(this.rjljd6i) > 0.5f && this.uTIfLNK0 && rrOpSI(this.rjljd6i)) {
                gOqrBax(this.rjljd6i, jmXmcSi);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        if (androidx.compose.foundation.pager.ItX6BnZf.zDWsfFRp(r1, r10, r3, r4, r5, r6) == r0) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object uTIfLNK0(int r10, float r11, androidx.compose.animation.core.HicDZW r12, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.pager.AliKj1I.MY3jR
            if (r0 == 0) goto L14
            r0 = r13
            androidx.compose.foundation.pager.AliKj1I$MY3jR r0 = (androidx.compose.foundation.pager.AliKj1I.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.foundation.pager.AliKj1I$MY3jR r0 = new androidx.compose.foundation.pager.AliKj1I$MY3jR
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L48
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r13)
            goto La5
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            float r11 = r6.F$0
            int r10 = r6.I$0
            java.lang.Object r12 = r6.L$1
            androidx.compose.animation.core.HicDZW r12 = (androidx.compose.animation.core.HicDZW) r12
            java.lang.Object r1 = r6.L$0
            androidx.compose.foundation.pager.AliKj1I r1 = (androidx.compose.foundation.pager.AliKj1I) r1
            kotlin.ResultKt.throwOnFailure(r13)
        L46:
            r4 = r12
            goto L76
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            int r13 = r9.bsO5Vo()
            if (r10 != r13) goto L5a
            float r13 = r9.sMxPLer()
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 != 0) goto L5a
            goto L60
        L5a:
            int r13 = r9.fk0tr()
            if (r13 != 0) goto L63
        L60:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L63:
            r6.L$0 = r9
            r6.L$1 = r12
            r6.I$0 = r10
            r6.F$0 = r11
            r6.label = r3
            java.lang.Object r13 = r9.rJCQt16(r6)
            if (r13 != r0) goto L74
            goto La4
        L74:
            r1 = r9
            goto L46
        L76:
            double r12 = (double) r11
            r7 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r3 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r3 > 0) goto La8
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r12 > 0) goto La8
            int r10 = r1.rtsRj(r10)
            int r12 = r1.egsKh()
            float r12 = (float) r12
            float r3 = r11 * r12
            r11 = r1
            androidx.compose.foundation.lazy.layout.GU39Hcg r1 = r11.aXYSYCVY
            androidx.compose.foundation.pager.AliKj1I$AAnYcst r5 = new androidx.compose.foundation.pager.AliKj1I$AAnYcst
            r5.<init>()
            r11 = 0
            r6.L$0 = r11
            r6.L$1 = r11
            r6.label = r2
            r2 = r10
            java.lang.Object r10 = androidx.compose.foundation.pager.ItX6BnZf.eszJ2B0a(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto La5
        La4:
            return r0
        La5:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        La8:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r12 = "pageOffsetFraction "
            r10.append(r12)
            r10.append(r11)
            java.lang.String r11 = " is not within the range -0.5 to 0.5"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.AliKj1I.uTIfLNK0(int, float, androidx.compose.animation.core.HicDZW, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final SFMiYa wtGiK9b() {
        return (SFMiYa) this.rJCQt16.getValue();
    }

    public final int ydGaB1bU() {
        return this.oyaOvpOs.zDWsfFRp();
    }

    public final int yiLiUsMh(NUIvmoc nUIvmoc, int i10) {
        return this.eLbhX59K.ivfTYNl(nUIvmoc, i10);
    }

    public final void yxejkub(JmXmcSi jmXmcSi, boolean z10) {
        if (z10) {
            this.eLbhX59K.zPJpxWz(jmXmcSi.mTWLV());
        } else {
            this.eLbhX59K.qLLw0g(jmXmcSi);
            jAM6dcNA(jmXmcSi);
        }
        this.rJCQt16.setValue(jmXmcSi);
        oqgjooY(jmXmcSi.uYRSwDm());
        akPTh9t(jmXmcSi.uTIfLNK0());
        androidx.compose.foundation.pager.N1vNRFSd n1vNRFSdRJCQt16 = jmXmcSi.rJCQt16();
        if (n1vNRFSdRJCQt16 != null) {
            this.zDWsfFRp = n1vNRFSdRJCQt16.getIndex();
        }
        this.ivfTYNl = jmXmcSi.n84TFkA9();
        supclA(jmXmcSi);
        this.osx7Pl0E = ItX6BnZf.dUI84(jmXmcSi, fk0tr());
        this.dUI84 = ItX6BnZf.oZ7qYn(jmXmcSi, fk0tr());
    }

    public final int z3luKc() {
        return ((JmXmcSi) this.rJCQt16.getValue()).rjljd6i();
    }

    public final void zlPyDfl(int i10) {
        this.n84TFkA9.dUI84(i10);
    }

    public AliKj1I(int i10, float f10) {
        this(i10, f10, null);
    }
}
