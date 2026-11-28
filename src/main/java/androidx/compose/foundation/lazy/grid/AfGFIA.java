package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.O0DWnU;
import androidx.compose.foundation.gestures.UvR31Td;
import androidx.compose.foundation.lazy.layout.BgOcqi;
import androidx.compose.foundation.lazy.layout.CWlPQz9u;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.layout.D4KLUvX;
import androidx.compose.ui.layout.KpPYc30;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA implements UvR31Td {
    public static final RFQ3AA8 bsO5Vo = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH sMxPLer = androidx.compose.runtime.saveable.MY3jR.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);
    public final ItX6BnZf aXYSYCVY;
    public int dUI84;
    public final FjjWA4N eLbhX59K;
    public final IMpOqqn eszJ2B0a;
    public float ivfTYNl;
    public final FjjWA4N jAM6dcNA;
    public final androidx.compose.foundation.lazy.grid.N1vNRFSd mTWLV;
    public final FjjWA4N n84TFkA9;
    public boolean oZ7qYn;
    public final UvR31Td osx7Pl0E;
    public final FjjWA4N oyaOvpOs;
    public final LazyLayoutItemAnimator q1ORKN;
    public final androidx.compose.foundation.lazy.layout.AAnYcst qLLw0g;
    public final androidx.compose.foundation.lazy.layout.EY5bX rJCQt16;
    public D4KLUvX rjljd6i;
    public final FjjWA4N rtsRj;
    public final androidx.compose.foundation.lazy.layout.JQAVH uTIfLNK0;
    public final androidx.compose.foundation.lazy.layout.Qq2TyU2J uYRSwDm;
    public final RkdvoZ yxejkub;
    public final androidx.compose.foundation.interaction.VVpVRy zDWsfFRp;
    public final KpPYc30 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final AfGFIA invoke(List<Integer> list) {
            return new AfGFIA(list.get(0).intValue(), list.get(1).intValue());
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
            return AfGFIA.this.new GU39Hcg(this.$index, this.$scrollOffset, continuation);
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
            AfGFIA.this.sgXstV(this.$index, this.$scrollOffset, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        public HicDZW() {
            super(1);
        }

        public final Float invoke(float f10) {
            return Float.valueOf(-AfGFIA.this.egsKh(-f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RkdvoZ {
        public LNd998w() {
        }

        @Override // androidx.compose.foundation.lazy.grid.RkdvoZ
        public List eszJ2B0a(int i10) {
            ArrayList arrayList = new ArrayList();
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            AfGFIA afGFIA = AfGFIA.this;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
            try {
                List list = (List) ((JmXmcSi) afGFIA.eLbhX59K.getValue()).mTWLV().invoke(Integer.valueOf(i10));
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Pair pair = (Pair) list.get(i11);
                    arrayList.add(afGFIA.nyeBEo().ivfTYNl(((Number) pair.getFirst()).intValue(), ((fxz8mb.AAnYcst) pair.getSecond()).jAM6dcNA()));
                }
                Unit unit = Unit.INSTANCE;
                return arrayList;
            } finally {
                mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<Integer> invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, AfGFIA afGFIA) {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(afGFIA.jAM6dcNA()), Integer.valueOf(afGFIA.rtsRj())});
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
            IMpOqqn iMpOqqn = AfGFIA.this.eszJ2B0a;
            int i10 = this.$firstVisibleItemIndex;
            androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
            androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, mY3jR.osx7Pl0E(lx1jIZDWsfFRp), lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null);
            iMpOqqn.eszJ2B0a(cWlPQz9u, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a() {
            return AfGFIA.sMxPLer;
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
            return AfGFIA.this.osx7Pl0E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements KpPYc30 {
        public XbU7b() {
        }

        @Override // androidx.compose.ui.layout.KpPYc30
        public void dUI84(D4KLUvX d4KLUvX) {
            AfGFIA.this.rjljd6i = d4KLUvX;
        }
    }

    public AfGFIA(int i10, int i11, IMpOqqn iMpOqqn) {
        this.eszJ2B0a = iMpOqqn;
        ItX6BnZf itX6BnZf = new ItX6BnZf(i10, i11);
        this.aXYSYCVY = itX6BnZf;
        this.eLbhX59K = SvaBAkIt.rjljd6i(RNKsLmd.eszJ2B0a, SvaBAkIt.qLLw0g());
        this.zDWsfFRp = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
        this.osx7Pl0E = O0DWnU.eszJ2B0a(new HicDZW());
        this.oZ7qYn = true;
        this.zPJpxWz = new XbU7b();
        this.qLLw0g = new androidx.compose.foundation.lazy.layout.AAnYcst();
        this.q1ORKN = new LazyLayoutItemAnimator();
        this.uTIfLNK0 = new androidx.compose.foundation.lazy.layout.JQAVH();
        this.uYRSwDm = new androidx.compose.foundation.lazy.layout.Qq2TyU2J(iMpOqqn.aXYSYCVY(), new N1vNRFSd(i10));
        this.yxejkub = new LNd998w();
        this.mTWLV = new androidx.compose.foundation.lazy.grid.N1vNRFSd(this);
        this.rJCQt16 = new androidx.compose.foundation.lazy.layout.EY5bX();
        itX6BnZf.aXYSYCVY();
        this.jAM6dcNA = BgOcqi.eLbhX59K(null, 1, null);
        this.rtsRj = BgOcqi.eLbhX59K(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.oyaOvpOs = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.n84TFkA9 = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }

    public static /* synthetic */ Object d3penA(AfGFIA afGFIA, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return afGFIA.ceTXybVl(i10, i11, continuation);
    }

    private void f4bPf(boolean z10) {
        this.n84TFkA9.setValue(Boolean.valueOf(z10));
    }

    private void myMyVU(boolean z10) {
        this.oyaOvpOs.setValue(Boolean.valueOf(z10));
    }

    public static /* synthetic */ Object q1ORKN(AfGFIA afGFIA, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return afGFIA.qLLw0g(i10, i11, continuation);
    }

    public static /* synthetic */ void uYRSwDm(AfGFIA afGFIA, JmXmcSi jmXmcSi, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        afGFIA.uTIfLNK0(jmXmcSi, z10);
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean aXYSYCVY() {
        return ((Boolean) this.oyaOvpOs.getValue()).booleanValue();
    }

    public final O5Z56VT6 bsO5Vo() {
        return (O5Z56VT6) this.eLbhX59K.getValue();
    }

    public final IntRange c1pvtY() {
        return (IntRange) this.aXYSYCVY.aXYSYCVY().getValue();
    }

    public final Object ceTXybVl(int i10, int i11, Continuation continuation) {
        Object objZDWsfFRp = UvR31Td.zDWsfFRp(this, null, new GU39Hcg(i10, i11, null), continuation, 1, null);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final int eImdmIyv() {
        return fk0tr() * 100;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public float eLbhX59K(float f10) {
        return this.osx7Pl0E.eLbhX59K(f10);
    }

    public final FjjWA4N eTQUrp() {
        return this.jAM6dcNA;
    }

    public final float egsKh(float f10) {
        if ((f10 < 0.0f && !aXYSYCVY()) || (f10 > 0.0f && !ivfTYNl())) {
            return 0.0f;
        }
        if (Math.abs(this.ivfTYNl) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.ivfTYNl).toString());
        }
        float f11 = this.ivfTYNl + f10;
        this.ivfTYNl = f11;
        if (Math.abs(f11) > 0.5f) {
            JmXmcSi jmXmcSi = (JmXmcSi) this.eLbhX59K.getValue();
            float f12 = this.ivfTYNl;
            if (jmXmcSi.n84TFkA9(MathKt.roundToInt(f12))) {
                uTIfLNK0(jmXmcSi, true);
                BgOcqi.zDWsfFRp(this.jAM6dcNA);
                z3luKc(f12 - this.ivfTYNl, jmXmcSi);
            } else {
                D4KLUvX d4KLUvX = this.rjljd6i;
                if (d4KLUvX != null) {
                    d4KLUvX.osx7Pl0E();
                }
                z3luKc(f12 - this.ivfTYNl, bsO5Vo());
            }
        }
        if (Math.abs(this.ivfTYNl) <= 0.5f) {
            return f10;
        }
        float f13 = f10 - this.ivfTYNl;
        this.ivfTYNl = 0.0f;
        return f13;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean eszJ2B0a() {
        return this.osx7Pl0E.eszJ2B0a();
    }

    public final int fk0tr() {
        return ((JmXmcSi) this.eLbhX59K.getValue()).rJCQt16();
    }

    public final float gA0EO() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean ivfTYNl() {
        return ((Boolean) this.n84TFkA9.getValue()).booleanValue();
    }

    public final int jAM6dcNA() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public final KpPYc30 jdF33N() {
        return this.zPJpxWz;
    }

    public final androidx.compose.foundation.lazy.layout.EY5bX mK94T() {
        return this.rJCQt16;
    }

    public final androidx.compose.foundation.lazy.layout.JQAVH mTWLV() {
        return this.uTIfLNK0;
    }

    public final LazyLayoutItemAnimator n84TFkA9() {
        return this.q1ORKN;
    }

    public final androidx.compose.foundation.lazy.layout.Qq2TyU2J nyeBEo() {
        return this.uYRSwDm;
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.AfGFIA.W7Cnq5
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.grid.AfGFIA$W7Cnq5 r0 = (androidx.compose.foundation.lazy.grid.AfGFIA.W7Cnq5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.AfGFIA$W7Cnq5 r0 = new androidx.compose.foundation.lazy.grid.AfGFIA$W7Cnq5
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
            androidx.compose.foundation.lazy.grid.AfGFIA r2 = (androidx.compose.foundation.lazy.grid.AfGFIA) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AAnYcst r8 = r5.qLLw0g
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
            androidx.compose.foundation.gestures.UvR31Td r8 = r2.osx7Pl0E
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.AfGFIA.osx7Pl0E(androidx.compose.foundation.ZQB7k, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final androidx.compose.foundation.interaction.VVpVRy oyaOvpOs() {
        return this.zDWsfFRp;
    }

    public final Object qLLw0g(int i10, int i11, Continuation continuation) {
        Object objZDWsfFRp = androidx.compose.foundation.lazy.layout.W7Cnq5.zDWsfFRp(this.mTWLV, i10, i11, eImdmIyv(), rJCQt16(), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final fxz8mb.LNd998w rJCQt16() {
        return ((JmXmcSi) this.eLbhX59K.getValue()).uTIfLNK0();
    }

    public final int rtsRj() {
        return this.aXYSYCVY.eLbhX59K();
    }

    public final FjjWA4N sMxPLer() {
        return this.rtsRj;
    }

    public final void sgXstV(int i10, int i11, boolean z10) {
        if (this.aXYSYCVY.eszJ2B0a() != i10 || this.aXYSYCVY.eLbhX59K() != i11) {
            this.q1ORKN.yxejkub();
        }
        this.aXYSYCVY.zDWsfFRp(i10, i11);
        if (!z10) {
            BgOcqi.zDWsfFRp(this.rtsRj);
            return;
        }
        D4KLUvX d4KLUvX = this.rjljd6i;
        if (d4KLUvX != null) {
            d4KLUvX.osx7Pl0E();
        }
    }

    public final void uTIfLNK0(JmXmcSi jmXmcSi, boolean z10) {
        this.ivfTYNl -= jmXmcSi.q1ORKN();
        this.eLbhX59K.setValue(jmXmcSi);
        f4bPf(jmXmcSi.zPJpxWz());
        myMyVU(jmXmcSi.qLLw0g());
        if (z10) {
            this.aXYSYCVY.rjljd6i(jmXmcSi.yxejkub());
        } else {
            this.aXYSYCVY.oZ7qYn(jmXmcSi);
            if (this.oZ7qYn) {
                this.eszJ2B0a.zDWsfFRp(this.yxejkub, jmXmcSi);
            }
        }
        this.dUI84++;
    }

    public final D4KLUvX wtGiK9b() {
        return this.rjljd6i;
    }

    public final int ydGaB1bU(Bv3FS bv3FS, int i10) {
        return this.aXYSYCVY.zPJpxWz(bv3FS, i10);
    }

    public final androidx.compose.foundation.lazy.layout.AAnYcst yxejkub() {
        return this.qLLw0g;
    }

    public final void z3luKc(float f10, O5Z56VT6 o5z56vt6) {
        if (this.oZ7qYn) {
            this.eszJ2B0a.eLbhX59K(this.yxejkub, f10, o5z56vt6);
        }
    }

    public AfGFIA(int i10, int i11) {
        this(i10, i11, PGzD6265.aXYSYCVY(0, 1, null));
    }
}
