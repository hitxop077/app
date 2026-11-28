package coil.fetch;

import coil.decode.VI3TfJlk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends GU39Hcg {
    public final String aXYSYCVY;
    public final coil.decode.XbU7b eLbhX59K;
    public final VI3TfJlk eszJ2B0a;

    public VVpVRy(VI3TfJlk vI3TfJlk, String str, coil.decode.XbU7b xbU7b) {
        super(null);
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = str;
        this.eLbhX59K = xbU7b;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final VI3TfJlk eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY) && this.eLbhX59K == vVpVRy.eLbhX59K;
    }

    public final coil.decode.XbU7b eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.eLbhX59K.hashCode();
    }
}
