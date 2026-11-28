package androidx.compose.ui.text.font;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l {
    public final ZKBAd aXYSYCVY;
    public final int eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final Object ivfTYNl;
    public final int zDWsfFRp;

    public /* synthetic */ ZnYtB8l(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(vI3TfJlk, zKBAd, i10, i11, obj);
    }

    public static /* synthetic */ ZnYtB8l aXYSYCVY(ZnYtB8l znYtB8l, VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            vI3TfJlk = znYtB8l.eszJ2B0a;
        }
        if ((i12 & 2) != 0) {
            zKBAd = znYtB8l.aXYSYCVY;
        }
        if ((i12 & 4) != 0) {
            i10 = znYtB8l.eLbhX59K;
        }
        if ((i12 & 8) != 0) {
            i11 = znYtB8l.zDWsfFRp;
        }
        if ((i12 & 16) != 0) {
            obj = znYtB8l.ivfTYNl;
        }
        Object obj3 = obj;
        int i13 = i10;
        return znYtB8l.eszJ2B0a(vI3TfJlk, zKBAd, i13, i11, obj3);
    }

    public final VI3TfJlk eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY) && IMpOqqn.osx7Pl0E(this.eLbhX59K, znYtB8l.eLbhX59K) && PGzD6265.oZ7qYn(this.zDWsfFRp, znYtB8l.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, znYtB8l.ivfTYNl);
    }

    public final ZnYtB8l eszJ2B0a(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11, Object obj) {
        return new ZnYtB8l(vI3TfJlk, zKBAd, i10, i11, obj, null);
    }

    public int hashCode() {
        VI3TfJlk vI3TfJlk = this.eszJ2B0a;
        int iHashCode = (((((((vI3TfJlk == null ? 0 : vI3TfJlk.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + IMpOqqn.dUI84(this.eLbhX59K)) * 31) + PGzD6265.rjljd6i(this.zDWsfFRp)) * 31;
        Object obj = this.ivfTYNl;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final ZKBAd osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.eszJ2B0a + ", fontWeight=" + this.aXYSYCVY + ", fontStyle=" + ((Object) IMpOqqn.oZ7qYn(this.eLbhX59K)) + ", fontSynthesis=" + ((Object) PGzD6265.q1ORKN(this.zDWsfFRp)) + ", resourceLoaderCacheKey=" + this.ivfTYNl + ')';
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public ZnYtB8l(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11, Object obj) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = zKBAd;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = obj;
    }
}
