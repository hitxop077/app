package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.CuakH3s9;
import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.animation.core.Wg91SLQ;
import androidx.compose.foundation.gestures.O0DWnU;
import androidx.compose.foundation.gestures.UvR31Td;
import androidx.compose.foundation.lazy.layout.BgOcqi;
import androidx.compose.foundation.lazy.layout.CWlPQz9u;
import androidx.compose.foundation.lazy.layout.EY5bX;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.Qq2TyU2J;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.layout.D4KLUvX;
import androidx.compose.ui.layout.KpPYc30;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 implements UvR31Td {
    public static final RFQ3AA8 eImdmIyv = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH mK94T = androidx.compose.runtime.saveable.MY3jR.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);
    public boolean aXYSYCVY;
    public final FjjWA4N bsO5Vo;
    public androidx.compose.animation.core.Lx1jI c1pvtY;
    public final androidx.compose.foundation.interaction.VVpVRy dUI84;
    public O5Z56VT6 eLbhX59K;
    public final XR9Xco eszJ2B0a;
    public final androidx.compose.foundation.lazy.XbU7b ivfTYNl;
    public final Jg4Z0Io9 jAM6dcNA;
    public final androidx.compose.foundation.lazy.layout.JQAVH mTWLV;
    public final FjjWA4N n84TFkA9;
    public float oZ7qYn;
    public final FjjWA4N osx7Pl0E;
    public final FjjWA4N oyaOvpOs;
    public D4KLUvX q1ORKN;
    public boolean qLLw0g;
    public final Qq2TyU2J rJCQt16;
    public final UvR31Td rjljd6i;
    public final EY5bX rtsRj;
    public final FjjWA4N sMxPLer;
    public final KpPYc30 uTIfLNK0;
    public final androidx.compose.foundation.lazy.layout.AAnYcst uYRSwDm;
    public final LazyLayoutItemAnimator yxejkub;
    public final RkdvoZ zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final PGzD6265 invoke(List<Integer> list) {
            return new PGzD6265(list.get(0).intValue(), list.get(1).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ int $index;
        final /* synthetic */ int $scrollOffset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(int i10, int i11, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$index = i10;
            this.$scrollOffset = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new GU39Hcg(this.$index, this.$scrollOffset, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PGzD6265.this.aNB31q(this.$index, this.$scrollOffset, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        public HicDZW() {
            super(1);
        }

        public final Float invoke(float f10) {
            return Float.valueOf(-PGzD6265.this.d3penA(-f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.Lx1jI lx1jI = PGzD6265.this.c1pvtY;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                CuakH3s9 cuakH3s9Q1ORKN = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, Boxing.boxFloat(0.5f), 1, null);
                this.label = 1;
                if (PNhZ1c.zPJpxWz(lx1jI, fBoxFloat, cuakH3s9Q1ORKN, true, null, this, 8, null) == coroutine_suspended) {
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
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Jg4Z0Io9 {
        public LNd998w() {
        }

        @Override // androidx.compose.foundation.lazy.Jg4Z0Io9
        public Qq2TyU2J.AAnYcst eszJ2B0a(int i10) {
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            PGzD6265 pGzD6265 = PGzD6265.this;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
            try {
                return PGzD6265.this.jdF33N().ivfTYNl(i10, ((O5Z56VT6) pGzD6265.osx7Pl0E.getValue()).q1ORKN());
            } finally {
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PGzD6265.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.Lx1jI lx1jI = PGzD6265.this.c1pvtY;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                CuakH3s9 cuakH3s9Q1ORKN = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, Boxing.boxFloat(0.5f), 1, null);
                this.label = 1;
                if (PNhZ1c.zPJpxWz(lx1jI, fBoxFloat, cuakH3s9Q1ORKN, true, null, this, 8, null) == coroutine_suspended) {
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
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<Integer> invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, PGzD6265 pGzD6265) {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(pGzD6265.rtsRj()), Integer.valueOf(pGzD6265.oyaOvpOs())});
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ int $firstVisibleItemIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(int i10) {
            super(1);
            this.$firstVisibleItemIndex = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CWlPQz9u) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CWlPQz9u cWlPQz9u) {
            XR9Xco xR9Xco = PGzD6265.this.eszJ2B0a;
            int i10 = this.$firstVisibleItemIndex;
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, mY3jR.osx7Pl0E(lx1jIZDWsfFRp), lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null);
            xR9Xco.eszJ2B0a(cWlPQz9u, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a() {
            return PGzD6265.mK94T;
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PGzD6265.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements KpPYc30 {
        public XbU7b() {
        }

        @Override // androidx.compose.ui.layout.KpPYc30
        public void dUI84(D4KLUvX d4KLUvX) {
            PGzD6265.this.q1ORKN = d4KLUvX;
        }
    }

    public PGzD6265(int i10, int i11, XR9Xco xR9Xco) {
        this.eszJ2B0a = xR9Xco;
        RkdvoZ rkdvoZ = new RkdvoZ(i10, i11);
        this.zDWsfFRp = rkdvoZ;
        this.ivfTYNl = new androidx.compose.foundation.lazy.XbU7b(this);
        this.osx7Pl0E = SvaBAkIt.rjljd6i(AliKj1I.aXYSYCVY, SvaBAkIt.qLLw0g());
        this.dUI84 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
        this.rjljd6i = O0DWnU.eszJ2B0a(new HicDZW());
        this.qLLw0g = true;
        this.uTIfLNK0 = new XbU7b();
        this.uYRSwDm = new androidx.compose.foundation.lazy.layout.AAnYcst();
        this.yxejkub = new LazyLayoutItemAnimator();
        this.mTWLV = new androidx.compose.foundation.lazy.layout.JQAVH();
        this.rJCQt16 = new Qq2TyU2J(xR9Xco.aXYSYCVY(), new N1vNRFSd(i10));
        this.jAM6dcNA = new LNd998w();
        this.rtsRj = new EY5bX();
        rkdvoZ.aXYSYCVY();
        this.oyaOvpOs = BgOcqi.eLbhX59K(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.n84TFkA9 = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.bsO5Vo = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.sMxPLer = BgOcqi.eLbhX59K(null, 1, null);
        Wg91SLQ wg91SLQRjljd6i = androidx.compose.animation.core.FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE);
        Float fValueOf = Float.valueOf(0.0f);
        this.c1pvtY = androidx.compose.animation.core.Bv3FS.zDWsfFRp(wg91SLQRjljd6i, fValueOf, fValueOf, 0L, 0L, false, 56, null);
    }

    public static /* synthetic */ Object myMyVU(PGzD6265 pGzD6265, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return pGzD6265.f4bPf(i10, i11, continuation);
    }

    public static /* synthetic */ Object uTIfLNK0(PGzD6265 pGzD6265, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return pGzD6265.q1ORKN(i10, i11, continuation);
    }

    public static /* synthetic */ void yxejkub(PGzD6265 pGzD6265, O5Z56VT6 o5z56vt6, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        pGzD6265.uYRSwDm(o5z56vt6, z10, z11);
    }

    public final void aNB31q(int i10, int i11, boolean z10) {
        if (this.zDWsfFRp.eszJ2B0a() != i10 || this.zDWsfFRp.eLbhX59K() != i11) {
            this.yxejkub.yxejkub();
        }
        this.zDWsfFRp.zDWsfFRp(i10, i11);
        if (!z10) {
            BgOcqi.zDWsfFRp(this.oyaOvpOs);
            return;
        }
        D4KLUvX d4KLUvX = this.q1ORKN;
        if (d4KLUvX != null) {
            d4KLUvX.osx7Pl0E();
        }
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean aXYSYCVY() {
        return ((Boolean) this.n84TFkA9.getValue()).booleanValue();
    }

    public final androidx.compose.foundation.interaction.VVpVRy bsO5Vo() {
        return this.dUI84;
    }

    public final Gyx10a c1pvtY() {
        return (Gyx10a) this.osx7Pl0E.getValue();
    }

    public final void ceTXybVl(float f10, Gyx10a gyx10a) {
        if (this.qLLw0g) {
            this.eszJ2B0a.eLbhX59K(this.jAM6dcNA, f10, gyx10a);
        }
    }

    public final float d3penA(float f10) {
        if ((f10 < 0.0f && !aXYSYCVY()) || (f10 > 0.0f && !ivfTYNl())) {
            return 0.0f;
        }
        if (Math.abs(this.oZ7qYn) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.oZ7qYn).toString());
        }
        float f11 = this.oZ7qYn + f10;
        this.oZ7qYn = f11;
        if (Math.abs(f11) > 0.5f) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.osx7Pl0E.getValue();
            float f12 = this.oZ7qYn;
            int iRound = Math.round(f12);
            O5Z56VT6 o5z56vt7 = this.eLbhX59K;
            boolean zBsO5Vo = o5z56vt6.bsO5Vo(iRound, !this.aXYSYCVY);
            if (zBsO5Vo && o5z56vt7 != null) {
                zBsO5Vo = o5z56vt7.bsO5Vo(iRound, true);
            }
            if (zBsO5Vo) {
                uYRSwDm(o5z56vt6, this.aXYSYCVY, true);
                BgOcqi.zDWsfFRp(this.sMxPLer);
                ceTXybVl(f12 - this.oZ7qYn, o5z56vt6);
            } else {
                D4KLUvX d4KLUvX = this.q1ORKN;
                if (d4KLUvX != null) {
                    d4KLUvX.osx7Pl0E();
                }
                ceTXybVl(f12 - this.oZ7qYn, c1pvtY());
            }
        }
        if (Math.abs(this.oZ7qYn) <= 0.5f) {
            return f10;
        }
        float f13 = f10 - this.oZ7qYn;
        this.oZ7qYn = 0.0f;
        return f13;
    }

    public final FjjWA4N eImdmIyv() {
        return this.oyaOvpOs;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public float eLbhX59K(float f10) {
        return this.rjljd6i.eLbhX59K(f10);
    }

    public final EY5bX eTQUrp() {
        return this.rtsRj;
    }

    public final float egsKh() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean eszJ2B0a() {
        return this.rjljd6i.eszJ2B0a();
    }

    public final Object f4bPf(int i10, int i11, Continuation continuation) {
        Object objZDWsfFRp = UvR31Td.zDWsfFRp(this, null, new GU39Hcg(i10, i11, null), continuation, 1, null);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final void fIz14cTt(float f10, fxz8mb.LNd998w lNd998w, QLaNltKD qLaNltKD) {
        if (f10 <= lNd998w.wsnPLH(AliKj1I.eszJ2B0a)) {
            return;
        }
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
        try {
            float fFloatValue = ((Number) this.c1pvtY.getValue()).floatValue();
            if (this.c1pvtY.fk0tr()) {
                this.c1pvtY = androidx.compose.animation.core.Bv3FS.dUI84(this.c1pvtY, fFloatValue - f10, 0.0f, 0L, 0L, false, 30, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new JQAVH(null), 3, null);
            } else {
                this.c1pvtY = new androidx.compose.animation.core.Lx1jI(androidx.compose.animation.core.FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), Float.valueOf(-f10), null, 0L, 0L, false, 60, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new Lx1jI(null), 3, null);
            }
        } finally {
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
        }
    }

    public final KpPYc30 fk0tr() {
        return this.uTIfLNK0;
    }

    public final D4KLUvX gA0EO() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean ivfTYNl() {
        return ((Boolean) this.bsO5Vo.getValue()).booleanValue();
    }

    public final fxz8mb.LNd998w jAM6dcNA() {
        return ((O5Z56VT6) this.osx7Pl0E.getValue()).yxejkub();
    }

    public final Qq2TyU2J jdF33N() {
        return this.rJCQt16;
    }

    public final IntRange mK94T() {
        return (IntRange) this.zDWsfFRp.aXYSYCVY().getValue();
    }

    public final androidx.compose.foundation.lazy.layout.AAnYcst mTWLV() {
        return this.uYRSwDm;
    }

    public final boolean n84TFkA9() {
        return this.aXYSYCVY;
    }

    public final FjjWA4N nyeBEo() {
        return this.sMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        if (r8.osx7Pl0E(r6, r7, r0) == r1) goto L22;
     */
    @Override // androidx.compose.foundation.gestures.UvR31Td
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object osx7Pl0E(androidx.compose.foundation.ZQB7k r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.PGzD6265.W7Cnq5
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.PGzD6265$W7Cnq5 r0 = (androidx.compose.foundation.lazy.PGzD6265.W7Cnq5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.PGzD6265$W7Cnq5 r0 = new androidx.compose.foundation.lazy.PGzD6265$W7Cnq5
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.ZQB7k r6 = (androidx.compose.foundation.ZQB7k) r6
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.lazy.PGzD6265 r2 = (androidx.compose.foundation.lazy.PGzD6265) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AAnYcst r8 = r5.uYRSwDm
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r8.zDWsfFRp(r0)
            if (r8 != r1) goto L59
            goto L6b
        L59:
            r2 = r5
        L5a:
            androidx.compose.foundation.gestures.UvR31Td r8 = r2.rjljd6i
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.osx7Pl0E(r6, r7, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.PGzD6265.osx7Pl0E(androidx.compose.foundation.ZQB7k, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int oyaOvpOs() {
        return this.zDWsfFRp.eLbhX59K();
    }

    public final Object q1ORKN(int i10, int i11, Continuation continuation) {
        Object objZDWsfFRp = androidx.compose.foundation.lazy.layout.W7Cnq5.zDWsfFRp(this.ivfTYNl, i10, i11, 100, jAM6dcNA(), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final androidx.compose.foundation.lazy.layout.JQAVH rJCQt16() {
        return this.mTWLV;
    }

    public final int rtsRj() {
        return this.zDWsfFRp.eszJ2B0a();
    }

    public final LazyLayoutItemAnimator sMxPLer() {
        return this.yxejkub;
    }

    public final int sVizei(VVpVRy vVpVRy, int i10) {
        return this.zDWsfFRp.zPJpxWz(vVpVRy, i10);
    }

    public final void sgXstV(boolean z10) {
        this.bsO5Vo.setValue(Boolean.valueOf(z10));
    }

    public final void uYRSwDm(O5Z56VT6 o5z56vt6, boolean z10, boolean z11) {
        if (!z10 && this.aXYSYCVY) {
            this.eLbhX59K = o5z56vt6;
            return;
        }
        if (z10) {
            this.aXYSYCVY = true;
        }
        sgXstV(o5z56vt6.zPJpxWz());
        ydGaB1bU(o5z56vt6.qLLw0g());
        this.oZ7qYn -= o5z56vt6.uTIfLNK0();
        this.osx7Pl0E.setValue(o5z56vt6);
        if (z11) {
            this.zDWsfFRp.rjljd6i(o5z56vt6.rJCQt16());
        } else {
            this.zDWsfFRp.oZ7qYn(o5z56vt6);
            if (this.qLLw0g) {
                this.eszJ2B0a.zDWsfFRp(this.jAM6dcNA, o5z56vt6);
            }
        }
        if (z10) {
            fIz14cTt(o5z56vt6.n84TFkA9(), o5z56vt6.yxejkub(), o5z56vt6.uYRSwDm());
        }
        this.zPJpxWz++;
    }

    public final O5Z56VT6 wtGiK9b() {
        return this.eLbhX59K;
    }

    public final void ydGaB1bU(boolean z10) {
        this.n84TFkA9.setValue(Boolean.valueOf(z10));
    }

    public final float z3luKc() {
        return ((Number) this.c1pvtY.getValue()).floatValue();
    }

    public PGzD6265(int i10, int i11) {
        this(i10, i11, H8UuVVi.aXYSYCVY(0, 1, null));
    }
}
