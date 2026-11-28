package Rh;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CWlPQz9u;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Rh.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.ivfTYNl();
        }
    });
    public static final int zDWsfFRp = 8;

    public static final C6.AAnYcst ivfTYNl() {
        return CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
    }

    public final C6.AAnYcst aXYSYCVY() {
        return (C6.AAnYcst) eLbhX59K.getValue();
    }

    public final void dUI84() {
        C6.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        long jEszJ2B0a = BgOcqi.eszJ2B0a.eszJ2B0a() + (((long) (aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.qLLw0g("PB_TAG_DETAIL_EDU_USED", false, true) : false ? GTMLoader.eszJ2B0a.bYzRfh() : GTMLoader.eszJ2B0a.g6RGH0())) * 60000);
        C6.AAnYcst aAnYcstAXYSYCVY2 = aXYSYCVY();
        if (aAnYcstAXYSYCVY2 != null) {
            aAnYcstAXYSYCVY2.nyeBEo("PB_TAG_DETAIL_EDU_SHOW_TIME", jEszJ2B0a, true);
        }
    }

    public final void eLbhX59K() {
        aXYSYCVY = true;
        dUI84();
    }

    public final boolean osx7Pl0E() {
        if (aXYSYCVY) {
            return false;
        }
        C6.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        long jRtsRj = aAnYcstAXYSYCVY != null ? aAnYcstAXYSYCVY.rtsRj("PB_TAG_DETAIL_EDU_SHOW_TIME", -1L, true) : -1L;
        return jRtsRj == -1 || BgOcqi.eszJ2B0a.eszJ2B0a() >= jRtsRj;
    }

    public final void zDWsfFRp() {
        C6.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        if (aAnYcstAXYSYCVY != null) {
            aAnYcstAXYSYCVY.eImdmIyv("PB_TAG_DETAIL_EDU_USED", true, true);
        }
        dUI84();
    }
}
