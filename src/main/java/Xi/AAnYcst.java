package Xi;

import java.util.HashMap;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final int eLbhX59K = 8;

    public final boolean aXYSYCVY() {
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        return phoenixAppUtilityProvider != null ? phoenixAppUtilityProvider.isUltraEnabled() : eLbhX59K();
    }

    public final boolean dUI84() {
        return PhoenixConfigUtils.eszJ2B0a.jAM6dcNA();
    }

    public final boolean eLbhX59K() {
        return PhoenixConfigUtils.eszJ2B0a.ivfTYNl();
    }

    public final MY3jR eszJ2B0a() {
        if (qLLw0g()) {
            return MY3jR.STAGING;
        }
        if (aXYSYCVY) {
            return MY3jR.DEBUG;
        }
        return PhoenixManager.INSTANCE.isUatEnvironment$phoenix_release() ? MY3jR.UAT_ENVIRONMENT : MY3jR.RELEASE;
    }

    public final HashMap ivfTYNl() {
        return PhoenixConfigUtils.eszJ2B0a.oZ7qYn();
    }

    public final boolean oZ7qYn() {
        return PhoenixConfigUtils.eszJ2B0a.q1ORKN();
    }

    public final boolean osx7Pl0E() {
        return PhoenixConfigUtils.eszJ2B0a.rJCQt16();
    }

    public final void q1ORKN(boolean z10) {
        aXYSYCVY = z10;
    }

    public final boolean qLLw0g() {
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider == null || phoenixAppUtilityProvider.isStagingApp()) {
            return !PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.BACKEND_CONFIG_STATUS);
        }
        return false;
    }

    public final boolean rjljd6i() {
        return PhoenixConfigUtils.eszJ2B0a.qLLw0g();
    }

    public final boolean zDWsfFRp() {
        return PhoenixConfigUtils.eszJ2B0a.zDWsfFRp();
    }

    public final boolean zPJpxWz() {
        return aXYSYCVY;
    }
}
