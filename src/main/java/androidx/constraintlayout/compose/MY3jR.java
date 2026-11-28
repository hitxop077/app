package androidx.constraintlayout.compose;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Function3[][] aXYSYCVY = {new Function3[]{W7Cnq5.INSTANCE, GU39Hcg.INSTANCE}, new Function3[]{HicDZW.INSTANCE, JQAVH.INSTANCE}};
    public static final Function2[][] eLbhX59K = {new Function2[]{RFQ3AA8.INSTANCE, LNd998w.INSTANCE}, new Function2[]{N1vNRFSd.INSTANCE, XbU7b.INSTANCE}};
    public static final Function2 zDWsfFRp = AAnYcst.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR mY3jR, Object other) {
            Intrinsics.checkNotNullParameter(mY3jR, "$this$null");
            Intrinsics.checkNotNullParameter(other, "other");
            mY3jR.d3penA(null);
            mY3jR.ceTXybVl(null);
            mY3jR.rjljd6i(null);
            mY3jR.oZ7qYn(null);
            vdb0zgj.MY3jR mY3jRDUI84 = mY3jR.dUI84(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRDUI84, "baselineToBaseline(other)");
            return mY3jRDUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function3 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other, fxz8mb.AXWzg4r layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            MY3jR.eszJ2B0a.eLbhX59K(arrayOf, layoutDirection);
            vdb0zgj.MY3jR mY3jRN84TFkA9 = arrayOf.n84TFkA9(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRN84TFkA9, "leftToRight(other)");
            return mY3jRN84TFkA9;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function3 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other, fxz8mb.AXWzg4r layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            MY3jR.eszJ2B0a.zDWsfFRp(arrayOf, layoutDirection);
            vdb0zgj.MY3jR mY3jRMK94T = arrayOf.mK94T(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRMK94T, "rightToLeft(other)");
            return mY3jRMK94T;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function3 {
        public static final JQAVH INSTANCE = new JQAVH();

        public JQAVH() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other, fxz8mb.AXWzg4r layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            MY3jR.eszJ2B0a.zDWsfFRp(arrayOf, layoutDirection);
            vdb0zgj.MY3jR mY3jRETQUrp = arrayOf.eTQUrp(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRETQUrp, "rightToRight(other)");
            return mY3jRETQUrp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.d3penA(null);
            arrayOf.dUI84(null);
            vdb0zgj.MY3jR mY3jRCeTXybVl = arrayOf.ceTXybVl(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRCeTXybVl, "topToBottom(other)");
            return mY3jRCeTXybVl;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0566MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.oZ7qYn(null);
            arrayOf.dUI84(null);
            vdb0zgj.MY3jR mY3jRRjljd6i = arrayOf.rjljd6i(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRRjljd6i, "bottomToTop(other)");
            return mY3jRRjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.ceTXybVl(null);
            arrayOf.dUI84(null);
            vdb0zgj.MY3jR mY3jRD3penA = arrayOf.d3penA(other);
            Intrinsics.checkNotNullExpressionValue(mY3jRD3penA, "topToTop(other)");
            return mY3jRD3penA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function3 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other, fxz8mb.AXWzg4r layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            MY3jR.eszJ2B0a.eLbhX59K(arrayOf, layoutDirection);
            vdb0zgj.MY3jR mY3jROyaOvpOs = arrayOf.oyaOvpOs(other);
            Intrinsics.checkNotNullExpressionValue(mY3jROyaOvpOs, "leftToLeft(other)");
            return mY3jROyaOvpOs;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final vdb0zgj.MY3jR invoke(vdb0zgj.MY3jR arrayOf, Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.rjljd6i(null);
            arrayOf.dUI84(null);
            vdb0zgj.MY3jR mY3jROZ7qYn = arrayOf.oZ7qYn(other);
            Intrinsics.checkNotNullExpressionValue(mY3jROZ7qYn, "bottomToBottom(other)");
            return mY3jROZ7qYn;
        }
    }

    public final int dUI84(int i10, fxz8mb.AXWzg4r layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        if (i10 >= 0) {
            return i10;
        }
        return layoutDirection == fxz8mb.AXWzg4r.Ltr ? i10 + 2 : (-i10) - 1;
    }

    public final void eLbhX59K(vdb0zgj.MY3jR mY3jR, fxz8mb.AXWzg4r aXWzg4r) {
        mY3jR.oyaOvpOs(null);
        mY3jR.n84TFkA9(null);
        int i10 = C0566MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i10 == 1) {
            mY3jR.egsKh(null);
            mY3jR.z3luKc(null);
        } else {
            if (i10 != 2) {
                return;
            }
            mY3jR.uTIfLNK0(null);
            mY3jR.q1ORKN(null);
        }
    }

    public final Function2[][] ivfTYNl() {
        return eLbhX59K;
    }

    public final Function3[][] osx7Pl0E() {
        return aXYSYCVY;
    }

    public final void zDWsfFRp(vdb0zgj.MY3jR mY3jR, fxz8mb.AXWzg4r aXWzg4r) {
        mY3jR.mK94T(null);
        mY3jR.eTQUrp(null);
        int i10 = C0566MY3jR.eszJ2B0a[aXWzg4r.ordinal()];
        if (i10 == 1) {
            mY3jR.uTIfLNK0(null);
            mY3jR.q1ORKN(null);
        } else {
            if (i10 != 2) {
                return;
            }
            mY3jR.egsKh(null);
            mY3jR.z3luKc(null);
        }
    }
}
