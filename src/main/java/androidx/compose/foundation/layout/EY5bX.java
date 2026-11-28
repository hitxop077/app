package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface EY5bX extends KpPYc30 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $beforeCrossAxisAlignmentLine;
        final /* synthetic */ int $crossAxisLayoutSize;
        final /* synthetic */ int[] $crossAxisOffset;
        final /* synthetic */ int $currentLineIndex;
        final /* synthetic */ int $endIndex;
        final /* synthetic */ int[] $mainAxisPositions;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9[] $placeables;
        final /* synthetic */ int $startIndex;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_with;
        final /* synthetic */ EY5bX this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int[] iArr, int i10, int i11, int i12, androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr, EY5bX eY5bX, int i13, androidx.compose.ui.layout.QLaNltKD qLaNltKD, int i14, int[] iArr2) {
            super(1);
            this.$crossAxisOffset = iArr;
            this.$currentLineIndex = i10;
            this.$startIndex = i11;
            this.$endIndex = i12;
            this.$placeables = cuakH3s9Arr;
            this.this$0 = eY5bX;
            this.$crossAxisLayoutSize = i13;
            this.$this_with = qLaNltKD;
            this.$beforeCrossAxisAlignmentLine = i14;
            this.$mainAxisPositions = iArr2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR2;
            int[] iArr = this.$crossAxisOffset;
            int i10 = iArr != null ? iArr[this.$currentLineIndex] : 0;
            int i11 = this.$startIndex;
            while (i11 < this.$endIndex) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = this.$placeables[i11];
                Intrinsics.checkNotNull(cuakH3s9);
                int iZPJpxWz = this.this$0.zPJpxWz(cuakH3s9, D4KLUvX.zDWsfFRp(cuakH3s9), this.$crossAxisLayoutSize, this.$this_with.getLayoutDirection(), this.$beforeCrossAxisAlignmentLine) + i10;
                if (this.this$0.zDWsfFRp()) {
                    mY3jR2 = mY3jR;
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR2, cuakH3s9, this.$mainAxisPositions[i11 - this.$startIndex], iZPJpxWz, 0.0f, 4, null);
                } else {
                    mY3jR2 = mY3jR;
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR2, cuakH3s9, iZPJpxWz, this.$mainAxisPositions[i11 - this.$startIndex], 0.0f, 4, null);
                }
                i11++;
                mY3jR = mY3jR2;
            }
        }
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    default void aXYSYCVY(int i10, int[] iArr, int[] iArr2, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
        if (zDWsfFRp()) {
            uYRSwDm().eLbhX59K(qLaNltKD, i10, iArr, qLaNltKD.getLayoutDirection(), iArr2);
        } else {
            qLLw0g().aXYSYCVY(qLaNltKD, i10, iArr, iArr2);
        }
    }

    JmXmcSi dUI84();

    @Override // androidx.compose.foundation.layout.KpPYc30
    default int eLbhX59K(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return zDWsfFRp() ? cuakH3s9.hFmLjv() : cuakH3s9.k85yoboL();
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    default long eszJ2B0a(int i10, int i11, int i12, int i13, boolean z10) {
        return zDWsfFRp() ? VaiTyLF.eszJ2B0a(z10, i10, i11, i12, i13) : VI3TfJlk.aXYSYCVY(z10, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    default androidx.compose.ui.layout.O0DWnU ivfTYNl(androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr, androidx.compose.ui.layout.QLaNltKD qLaNltKD, int i10, int[] iArr, int i11, int i12, int[] iArr2, int i13, int i14, int i15) {
        int i16;
        int i17;
        if (zDWsfFRp()) {
            i17 = i11;
            i16 = i12;
        } else {
            i16 = i11;
            i17 = i12;
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i17, i16, null, new MY3jR(iArr2, i13, i14, i15, cuakH3s9Arr, this, i12, qLaNltKD, i10, iArr), 4, null);
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    default int osx7Pl0E(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return zDWsfFRp() ? cuakH3s9.k85yoboL() : cuakH3s9.hFmLjv();
    }

    N1vNRFSd.VVpVRy qLLw0g();

    N1vNRFSd.InterfaceC0355N1vNRFSd uYRSwDm();

    boolean zDWsfFRp();

    default int zPJpxWz(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, PNhZ1c pNhZ1c, int i10, fxz8mb.AXWzg4r aXWzg4r, int i11) {
        JmXmcSi jmXmcSiDUI84;
        if (pNhZ1c == null || (jmXmcSiDUI84 = pNhZ1c.eszJ2B0a()) == null) {
            jmXmcSiDUI84 = dUI84();
        }
        int iELbhX59K = i10 - eLbhX59K(cuakH3s9);
        if (zDWsfFRp()) {
            aXWzg4r = fxz8mb.AXWzg4r.Ltr;
        }
        return jmXmcSiDUI84.eszJ2B0a(iELbhX59K, aXWzg4r, cuakH3s9, i11);
    }
}
