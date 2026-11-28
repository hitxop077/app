package androidx.compose.foundation;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CPitRVD implements androidx.compose.foundation.gestures.UvR31Td {
    public static final RFQ3AA8 rjljd6i = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH zPJpxWz = androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);
    public final androidx.compose.runtime.AjKBk eszJ2B0a;
    public float ivfTYNl;
    public final androidx.compose.runtime.AjKBk aXYSYCVY = ANdw3bYe.eszJ2B0a(0);
    public final androidx.compose.foundation.interaction.VVpVRy eLbhX59K = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
    public androidx.compose.runtime.AjKBk zDWsfFRp = ANdw3bYe.eszJ2B0a(IntCompanionObject.MAX_VALUE);
    public final androidx.compose.foundation.gestures.UvR31Td osx7Pl0E = androidx.compose.foundation.gestures.O0DWnU.eszJ2B0a(new XbU7b());
    public final QwG7ExJ dUI84 = SvaBAkIt.ivfTYNl(new N1vNRFSd());
    public final QwG7ExJ oZ7qYn = SvaBAkIt.ivfTYNl(new LNd998w());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final CPitRVD invoke(int i10) {
            return new CPitRVD(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(CPitRVD.this.yxejkub() > 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Integer invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, CPitRVD cPitRVD) {
            return Integer.valueOf(cPitRVD.yxejkub());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(CPitRVD.this.yxejkub() < CPitRVD.this.uYRSwDm());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a() {
            return CPitRVD.zPJpxWz;
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        public XbU7b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }

        public final Float invoke(float f10) {
            float fYxejkub = CPitRVD.this.yxejkub() + f10 + CPitRVD.this.ivfTYNl;
            float fCoerceIn = RangesKt.coerceIn(fYxejkub, 0.0f, CPitRVD.this.uYRSwDm());
            boolean z10 = fYxejkub == fCoerceIn;
            float fYxejkub2 = fCoerceIn - CPitRVD.this.yxejkub();
            int iRound = Math.round(fYxejkub2);
            CPitRVD cPitRVD = CPitRVD.this;
            cPitRVD.jAM6dcNA(cPitRVD.yxejkub() + iRound);
            CPitRVD.this.ivfTYNl = fYxejkub2 - iRound;
            if (!z10) {
                f10 = fYxejkub2;
            }
            return Float.valueOf(f10);
        }
    }

    public CPitRVD(int i10) {
        this.eszJ2B0a = ANdw3bYe.eszJ2B0a(i10);
    }

    public static /* synthetic */ Object q1ORKN(CPitRVD cPitRVD, int i10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hicDZW = new androidx.compose.animation.core.CuakH3s9(0.0f, 0.0f, null, 7, null);
        }
        return cPitRVD.qLLw0g(i10, hicDZW, continuation);
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean aXYSYCVY() {
        return ((Boolean) this.dUI84.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public float eLbhX59K(float f10) {
        return this.osx7Pl0E.eLbhX59K(f10);
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean eszJ2B0a() {
        return this.osx7Pl0E.eszJ2B0a();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean ivfTYNl() {
        return ((Boolean) this.oZ7qYn.getValue()).booleanValue();
    }

    public final void jAM6dcNA(int i10) {
        this.eszJ2B0a.dUI84(i10);
    }

    public final Object mTWLV(int i10, Continuation continuation) {
        return androidx.compose.foundation.gestures.EY5bX.eLbhX59K(this, i10 - yxejkub(), continuation);
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public Object osx7Pl0E(ZQB7k zQB7k, Function2 function2, Continuation continuation) {
        Object objOsx7Pl0E = this.osx7Pl0E.osx7Pl0E(zQB7k, function2, continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }

    public final Object qLLw0g(int i10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation) {
        Object objEszJ2B0a = androidx.compose.foundation.gestures.EY5bX.eszJ2B0a(this, i10 - yxejkub(), hicDZW, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public final void rJCQt16(int i10) {
        this.zDWsfFRp.dUI84(i10);
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
        try {
            if (yxejkub() > i10) {
                jAM6dcNA(i10);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
        }
    }

    public final void rtsRj(int i10) {
        this.aXYSYCVY.dUI84(i10);
    }

    public final androidx.compose.foundation.interaction.VVpVRy uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final int uYRSwDm() {
        return this.zDWsfFRp.zDWsfFRp();
    }

    public final int yxejkub() {
        return this.eszJ2B0a.zDWsfFRp();
    }
}
