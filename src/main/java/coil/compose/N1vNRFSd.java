package coil.compose;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.AliKj1I;
import androidx.compose.ui.layout.CPitRVD;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.Gyx10a;
import androidx.compose.ui.layout.Lx1jI;
import androidx.compose.ui.layout.NUIvmoc;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.HUwff;
import androidx.compose.ui.platform.MCUSO;
import fu36n3.SFMiYa;
import fu36n3.VVpVRy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends HUwff implements AliKj1I, androidx.compose.ui.draw.JQAVH {
    public final Lx1jI dUI84;
    public final androidx.compose.ui.graphics.painter.LNd998w ivfTYNl;
    public final float oZ7qYn;
    public final androidx.compose.ui.RFQ3AA8 osx7Pl0E;
    public final CpUzy rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.RFQ3AA8 $alignment$inlined;
        final /* synthetic */ float $alpha$inlined;
        final /* synthetic */ CpUzy $colorFilter$inlined;
        final /* synthetic */ Lx1jI $contentScale$inlined;
        final /* synthetic */ androidx.compose.ui.graphics.painter.LNd998w $painter$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.graphics.painter.LNd998w lNd998w, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy) {
            super(1);
            this.$painter$inlined = lNd998w;
            this.$alignment$inlined = rfq3aa8;
            this.$contentScale$inlined = lx1jI;
            this.$alpha$inlined = f10;
            this.$colorFilter$inlined = cpUzy;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            Intrinsics.checkNotNullParameter(mcuso, "$this$null");
            throw null;
        }
    }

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

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    public N1vNRFSd(androidx.compose.ui.graphics.painter.LNd998w lNd998w, androidx.compose.ui.RFQ3AA8 rfq3aa8, Lx1jI lx1jI, float f10, CpUzy cpUzy) {
        androidx.compose.ui.graphics.painter.LNd998w lNd998w2;
        androidx.compose.ui.RFQ3AA8 rfq3aa9;
        Lx1jI lx1jI2;
        float f11;
        CpUzy cpUzy2;
        Function1 function1EszJ2B0a;
        if (Ctz0A.aXYSYCVY()) {
            lNd998w2 = lNd998w;
            rfq3aa9 = rfq3aa8;
            lx1jI2 = lx1jI;
            f11 = f10;
            cpUzy2 = cpUzy;
            function1EszJ2B0a = new AAnYcst(lNd998w2, rfq3aa9, lx1jI2, f11, cpUzy2);
        } else {
            lNd998w2 = lNd998w;
            rfq3aa9 = rfq3aa8;
            lx1jI2 = lx1jI;
            f11 = f10;
            cpUzy2 = cpUzy;
            function1EszJ2B0a = Ctz0A.eszJ2B0a();
        }
        super(function1EszJ2B0a);
        this.ivfTYNl = lNd998w2;
        this.osx7Pl0E = rfq3aa9;
        this.dUI84 = lx1jI2;
        this.oZ7qYn = f11;
        this.rjljd6i = cpUzy2;
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public int bsO5Vo(NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        if (this.ivfTYNl.oZ7qYn() == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return gyx10a.ax4dV(i10);
        }
        int iAx4dV = gyx10a.ax4dV(fxz8mb.AAnYcst.qLLw0g(qLLw0g(fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null))));
        return Math.max(MathKt.roundToInt(VVpVRy.rjljd6i(zDWsfFRp(SFMiYa.eszJ2B0a(iAx4dV, i10)))), iAx4dV);
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public int eImdmIyv(NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        if (this.ivfTYNl.oZ7qYn() == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return gyx10a.gOqrBax(i10);
        }
        int iGOqrBax = gyx10a.gOqrBax(fxz8mb.AAnYcst.q1ORKN(qLLw0g(fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null))));
        return Math.max(MathKt.roundToInt(VVpVRy.dUI84(zDWsfFRp(SFMiYa.eszJ2B0a(i10, iGOqrBax)))), iGOqrBax);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, n1vNRFSd.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, n1vNRFSd.dUI84) && Float.compare(this.oZ7qYn, n1vNRFSd.oZ7qYn) == 0 && Intrinsics.areEqual(this.rjljd6i, n1vNRFSd.rjljd6i);
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public int gA0EO(NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        if (this.ivfTYNl.oZ7qYn() == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return gyx10a.oFBLnx7(i10);
        }
        int iOFBLnx7 = gyx10a.oFBLnx7(fxz8mb.AAnYcst.q1ORKN(qLLw0g(fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null))));
        return Math.max(MathKt.roundToInt(VVpVRy.dUI84(zDWsfFRp(SFMiYa.eszJ2B0a(i10, iOFBLnx7)))), iOFBLnx7);
    }

    public int hashCode() {
        int iHashCode = ((((((this.ivfTYNl.hashCode() * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Float.hashCode(this.oZ7qYn)) * 31;
        CpUzy cpUzy = this.rjljd6i;
        return iHashCode + (cpUzy == null ? 0 : cpUzy.hashCode());
    }

    @Override // androidx.compose.ui.draw.JQAVH
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        long jZDWsfFRp = zDWsfFRp(rfq3aa8.eszJ2B0a());
        long jEszJ2B0a = this.osx7Pl0E.eszJ2B0a(JQAVH.ivfTYNl(jZDWsfFRp), JQAVH.ivfTYNl(rfq3aa8.eszJ2B0a()), rfq3aa8.getLayoutDirection());
        float fELbhX59K = fxz8mb.SFMiYa.eLbhX59K(jEszJ2B0a);
        float fZDWsfFRp = fxz8mb.SFMiYa.zDWsfFRp(jEszJ2B0a);
        rfq3aa8.oG3PNj().dUI84().eLbhX59K(fELbhX59K, fZDWsfFRp);
        this.ivfTYNl.dUI84(rfq3aa8, jZDWsfFRp, this.oZ7qYn, this.rjljd6i);
        rfq3aa8.oG3PNj().dUI84().eLbhX59K(-fELbhX59K, -fZDWsfFRp);
        rfq3aa8.rD35B();
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(qLLw0g(j10));
        return QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.layout.AliKj1I
    public int oyaOvpOs(NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        if (this.ivfTYNl.oZ7qYn() == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return gyx10a.zgyCN88q(i10);
        }
        int iZgyCN88q = gyx10a.zgyCN88q(fxz8mb.AAnYcst.qLLw0g(qLLw0g(fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null))));
        return Math.max(MathKt.roundToInt(VVpVRy.rjljd6i(zDWsfFRp(SFMiYa.eszJ2B0a(iZgyCN88q, i10)))), iZgyCN88q);
    }

    public final long qLLw0g(long j10) {
        float fUYRSwDm;
        int iUTIfLNK0;
        float fEszJ2B0a;
        boolean zZPJpxWz = fxz8mb.AAnYcst.zPJpxWz(j10);
        boolean zRjljd6i = fxz8mb.AAnYcst.rjljd6i(j10);
        if (!zZPJpxWz || !zRjljd6i) {
            boolean z10 = fxz8mb.AAnYcst.oZ7qYn(j10) && fxz8mb.AAnYcst.dUI84(j10);
            long jOZ7qYn = this.ivfTYNl.oZ7qYn();
            if (jOZ7qYn != VVpVRy.aXYSYCVY.eszJ2B0a()) {
                if (!z10 || (!zZPJpxWz && !zRjljd6i)) {
                    float fRjljd6i = VVpVRy.rjljd6i(jOZ7qYn);
                    float fDUI84 = VVpVRy.dUI84(jOZ7qYn);
                    fUYRSwDm = (Float.isInfinite(fRjljd6i) || Float.isNaN(fRjljd6i)) ? fxz8mb.AAnYcst.uYRSwDm(j10) : JQAVH.aXYSYCVY(j10, fRjljd6i);
                    if (Float.isInfinite(fDUI84) || Float.isNaN(fDUI84)) {
                        iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
                    } else {
                        fEszJ2B0a = JQAVH.eszJ2B0a(j10, fDUI84);
                    }
                    long jZDWsfFRp = zDWsfFRp(SFMiYa.eszJ2B0a(fUYRSwDm, fEszJ2B0a));
                    return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.RFQ3AA8.rjljd6i(j10, MathKt.roundToInt(VVpVRy.rjljd6i(jZDWsfFRp))), 0, fxz8mb.RFQ3AA8.oZ7qYn(j10, MathKt.roundToInt(VVpVRy.dUI84(jZDWsfFRp))), 0, 10, null);
                }
                fUYRSwDm = fxz8mb.AAnYcst.q1ORKN(j10);
                iUTIfLNK0 = fxz8mb.AAnYcst.qLLw0g(j10);
                fEszJ2B0a = iUTIfLNK0;
                long jZDWsfFRp2 = zDWsfFRp(SFMiYa.eszJ2B0a(fUYRSwDm, fEszJ2B0a));
                return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.RFQ3AA8.rjljd6i(j10, MathKt.roundToInt(VVpVRy.rjljd6i(jZDWsfFRp2))), 0, fxz8mb.RFQ3AA8.oZ7qYn(j10, MathKt.roundToInt(VVpVRy.dUI84(jZDWsfFRp2))), 0, 10, null);
            }
            if (z10) {
                return fxz8mb.AAnYcst.zDWsfFRp(j10, fxz8mb.AAnYcst.q1ORKN(j10), 0, fxz8mb.AAnYcst.qLLw0g(j10), 0, 10, null);
            }
        }
        return j10;
    }

    public String toString() {
        return "ContentPainterModifier(painter=" + this.ivfTYNl + ", alignment=" + this.osx7Pl0E + ", contentScale=" + this.dUI84 + ", alpha=" + this.oZ7qYn + ", colorFilter=" + this.rjljd6i + ')';
    }

    public final long zDWsfFRp(long j10) {
        if (VVpVRy.qLLw0g(j10)) {
            return VVpVRy.aXYSYCVY.aXYSYCVY();
        }
        long jOZ7qYn = this.ivfTYNl.oZ7qYn();
        if (jOZ7qYn == VVpVRy.aXYSYCVY.eszJ2B0a()) {
            return j10;
        }
        float fRjljd6i = VVpVRy.rjljd6i(jOZ7qYn);
        if (Float.isInfinite(fRjljd6i) || Float.isNaN(fRjljd6i)) {
            fRjljd6i = VVpVRy.rjljd6i(j10);
        }
        float fDUI84 = VVpVRy.dUI84(jOZ7qYn);
        if (Float.isInfinite(fDUI84) || Float.isNaN(fDUI84)) {
            fDUI84 = VVpVRy.dUI84(j10);
        }
        long jEszJ2B0a = SFMiYa.eszJ2B0a(fRjljd6i, fDUI84);
        return CPitRVD.aXYSYCVY(jEszJ2B0a, this.dUI84.eszJ2B0a(jEszJ2B0a, j10));
    }
}
