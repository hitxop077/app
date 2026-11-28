package androidx.compose.foundation;

import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.ZzUok5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $brush;
        final /* synthetic */ long $rectTopLeft;
        final /* synthetic */ long $size;
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.W7Cnq5 $style;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.ui.graphics.BcXKTU bcXKTU, long j10, long j11, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5) {
            super(1);
            this.$brush = bcXKTU;
            this.$rectTopLeft = j10;
            this.$size = j11;
            this.$style = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
            androidx.compose.ui.graphics.drawscope.XbU7b.iQPti(rfq3aa8, this.$brush, this.$rectTopLeft, this.$size, 0.0f, this.$style, null, 0, 104, null);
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
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            rfq3aa8.rD35B();
        }
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, float f10, long j10, H2DWl h2DWl, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            h2DWl = LuF0Mbnr.eszJ2B0a();
        }
        return osx7Pl0E(jqavh, f10, j10, h2DWl);
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, JQAVH jqavh2, H2DWl h2DWl) {
        return oZ7qYn(jqavh, jqavh2.aXYSYCVY(), jqavh2.eszJ2B0a(), h2DWl);
    }

    public static final androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, H2DWl h2DWl) {
        return jqavh.ivfTYNl(new BorderModifierNodeElement(f10, bcXKTU, h2DWl, null));
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, float f10, long j10, H2DWl h2DWl) {
        return oZ7qYn(jqavh, f10, new BB13E1gA(j10, null), h2DWl);
    }

    public static final androidx.compose.ui.draw.Bv3FS q1ORKN(androidx.compose.ui.draw.W7Cnq5 w7Cnq5, androidx.compose.ui.graphics.BcXKTU bcXKTU, long j10, long j11, boolean z10, float f10) {
        return w7Cnq5.jAM6dcNA(new AAnYcst(bcXKTU, z10 ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : j10, z10 ? w7Cnq5.eszJ2B0a() : j11, z10 ? androidx.compose.ui.graphics.drawscope.JQAVH.eszJ2B0a : new androidx.compose.ui.graphics.drawscope.Lx1jI(f10, 0.0f, 0, 0, null, 30, null)));
    }

    public static final androidx.compose.ui.draw.Bv3FS qLLw0g(androidx.compose.ui.draw.W7Cnq5 w7Cnq5) {
        return w7Cnq5.jAM6dcNA(MY3jR.INSTANCE);
    }

    public static final fu36n3.Lx1jI rjljd6i(float f10, fu36n3.Lx1jI lx1jI) {
        return new fu36n3.Lx1jI(f10, f10, lx1jI.zPJpxWz() - f10, lx1jI.zDWsfFRp() - f10, uTIfLNK0(lx1jI.oZ7qYn(), f10), uTIfLNK0(lx1jI.rjljd6i(), f10), uTIfLNK0(lx1jI.eLbhX59K(), f10), uTIfLNK0(lx1jI.aXYSYCVY(), f10), null);
    }

    public static final long uTIfLNK0(long j10, float f10) {
        return fu36n3.AAnYcst.eszJ2B0a(Math.max(0.0f, fu36n3.MY3jR.zDWsfFRp(j10) - f10), Math.max(0.0f, fu36n3.MY3jR.ivfTYNl(j10) - f10));
    }

    public static final FjpcyPCD zPJpxWz(FjpcyPCD fjpcyPCD, fu36n3.Lx1jI lx1jI, float f10, boolean z10) {
        fjpcyPCD.reset();
        FjpcyPCD.qLLw0g(fjpcyPCD, lx1jI, null, 2, null);
        if (!z10) {
            FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, rjljd6i(f10, lx1jI), null, 2, null);
            fjpcyPCD.oyaOvpOs(fjpcyPCD, fjpcyPCDEszJ2B0a, ZzUok5.eszJ2B0a.eszJ2B0a());
        }
        return fjpcyPCD;
    }
}
