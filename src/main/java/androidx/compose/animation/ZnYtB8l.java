package androidx.compose.animation;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l {
    public final ZTkvew3 aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final PGzD6265 eszJ2B0a;
    public final boolean ivfTYNl;
    public final Map osx7Pl0E;
    public final RNKsLmd zDWsfFRp;

    public ZnYtB8l(PGzD6265 pGzD6265, ZTkvew3 zTkvew3, VI3TfJlk vI3TfJlk, RNKsLmd rNKsLmd, boolean z10, Map map) {
        this.eszJ2B0a = pGzD6265;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = rNKsLmd;
        this.ivfTYNl = z10;
        this.osx7Pl0E = map;
    }

    public final Map aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final PGzD6265 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, znYtB8l.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, znYtB8l.zDWsfFRp) && this.ivfTYNl == znYtB8l.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, znYtB8l.osx7Pl0E);
    }

    public final VI3TfJlk eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        PGzD6265 pGzD6265 = this.eszJ2B0a;
        int iHashCode = (pGzD6265 == null ? 0 : pGzD6265.hashCode()) * 31;
        ZTkvew3 zTkvew3 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (zTkvew3 == null ? 0 : zTkvew3.hashCode())) * 31;
        VI3TfJlk vI3TfJlk = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (vI3TfJlk == null ? 0 : vI3TfJlk.hashCode())) * 31;
        RNKsLmd rNKsLmd = this.zDWsfFRp;
        return ((((iHashCode3 + (rNKsLmd != null ? rNKsLmd.hashCode() : 0)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode();
    }

    public final RNKsLmd ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final ZTkvew3 osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TransitionData(fade=" + this.eszJ2B0a + ", slide=" + this.aXYSYCVY + ", changeSize=" + this.eLbhX59K + ", scale=" + this.zDWsfFRp + ", hold=" + this.ivfTYNl + ", effectsMap=" + this.osx7Pl0E + ')';
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ ZnYtB8l(PGzD6265 pGzD6265, ZTkvew3 zTkvew3, VI3TfJlk vI3TfJlk, RNKsLmd rNKsLmd, boolean z10, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : pGzD6265, (i10 & 2) != 0 ? null : zTkvew3, (i10 & 4) != 0 ? null : vI3TfJlk, (i10 & 8) != 0 ? null : rNKsLmd, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? MapsKt.emptyMap() : map);
    }
}
