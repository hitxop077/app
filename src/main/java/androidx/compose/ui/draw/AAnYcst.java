package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.RVhqXS;
import androidx.compose.ui.graphics.Rdh1Vb;
import androidx.compose.ui.graphics.WEiZIW;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ boolean $clip;
        final /* synthetic */ H2DWl $edgeTreatment;
        final /* synthetic */ float $radiusX;
        final /* synthetic */ float $radiusY;
        final /* synthetic */ int $tileMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, float f11, int i10, H2DWl h2DWl, boolean z10) {
            super(1);
            this.$radiusX = f10;
            this.$radiusY = f11;
            this.$tileMode = i10;
            this.$edgeTreatment = h2DWl;
            this.$clip = z10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JmDWKvbs) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JmDWKvbs jmDWKvbs) {
            float fWsnPLH = jmDWKvbs.wsnPLH(this.$radiusX);
            float fWsnPLH2 = jmDWKvbs.wsnPLH(this.$radiusY);
            jmDWKvbs.qLLw0g((fWsnPLH <= 0.0f || fWsnPLH2 <= 0.0f) ? null : Rdh1Vb.eszJ2B0a(fWsnPLH, fWsnPLH2, this.$tileMode));
            H2DWl h2DWlEszJ2B0a = this.$edgeTreatment;
            if (h2DWlEszJ2B0a == null) {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            }
            jmDWKvbs.nZaGFW(h2DWlEszJ2B0a);
            jmDWKvbs.rJCQt16(this.$clip);
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, H2DWl h2DWl) {
        return eszJ2B0a(jqavh, f10, f10, h2DWl);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, float f10, RFQ3AA8 rfq3aa8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            rfq3aa8 = RFQ3AA8.eLbhX59K(RFQ3AA8.aXYSYCVY.eszJ2B0a());
        }
        return aXYSYCVY(jqavh, f10, rfq3aa8.oZ7qYn());
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, float f11, H2DWl h2DWl) {
        int iAXYSYCVY;
        boolean z10;
        if (h2DWl != null) {
            iAXYSYCVY = RVhqXS.eszJ2B0a.eszJ2B0a();
            z10 = true;
        } else {
            iAXYSYCVY = RVhqXS.eszJ2B0a.aXYSYCVY();
            z10 = false;
        }
        float f12 = 0;
        return ((fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g(f12)) <= 0 || fxz8mb.GU39Hcg.zPJpxWz(f11, fxz8mb.GU39Hcg.qLLw0g(f12)) <= 0) && !z10) ? jqavh : WEiZIW.eszJ2B0a(jqavh, new MY3jR(f10, f11, iAXYSYCVY, h2DWl, z10));
    }
}
