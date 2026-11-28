package p104db;

import android.content.pm.PackageManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcaGN {
    public final BgOcqi aXYSYCVY;
    public final CWlPQz9u eLbhX59K;
    public final List eszJ2B0a;
    public final PackageManager zDWsfFRp;

    public YcaGN(List packagesDetails, BgOcqi a11yScan, CWlPQz9u analyzer, PackageManager pm2) {
        Intrinsics.checkNotNullParameter(packagesDetails, "packagesDetails");
        Intrinsics.checkNotNullParameter(a11yScan, "a11yScan");
        Intrinsics.checkNotNullParameter(analyzer, "analyzer");
        Intrinsics.checkNotNullParameter(pm2, "pm");
        this.eszJ2B0a = packagesDetails;
        this.aXYSYCVY = a11yScan;
        this.eLbhX59K = analyzer;
        this.zDWsfFRp = pm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YcaGN)) {
            return false;
        }
        YcaGN ycaGN = (YcaGN) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ycaGN.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ycaGN.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, ycaGN.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, ycaGN.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ScanSetup(packagesDetails=" + this.eszJ2B0a + ", a11yScan=" + this.aXYSYCVY + ", analyzer=" + this.eLbhX59K + ", pm=" + this.zDWsfFRp + ")";
    }
}
