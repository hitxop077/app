package androidx.compose.foundation.layout;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya implements androidx.compose.ui.layout.UvR31Td, KpPYc30 {
    public final androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 aXYSYCVY;
    public final N1vNRFSd.InterfaceC0355N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ int $beforeCrossAxisAlignmentLine;
        final /* synthetic */ int $crossAxisLayoutSize;
        final /* synthetic */ int[] $mainAxisPositions;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9[] $placeables;
        final /* synthetic */ ROakya this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr, ROakya rOakya, int i10, int i11, int[] iArr) {
            super(1);
            this.$placeables = cuakH3s9Arr;
            this.this$0 = rOakya;
            this.$crossAxisLayoutSize = i10;
            this.$beforeCrossAxisAlignmentLine = i11;
            this.$mainAxisPositions = iArr;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr = this.$placeables;
            ROakya rOakya = this.this$0;
            int i10 = this.$crossAxisLayoutSize;
            int i11 = this.$beforeCrossAxisAlignmentLine;
            int[] iArr = this.$mainAxisPositions;
            int length = cuakH3s9Arr.length;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = cuakH3s9Arr[i12];
                Intrinsics.checkNotNull(cuakH3s9);
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, cuakH3s9, iArr[i13], rOakya.rJCQt16(cuakH3s9, D4KLUvX.zDWsfFRp(cuakH3s9), i10, i11), 0.0f, 4, null);
                i12++;
                i13++;
            }
        }
    }

    public ROakya(N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSd, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8) {
        this.eszJ2B0a = interfaceC0355N1vNRFSd;
        this.aXYSYCVY = interfaceC0503RFQ3AA8;
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    public void aXYSYCVY(int i10, int[] iArr, int[] iArr2, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
        this.eszJ2B0a.eLbhX59K(qLaNltKD, i10, iArr, qLaNltKD.getLayoutDirection(), iArr2);
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    public int eLbhX59K(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return cuakH3s9.sxIF4R1();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ROakya)) {
            return false;
        }
        ROakya rOakya = (ROakya) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rOakya.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rOakya.aXYSYCVY);
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    public long eszJ2B0a(int i10, int i11, int i12, int i13, boolean z10) {
        return VaiTyLF.eszJ2B0a(z10, i10, i11, i12, i13);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    public androidx.compose.ui.layout.O0DWnU ivfTYNl(androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr, androidx.compose.ui.layout.QLaNltKD qLaNltKD, int i10, int[] iArr, int i11, int i12, int[] iArr2, int i13, int i14, int i15) {
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i11, i12, null, new MY3jR(cuakH3s9Arr, this, i12, i10, iArr), 4, null);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return BgOcqi.eszJ2B0a.eszJ2B0a(list, i10, nUIvmoc.e0iijGfH(this.eszJ2B0a.eszJ2B0a()));
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return BgOcqi.eszJ2B0a.aXYSYCVY(list, i10, nUIvmoc.e0iijGfH(this.eszJ2B0a.eszJ2B0a()));
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        return FtRxP0tp.eszJ2B0a(this, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.qLLw0g(j10), qLaNltKD.e0iijGfH(this.eszJ2B0a.eszJ2B0a()), qLaNltKD, list, new androidx.compose.ui.layout.CuakH3s9[list.size()], 0, list.size(), (3072 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, (3072 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : 0);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicHeight(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return BgOcqi.eszJ2B0a.eLbhX59K(list, i10, nUIvmoc.e0iijGfH(this.eszJ2B0a.eszJ2B0a()));
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicWidth(androidx.compose.ui.layout.NUIvmoc nUIvmoc, List list, int i10) {
        return BgOcqi.eszJ2B0a.zDWsfFRp(list, i10, nUIvmoc.e0iijGfH(this.eszJ2B0a.eszJ2B0a()));
    }

    @Override // androidx.compose.foundation.layout.KpPYc30
    public int osx7Pl0E(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return cuakH3s9.yeAakhkZ();
    }

    public final int rJCQt16(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, PNhZ1c pNhZ1c, int i10, int i11) {
        JmXmcSi jmXmcSiEszJ2B0a = pNhZ1c != null ? pNhZ1c.eszJ2B0a() : null;
        return jmXmcSiEszJ2B0a != null ? jmXmcSiEszJ2B0a.eszJ2B0a(i10 - cuakH3s9.sxIF4R1(), fxz8mb.AXWzg4r.Ltr, cuakH3s9, i11) : this.aXYSYCVY.eszJ2B0a(0, i10 - cuakH3s9.sxIF4R1());
    }

    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.eszJ2B0a + ", verticalAlignment=" + this.aXYSYCVY + ')';
    }
}
