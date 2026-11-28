package androidx.compose.ui.platform;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends androidx.compose.ui.platform.MY3jR {
    public static LNd998w oZ7qYn;
    public androidx.compose.ui.text.QLaNltKD eLbhX59K;
    public Rect ivfTYNl;
    public androidx.compose.ui.semantics.SFMiYa zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;
    public static final androidx.compose.ui.text.style.HicDZW rjljd6i = androidx.compose.ui.text.style.HicDZW.Rtl;
    public static final androidx.compose.ui.text.style.HicDZW zPJpxWz = androidx.compose.ui.text.style.HicDZW.Ltr;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a() {
            if (LNd998w.oZ7qYn == null) {
                LNd998w.oZ7qYn = new LNd998w(null);
            }
            LNd998w lNd998w = LNd998w.oZ7qYn;
            Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
            return lNd998w;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int rjljd6i(int i10, androidx.compose.ui.text.style.HicDZW hicDZW) {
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

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] aXYSYCVY(int i10) {
        int iJAM6dcNA;
        androidx.compose.ui.text.QLaNltKD qLaNltKD = null;
        if (zDWsfFRp().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.SFMiYa sFMiYa = this.zDWsfFRp;
            if (sFMiYa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("node");
                sFMiYa = null;
            }
            int iRound = Math.round(sFMiYa.rjljd6i().oZ7qYn());
            int iCoerceAtMost = RangesKt.coerceAtMost(zDWsfFRp().length(), i10);
            androidx.compose.ui.text.QLaNltKD qLaNltKD2 = this.eLbhX59K;
            if (qLaNltKD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD2 = null;
            }
            int iRJCQt16 = qLaNltKD2.rJCQt16(iCoerceAtMost);
            androidx.compose.ui.text.QLaNltKD qLaNltKD3 = this.eLbhX59K;
            if (qLaNltKD3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD3 = null;
            }
            float fBsO5Vo = qLaNltKD3.bsO5Vo(iRJCQt16) - iRound;
            if (fBsO5Vo > 0.0f) {
                androidx.compose.ui.text.QLaNltKD qLaNltKD4 = this.eLbhX59K;
                if (qLaNltKD4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    qLaNltKD = qLaNltKD4;
                }
                iJAM6dcNA = qLaNltKD.jAM6dcNA(fBsO5Vo);
            } else {
                iJAM6dcNA = 0;
            }
            if (iCoerceAtMost == zDWsfFRp().length() && iJAM6dcNA < iRJCQt16) {
                iJAM6dcNA++;
            }
            return eLbhX59K(rjljd6i(iJAM6dcNA, rjljd6i), iCoerceAtMost);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] eszJ2B0a(int i10) {
        int iUYRSwDm;
        androidx.compose.ui.text.QLaNltKD qLaNltKD = null;
        if (zDWsfFRp().length() <= 0 || i10 >= zDWsfFRp().length()) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.SFMiYa sFMiYa = this.zDWsfFRp;
            if (sFMiYa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("node");
                sFMiYa = null;
            }
            int iRound = Math.round(sFMiYa.rjljd6i().oZ7qYn());
            int iCoerceAtLeast = RangesKt.coerceAtLeast(0, i10);
            androidx.compose.ui.text.QLaNltKD qLaNltKD2 = this.eLbhX59K;
            if (qLaNltKD2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD2 = null;
            }
            int iRJCQt16 = qLaNltKD2.rJCQt16(iCoerceAtLeast);
            androidx.compose.ui.text.QLaNltKD qLaNltKD3 = this.eLbhX59K;
            if (qLaNltKD3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD3 = null;
            }
            float fBsO5Vo = qLaNltKD3.bsO5Vo(iRJCQt16) + iRound;
            androidx.compose.ui.text.QLaNltKD qLaNltKD4 = this.eLbhX59K;
            if (qLaNltKD4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD4 = null;
            }
            androidx.compose.ui.text.QLaNltKD qLaNltKD5 = this.eLbhX59K;
            if (qLaNltKD5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                qLaNltKD5 = null;
            }
            if (fBsO5Vo < qLaNltKD4.bsO5Vo(qLaNltKD5.uYRSwDm() - 1)) {
                androidx.compose.ui.text.QLaNltKD qLaNltKD6 = this.eLbhX59K;
                if (qLaNltKD6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    qLaNltKD = qLaNltKD6;
                }
                iUYRSwDm = qLaNltKD.jAM6dcNA(fBsO5Vo);
            } else {
                androidx.compose.ui.text.QLaNltKD qLaNltKD7 = this.eLbhX59K;
                if (qLaNltKD7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    qLaNltKD = qLaNltKD7;
                }
                iUYRSwDm = qLaNltKD.uYRSwDm();
            }
            return eLbhX59K(iCoerceAtLeast, rjljd6i(iUYRSwDm - 1, zPJpxWz) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void zPJpxWz(String str, androidx.compose.ui.text.QLaNltKD qLaNltKD, androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        osx7Pl0E(str);
        this.eLbhX59K = qLaNltKD;
        this.zDWsfFRp = sFMiYa;
    }

    public LNd998w() {
        this.ivfTYNl = new Rect();
    }
}
