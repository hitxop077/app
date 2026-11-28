package androidx.compose.animation;

import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final RkdvoZ aXYSYCVY = new IMpOqqn(new ZnYtB8l(null, null, null, null, false, null, 63, null));
    public static final RkdvoZ eLbhX59K = new IMpOqqn(new ZnYtB8l(null, null, null, null, true, null, 47, null));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RkdvoZ eszJ2B0a() {
            return RkdvoZ.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RkdvoZ(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ZnYtB8l aXYSYCVY();

    public final RkdvoZ eLbhX59K(RkdvoZ rkdvoZ) {
        PGzD6265 pGzD6265ELbhX59K = rkdvoZ.aXYSYCVY().eLbhX59K();
        if (pGzD6265ELbhX59K == null) {
            pGzD6265ELbhX59K = aXYSYCVY().eLbhX59K();
        }
        ZTkvew3 zTkvew3Osx7Pl0E = rkdvoZ.aXYSYCVY().osx7Pl0E();
        if (zTkvew3Osx7Pl0E == null) {
            zTkvew3Osx7Pl0E = aXYSYCVY().osx7Pl0E();
        }
        VI3TfJlk vI3TfJlkEszJ2B0a = rkdvoZ.aXYSYCVY().eszJ2B0a();
        if (vI3TfJlkEszJ2B0a == null) {
            vI3TfJlkEszJ2B0a = aXYSYCVY().eszJ2B0a();
        }
        RNKsLmd rNKsLmdIvfTYNl = rkdvoZ.aXYSYCVY().ivfTYNl();
        if (rNKsLmdIvfTYNl == null) {
            rNKsLmdIvfTYNl = aXYSYCVY().ivfTYNl();
        }
        return new IMpOqqn(new ZnYtB8l(pGzD6265ELbhX59K, zTkvew3Osx7Pl0E, vI3TfJlkEszJ2B0a, rNKsLmdIvfTYNl, rkdvoZ.aXYSYCVY().zDWsfFRp() || aXYSYCVY().zDWsfFRp(), MapsKt.plus(aXYSYCVY().aXYSYCVY(), rkdvoZ.aXYSYCVY().aXYSYCVY())));
    }

    public boolean equals(Object obj) {
        return (obj instanceof RkdvoZ) && Intrinsics.areEqual(((RkdvoZ) obj).aXYSYCVY(), aXYSYCVY());
    }

    public int hashCode() {
        return aXYSYCVY().hashCode();
    }

    public String toString() {
        if (Intrinsics.areEqual(this, aXYSYCVY)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.areEqual(this, eLbhX59K)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        ZnYtB8l znYtB8lAXYSYCVY = aXYSYCVY();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ExitTransition: \nFade - ");
        PGzD6265 pGzD6265ELbhX59K = znYtB8lAXYSYCVY.eLbhX59K();
        sb2.append(pGzD6265ELbhX59K != null ? pGzD6265ELbhX59K.toString() : null);
        sb2.append(",\nSlide - ");
        ZTkvew3 zTkvew3Osx7Pl0E = znYtB8lAXYSYCVY.osx7Pl0E();
        sb2.append(zTkvew3Osx7Pl0E != null ? zTkvew3Osx7Pl0E.toString() : null);
        sb2.append(",\nShrink - ");
        VI3TfJlk vI3TfJlkEszJ2B0a = znYtB8lAXYSYCVY.eszJ2B0a();
        sb2.append(vI3TfJlkEszJ2B0a != null ? vI3TfJlkEszJ2B0a.toString() : null);
        sb2.append(",\nScale - ");
        RNKsLmd rNKsLmdIvfTYNl = znYtB8lAXYSYCVY.ivfTYNl();
        sb2.append(rNKsLmdIvfTYNl != null ? rNKsLmdIvfTYNl.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(znYtB8lAXYSYCVY.zDWsfFRp());
        return sb2.toString();
    }

    public RkdvoZ() {
    }
}
