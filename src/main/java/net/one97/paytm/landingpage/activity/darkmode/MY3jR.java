package net.one97.paytm.landingpage.activity.darkmode;

import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: net.one97.paytm.landingpage.activity.darkmode.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1642MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[yc.AAnYcst.MY3jR.values().length];
            try {
                iArr[yc.AAnYcst.MY3jR.DOODLE_HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DOODLE_BOTTOM_HOME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DARK_DOODLE_HOME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yc.AAnYcst.MY3jR.DARK_DOODLE_BOTTOM_HOME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final boolean aXYSYCVY() {
        return Jg4Z0Io9.eszJ2B0a.z3luKc().hasCamera();
    }

    public final boolean eLbhX59K() {
        return GTMLoader.pGHyP().mK94T("is_dark_mode_enabled", false);
    }

    public final String eszJ2B0a() {
        int i10 = C1642MY3jR.eszJ2B0a[Jg4Z0Io9.eszJ2B0a.z3luKc().ordinal()];
        if (i10 == 1) {
            return "light_doodle";
        }
        if (i10 == 2) {
            return "light_doodle_bottom";
        }
        if (i10 != 3) {
            return i10 != 4 ? "" : "dark_doodle_bottom";
        }
        return "dark_doodle";
    }

    public final boolean zDWsfFRp() {
        return eLbhX59K();
    }
}
