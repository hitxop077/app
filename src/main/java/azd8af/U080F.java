package azd8af;

import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends GU39Hcg {
    public final W7Cnq5 aXYSYCVY;
    public final boolean dUI84;
    public final coil.decode.XbU7b eLbhX59K;
    public final Drawable eszJ2B0a;
    public final String ivfTYNl;
    public final boolean osx7Pl0E;
    public final MemoryCache.Key zDWsfFRp;

    public U080F(Drawable drawable, W7Cnq5 w7Cnq5, coil.decode.XbU7b xbU7b, MemoryCache.Key key, String str, boolean z10, boolean z11) {
        super(null);
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = xbU7b;
        this.zDWsfFRp = key;
        this.ivfTYNl = str;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
    }

    @Override // azd8af.GU39Hcg
    public W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final coil.decode.XbU7b eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(eszJ2B0a(), u080f.eszJ2B0a()) && Intrinsics.areEqual(aXYSYCVY(), u080f.aXYSYCVY()) && this.eLbhX59K == u080f.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, u080f.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, u080f.ivfTYNl) && this.osx7Pl0E == u080f.osx7Pl0E && this.dUI84 == u080f.dUI84;
    }

    @Override // azd8af.GU39Hcg
    public Drawable eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((eszJ2B0a().hashCode() * 31) + aXYSYCVY().hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        MemoryCache.Key key = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.ivfTYNl;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84);
    }
}
