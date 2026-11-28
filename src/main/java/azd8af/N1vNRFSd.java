package azd8af;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends GU39Hcg {
    public final W7Cnq5 aXYSYCVY;
    public final Throwable eLbhX59K;
    public final Drawable eszJ2B0a;

    public N1vNRFSd(Drawable drawable, W7Cnq5 w7Cnq5, Throwable th2) {
        super(null);
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = w7Cnq5;
        this.eLbhX59K = th2;
    }

    @Override // azd8af.GU39Hcg
    public W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(eszJ2B0a(), n1vNRFSd.eszJ2B0a()) && Intrinsics.areEqual(aXYSYCVY(), n1vNRFSd.aXYSYCVY()) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K);
    }

    @Override // azd8af.GU39Hcg
    public Drawable eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Drawable drawableEszJ2B0a = eszJ2B0a();
        return ((((drawableEszJ2B0a != null ? drawableEszJ2B0a.hashCode() : 0) * 31) + aXYSYCVY().hashCode()) * 31) + this.eLbhX59K.hashCode();
    }
}
