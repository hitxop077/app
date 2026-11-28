package coil3.network;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final String aXYSYCVY;
    public final VVpVRy eLbhX59K;
    public final String eszJ2B0a;
    public final coil3.Bv3FS zDWsfFRp;

    public SFMiYa(String str, String str2, VVpVRy vVpVRy, U080F u080f, coil3.Bv3FS bv3FS) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = vVpVRy;
        this.zDWsfFRp = bv3FS;
    }

    public final VVpVRy aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sFMiYa.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, sFMiYa.eLbhX59K) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.zDWsfFRp, sFMiYa.zDWsfFRp);
    }

    public final U080F eszJ2B0a() {
        return null;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 961) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "NetworkRequest(url=" + this.eszJ2B0a + ", method=" + this.aXYSYCVY + ", headers=" + this.eLbhX59K + ", body=" + ((Object) null) + ", extras=" + this.zDWsfFRp + ')';
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
