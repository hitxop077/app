package com.airbnb.lottie.compose;

import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.node.PGzD6265;
import fxz8mb.NUIvmoc;
import fxz8mb.O5Z56VT6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends androidx.compose.ui.JQAVH.RFQ3AA8 implements PGzD6265 {
    public int cOkM2;
    public int xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            CuakH3s9.MY3jR.uTIfLNK0(layout, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    public XbU7b(int i10, int i11) {
        this.xnFvJEz = i10;
        this.cOkM2 = i11;
    }

    public final void aJzbOa5L(int i10) {
        this.xnFvJEz = i10;
    }

    public final void mbqfW(int i10) {
        this.cOkM2 = i10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD measure, QChIE25g measurable, long j10) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(measure, "$this$measure");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jOsx7Pl0E = fxz8mb.RFQ3AA8.osx7Pl0E(j10, O5Z56VT6.eszJ2B0a(this.xnFvJEz, this.cOkM2));
        if (fxz8mb.AAnYcst.qLLw0g(j10) != Integer.MAX_VALUE || fxz8mb.AAnYcst.q1ORKN(j10) == Integer.MAX_VALUE) {
            jEszJ2B0a = (fxz8mb.AAnYcst.q1ORKN(j10) != Integer.MAX_VALUE || fxz8mb.AAnYcst.qLLw0g(j10) == Integer.MAX_VALUE) ? fxz8mb.RFQ3AA8.eszJ2B0a(NUIvmoc.dUI84(jOsx7Pl0E), NUIvmoc.dUI84(jOsx7Pl0E), NUIvmoc.osx7Pl0E(jOsx7Pl0E), NUIvmoc.osx7Pl0E(jOsx7Pl0E)) : fxz8mb.RFQ3AA8.eszJ2B0a((NUIvmoc.osx7Pl0E(jOsx7Pl0E) * this.xnFvJEz) / this.cOkM2, (NUIvmoc.osx7Pl0E(jOsx7Pl0E) * this.xnFvJEz) / this.cOkM2, NUIvmoc.osx7Pl0E(jOsx7Pl0E), NUIvmoc.osx7Pl0E(jOsx7Pl0E));
        } else {
            jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(NUIvmoc.dUI84(jOsx7Pl0E), NUIvmoc.dUI84(jOsx7Pl0E), (NUIvmoc.dUI84(jOsx7Pl0E) * this.cOkM2) / this.xnFvJEz, (NUIvmoc.dUI84(jOsx7Pl0E) * this.cOkM2) / this.xnFvJEz);
        }
        CuakH3s9 cuakH3s9PIeOLUO0 = measurable.pIeOLUO0(jEszJ2B0a);
        return QLaNltKD.fJF5ikJ(measure, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }
}
