package besgcl9a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final String aXYSYCVY = SFMiYa.class.getName();

    public static final synchronized void aXYSYCVY(N1vNRFSd eventsToPersist) {
        if (btgy23u.MY3jR.zDWsfFRp(SFMiYa.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventsToPersist, "eventsToPersist");
            hby71.W7Cnq5.aXYSYCVY();
            AfGFIA afGFIAEszJ2B0a = XbU7b.eszJ2B0a();
            for (MY3jR mY3jR : eventsToPersist.osx7Pl0E()) {
                RNKsLmd rNKsLmdELbhX59K = eventsToPersist.eLbhX59K(mY3jR);
                if (rNKsLmdELbhX59K == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                afGFIAEszJ2B0a.addEvents(mY3jR, rNKsLmdELbhX59K.zDWsfFRp());
            }
            XbU7b.aXYSYCVY(afGFIAEszJ2B0a);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, SFMiYa.class);
        }
    }

    public static final synchronized void eszJ2B0a(MY3jR accessTokenAppIdPair, RNKsLmd appEvents) {
        if (btgy23u.MY3jR.zDWsfFRp(SFMiYa.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            hby71.W7Cnq5.aXYSYCVY();
            AfGFIA afGFIAEszJ2B0a = XbU7b.eszJ2B0a();
            afGFIAEszJ2B0a.addEvents(accessTokenAppIdPair, appEvents.zDWsfFRp());
            XbU7b.aXYSYCVY(afGFIAEszJ2B0a);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, SFMiYa.class);
        }
    }
}
