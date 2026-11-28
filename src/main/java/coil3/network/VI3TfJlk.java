package coil3.network;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final Gyx10a ivfTYNl;
    public final Object osx7Pl0E;
    public final VVpVRy zDWsfFRp;

    public VI3TfJlk(int i10, long j10, long j11, VVpVRy vVpVRy, Gyx10a gyx10a, Object obj) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = vVpVRy;
        this.ivfTYNl = gyx10a;
        this.osx7Pl0E = obj;
    }

    public static /* synthetic */ VI3TfJlk aXYSYCVY(VI3TfJlk vI3TfJlk, int i10, long j10, long j11, VVpVRy vVpVRy, Gyx10a gyx10a, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = vI3TfJlk.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            j10 = vI3TfJlk.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            j11 = vI3TfJlk.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            vVpVRy = vI3TfJlk.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            gyx10a = vI3TfJlk.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            obj = vI3TfJlk.osx7Pl0E;
        }
        Object obj3 = obj;
        VVpVRy vVpVRy2 = vVpVRy;
        long j12 = j11;
        return vI3TfJlk.eszJ2B0a(i10, j10, j12, vVpVRy2, gyx10a, obj3);
    }

    public final long dUI84() {
        return this.eLbhX59K;
    }

    public final Gyx10a eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return this.eszJ2B0a == vI3TfJlk.eszJ2B0a && this.aXYSYCVY == vI3TfJlk.aXYSYCVY && this.eLbhX59K == vI3TfJlk.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vI3TfJlk.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, vI3TfJlk.osx7Pl0E);
    }

    public final VI3TfJlk eszJ2B0a(int i10, long j10, long j11, VVpVRy vVpVRy, Gyx10a gyx10a, Object obj) {
        return new VI3TfJlk(i10, j10, j11, vVpVRy, gyx10a, obj);
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31;
        Gyx10a gyx10a = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (gyx10a == null ? 0 : gyx10a.hashCode())) * 31;
        Object obj = this.osx7Pl0E;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final VVpVRy ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final long osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "NetworkResponse(code=" + this.eszJ2B0a + ", requestMillis=" + this.aXYSYCVY + ", responseMillis=" + this.eLbhX59K + ", headers=" + this.zDWsfFRp + ", body=" + this.ivfTYNl + ", delegate=" + this.osx7Pl0E + ')';
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ VI3TfJlk(int i10, long j10, long j11, VVpVRy vVpVRy, Gyx10a gyx10a, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? 0L : j10, (i11 & 4) != 0 ? 0L : j11, (i11 & 8) != 0 ? VVpVRy.eLbhX59K : vVpVRy, (i11 & 16) != 0 ? null : gyx10a, (i11 & 32) != 0 ? null : obj);
    }
}
