package net.one97.paytm;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Jgaqro {
    public static PEHS84h aXYSYCVY;
    public static final Jgaqro eszJ2B0a = new Jgaqro();

    public final void aXYSYCVY(PEHS84h communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        zDWsfFRp(communicator);
    }

    public final boolean eLbhX59K() {
        return aXYSYCVY != null;
    }

    public final PEHS84h eszJ2B0a() {
        PEHS84h pEHS84h = aXYSYCVY;
        if (pEHS84h != null) {
            return pEHS84h;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseCommunicator");
        return null;
    }

    public final void zDWsfFRp(PEHS84h pEHS84h) {
        Intrinsics.checkNotNullParameter(pEHS84h, "<set-?>");
        aXYSYCVY = pEHS84h;
    }
}
