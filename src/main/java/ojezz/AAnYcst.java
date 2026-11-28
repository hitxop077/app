package ojezz;

import androidx.compose.animation.core.ROakya;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements RFQ3AA8 {
    public String aXYSYCVY;
    public final androidx.compose.ui.tooling.animation.RFQ3AA8 eszJ2B0a;

    public AAnYcst(androidx.compose.ui.tooling.animation.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = ((Boolean) aXYSYCVY().eszJ2B0a().oZ7qYn()).booleanValue() ? yadzbrf.MY3jR.aXYSYCVY.aXYSYCVY() : yadzbrf.MY3jR.aXYSYCVY.eszJ2B0a();
    }

    public androidx.compose.ui.tooling.animation.RFQ3AA8 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public String eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // ojezz.RFQ3AA8
    public long eszJ2B0a() {
        ROakya rOakyaAXYSYCVY = aXYSYCVY().aXYSYCVY();
        if (rOakyaAXYSYCVY != null) {
            return XbU7b.aXYSYCVY(rOakyaAXYSYCVY.rJCQt16());
        }
        return 0L;
    }

    public final Pair ivfTYNl(String str) {
        Boolean bool;
        Boolean bool2;
        if (yadzbrf.MY3jR.osx7Pl0E(str, yadzbrf.MY3jR.aXYSYCVY.eszJ2B0a())) {
            bool = Boolean.FALSE;
            bool2 = Boolean.TRUE;
        } else {
            bool = Boolean.TRUE;
            bool2 = Boolean.FALSE;
        }
        return TuplesKt.to(bool, bool2);
    }

    public void zDWsfFRp(long j10) {
        ROakya rOakyaEszJ2B0a = aXYSYCVY().eszJ2B0a();
        Pair pairIvfTYNl = ivfTYNl(eLbhX59K());
        Boolean bool = (Boolean) pairIvfTYNl.component1();
        bool.booleanValue();
        Boolean bool2 = (Boolean) pairIvfTYNl.component2();
        bool2.booleanValue();
        rOakyaEszJ2B0a.z3luKc(bool, bool2, j10);
    }
}
