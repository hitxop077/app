package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends androidx.compose.ui.platform.MY3jR {
    public static RFQ3AA8 osx7Pl0E;
    public androidx.compose.ui.text.QLaNltKD eLbhX59K;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;
    public static final androidx.compose.ui.text.style.HicDZW dUI84 = androidx.compose.ui.text.style.HicDZW.Rtl;
    public static final androidx.compose.ui.text.style.HicDZW oZ7qYn = androidx.compose.ui.text.style.HicDZW.Ltr;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a() {
            if (RFQ3AA8.osx7Pl0E == null) {
                RFQ3AA8.osx7Pl0E = new RFQ3AA8(null);
            }
            RFQ3AA8 rfq3aa8 = RFQ3AA8.osx7Pl0E;
            Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
            return rfq3aa8;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] aXYSYCVY(int i10) {
        int iRJCQt16;
        if (zDWsfFRp().length() <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > zDWsfFRp().length()) {
            androidx.compose.ui.text.QLaNltKD qLaNltKD = this.eLbhX59K;
            if (qLaNltKD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD = null;
            }
            iRJCQt16 = qLaNltKD.rJCQt16(zDWsfFRp().length());
        } else {
            androidx.compose.ui.text.QLaNltKD qLaNltKD2 = this.eLbhX59K;
            if (qLaNltKD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD2 = null;
            }
            int iRJCQt17 = qLaNltKD2.rJCQt16(i10);
            iRJCQt16 = rjljd6i(iRJCQt17, oZ7qYn) + 1 == i10 ? iRJCQt17 : iRJCQt17 - 1;
        }
        if (iRJCQt16 < 0) {
            return null;
        }
        return eLbhX59K(rjljd6i(iRJCQt16, dUI84), rjljd6i(iRJCQt16, oZ7qYn) + 1);
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] eszJ2B0a(int i10) {
        int iRJCQt16;
        if (zDWsfFRp().length() <= 0 || i10 >= zDWsfFRp().length()) {
            return null;
        }
        if (i10 < 0) {
            androidx.compose.ui.text.QLaNltKD qLaNltKD = this.eLbhX59K;
            if (qLaNltKD == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD = null;
            }
            iRJCQt16 = qLaNltKD.rJCQt16(0);
        } else {
            androidx.compose.ui.text.QLaNltKD qLaNltKD2 = this.eLbhX59K;
            if (qLaNltKD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD2 = null;
            }
            int iRJCQt17 = qLaNltKD2.rJCQt16(i10);
            iRJCQt16 = rjljd6i(iRJCQt17, dUI84) == i10 ? iRJCQt17 : iRJCQt17 + 1;
        }
        androidx.compose.ui.text.QLaNltKD qLaNltKD3 = this.eLbhX59K;
        if (qLaNltKD3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            qLaNltKD3 = null;
        }
        if (iRJCQt16 >= qLaNltKD3.uYRSwDm()) {
            return null;
        }
        return eLbhX59K(rjljd6i(iRJCQt16, dUI84), rjljd6i(iRJCQt16, oZ7qYn) + 1);
    }

    public final int rjljd6i(int i10, androidx.compose.ui.text.style.HicDZW hicDZW) {
        androidx.compose.ui.text.QLaNltKD qLaNltKD = this.eLbhX59K;
        androidx.compose.ui.text.QLaNltKD qLaNltKD2 = null;
        if (qLaNltKD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            qLaNltKD = null;
        }
        int iN84TFkA9 = qLaNltKD.n84TFkA9(i10);
        androidx.compose.ui.text.QLaNltKD qLaNltKD3 = this.eLbhX59K;
        if (qLaNltKD3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            qLaNltKD3 = null;
        }
        if (hicDZW != qLaNltKD3.eImdmIyv(iN84TFkA9)) {
            androidx.compose.ui.text.QLaNltKD qLaNltKD4 = this.eLbhX59K;
            if (qLaNltKD4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            } else {
                qLaNltKD2 = qLaNltKD4;
            }
            return qLaNltKD2.n84TFkA9(i10);
        }
        androidx.compose.ui.text.QLaNltKD qLaNltKD5 = this.eLbhX59K;
        if (qLaNltKD5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
            qLaNltKD5 = null;
        }
        return androidx.compose.ui.text.QLaNltKD.mTWLV(qLaNltKD5, i10, false, 2, null) - 1;
    }

    public final void zPJpxWz(String str, androidx.compose.ui.text.QLaNltKD qLaNltKD) {
        osx7Pl0E(str);
        this.eLbhX59K = qLaNltKD;
    }

    public RFQ3AA8() {
    }
}
