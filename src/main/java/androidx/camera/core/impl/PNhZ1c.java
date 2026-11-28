package androidx.camera.core.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PNhZ1c {
    public static final Set eLbhX59K;
    public static final Set zDWsfFRp;
    public static final Set eszJ2B0a = Collections.unmodifiableSet(EnumSet.of(H8UuVVi.PASSIVE_FOCUSED, H8UuVVi.PASSIVE_NOT_FOCUSED, H8UuVVi.LOCKED_FOCUSED, H8UuVVi.LOCKED_NOT_FOCUSED));
    public static final Set aXYSYCVY = Collections.unmodifiableSet(EnumSet.of(RkdvoZ.CONVERGED, RkdvoZ.UNKNOWN));

    static {
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.CONVERGED;
        Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.FLASH_REQUIRED;
        Jg4Z0Io9 jg4Z0Io11 = Jg4Z0Io9.UNKNOWN;
        Set setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(jg4Z0Io9, jg4Z0Io10, jg4Z0Io11));
        eLbhX59K = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(jg4Z0Io10);
        enumSetCopyOf.remove(jg4Z0Io11);
        zDWsfFRp = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean eszJ2B0a(PGzD6265 pGzD6265, boolean z10) {
        boolean z11 = pGzD6265.dUI84() == XR9Xco.OFF || eszJ2B0a.contains(pGzD6265.ivfTYNl());
        boolean z12 = pGzD6265.qLLw0g() == JmXmcSi.OFF;
        boolean z13 = !z10 ? !(z12 || eLbhX59K.contains(pGzD6265.oZ7qYn())) : !(z12 || zDWsfFRp.contains(pGzD6265.oZ7qYn()));
        boolean z14 = pGzD6265.rjljd6i() == LksRT6.OFF || aXYSYCVY.contains(pGzD6265.osx7Pl0E());
        nuw20tz.BcXKTU.eszJ2B0a("ConvergenceUtils", "checkCaptureResult, AE=" + pGzD6265.oZ7qYn() + " AF =" + pGzD6265.ivfTYNl() + " AWB=" + pGzD6265.osx7Pl0E());
        return z11 && z13 && z14;
    }
}
