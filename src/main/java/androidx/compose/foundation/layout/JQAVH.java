package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements androidx.compose.ui.layout.UvR31Td {
    public final boolean aXYSYCVY;
    public final androidx.compose.ui.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ int $boxHeight;
        final /* synthetic */ int $boxWidth;
        final /* synthetic */ androidx.compose.ui.layout.QChIE25g $measurable;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ JQAVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.QChIE25g qChIE25g, androidx.compose.ui.layout.QLaNltKD qLaNltKD, int i10, int i11, JQAVH jqavh) {
            super(1);
            this.$placeable = cuakH3s9;
            this.$measurable = qChIE25g;
            this.$this_measure = qLaNltKD;
            this.$boxWidth = i10;
            this.$boxHeight = i11;
            this.this$0 = jqavh;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            HicDZW.rjljd6i(mY3jR, this.$placeable, this.$measurable, this.$this_measure.getLayoutDirection(), this.$boxWidth, this.$boxHeight, this.this$0.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Ref.IntRef $boxHeight;
        final /* synthetic */ Ref.IntRef $boxWidth;
        final /* synthetic */ List<androidx.compose.ui.layout.QChIE25g> $measurables;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9[] $placeables;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ JQAVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr, List<? extends androidx.compose.ui.layout.QChIE25g> list, androidx.compose.ui.layout.QLaNltKD qLaNltKD, Ref.IntRef intRef, Ref.IntRef intRef2, JQAVH jqavh) {
            super(1);
            this.$placeables = cuakH3s9Arr;
            this.$measurables = list;
            this.$this_measure = qLaNltKD;
            this.$boxWidth = intRef;
            this.$boxHeight = intRef2;
            this.this$0 = jqavh;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr = this.$placeables;
            List<androidx.compose.ui.layout.QChIE25g> list = this.$measurables;
            androidx.compose.ui.layout.QLaNltKD qLaNltKD = this.$this_measure;
            Ref.IntRef intRef = this.$boxWidth;
            Ref.IntRef intRef2 = this.$boxHeight;
            JQAVH jqavh = this.this$0;
            int length = cuakH3s9Arr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = cuakH3s9Arr[i10];
                Intrinsics.checkNotNull(cuakH3s9, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                HicDZW.rjljd6i(mY3jR, cuakH3s9, list.get(i11), qLaNltKD.getLayoutDirection(), intRef.element, intRef2.element, jqavh.eszJ2B0a);
                i10++;
                i11++;
            }
        }
    }

    public JQAVH(androidx.compose.ui.RFQ3AA8 rfq3aa8, boolean z10) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && this.aXYSYCVY == jqavh.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD qLaNltKD, List list, long j10) {
        long j11;
        int iUYRSwDm;
        int iUTIfLNK0;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0;
        if (list.isEmpty()) {
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, MY3jR.INSTANCE, 4, null);
        }
        if (this.aXYSYCVY) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = fxz8mb.AAnYcst.zDWsfFRp(j11, 0, 0, 0, 0, 10, null);
        }
        if (list.size() == 1) {
            androidx.compose.ui.layout.QChIE25g qChIE25g = (androidx.compose.ui.layout.QChIE25g) list.get(0);
            if (HicDZW.dUI84(qChIE25g)) {
                iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j11);
                iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j11);
                cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(fxz8mb.AAnYcst.uYRSwDm(j11), fxz8mb.AAnYcst.uTIfLNK0(j11)));
            } else {
                cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
                iUYRSwDm = Math.max(fxz8mb.AAnYcst.uYRSwDm(j11), cuakH3s9PIeOLUO0.yeAakhkZ());
                iUTIfLNK0 = Math.max(fxz8mb.AAnYcst.uTIfLNK0(j11), cuakH3s9PIeOLUO0.sxIF4R1());
            }
            int i10 = iUYRSwDm;
            int i11 = iUTIfLNK0;
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, i10, i11, null, new AAnYcst(cuakH3s9PIeOLUO0, qChIE25g, qLaNltKD, i10, i11, this), 4, null);
        }
        androidx.compose.ui.layout.CuakH3s9[] cuakH3s9Arr = new androidx.compose.ui.layout.CuakH3s9[list.size()];
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = fxz8mb.AAnYcst.uYRSwDm(j11);
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = fxz8mb.AAnYcst.uTIfLNK0(j11);
        int size = list.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.QChIE25g qChIE25g2 = (androidx.compose.ui.layout.QChIE25g) list.get(i12);
            if (HicDZW.dUI84(qChIE25g2)) {
                z10 = true;
            } else {
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO1 = qChIE25g2.pIeOLUO0(j10);
                cuakH3s9Arr[i12] = cuakH3s9PIeOLUO1;
                intRef.element = Math.max(intRef.element, cuakH3s9PIeOLUO1.yeAakhkZ());
                intRef2.element = Math.max(intRef2.element, cuakH3s9PIeOLUO1.sxIF4R1());
            }
        }
        if (z10) {
            int i13 = intRef.element;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = intRef2.element;
            long jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list.size();
            for (int i16 = 0; i16 < size2; i16++) {
                androidx.compose.ui.layout.QChIE25g qChIE25g3 = (androidx.compose.ui.layout.QChIE25g) list.get(i16);
                if (HicDZW.dUI84(qChIE25g3)) {
                    cuakH3s9Arr[i16] = qChIE25g3.pIeOLUO0(jEszJ2B0a);
                }
            }
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, intRef.element, intRef2.element, null, new RFQ3AA8(cuakH3s9Arr, list, qLaNltKD, intRef, intRef2, this), 4, null);
    }

    public String toString() {
        return "BoxMeasurePolicy(alignment=" + this.eszJ2B0a + ", propagateMinConstraints=" + this.aXYSYCVY + ')';
    }
}
