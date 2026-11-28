package Am;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final Rect aXYSYCVY;
    public final String dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final W7Cnq5 ivfTYNl;
    public final Float osx7Pl0E;
    public final Point[] zDWsfFRp;

    public MY3jR(String barcode, Rect rect, boolean z10, Point[] pointArr, W7Cnq5 timestamps, Float f10, String scannerVersion) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        Intrinsics.checkNotNullParameter(scannerVersion, "scannerVersion");
        this.eszJ2B0a = barcode;
        this.aXYSYCVY = rect;
        this.eLbhX59K = z10;
        this.zDWsfFRp = pointArr;
        this.ivfTYNl = timestamps;
        this.osx7Pl0E = f10;
        this.dUI84 = scannerVersion;
    }

    public final Point[] aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual((Object) this.osx7Pl0E, (Object) mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Rect rect = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        Point[] pointArr = this.zDWsfFRp;
        int iHashCode3 = (((iHashCode2 + (pointArr == null ? 0 : Arrays.hashCode(pointArr))) * 31) + this.ivfTYNl.hashCode()) * 31;
        Float f10 = this.osx7Pl0E;
        return ((iHashCode3 + (f10 != null ? f10.hashCode() : 0)) * 31) + this.dUI84.hashCode();
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "BarcodeData(barcode=" + this.eszJ2B0a + ", bounds=" + this.aXYSYCVY + ", isMultiQR=" + this.eLbhX59K + ", cornerPoints=" + Arrays.toString(this.zDWsfFRp) + ", timestamps=" + this.ivfTYNl + ", acceleration=" + this.osx7Pl0E + ", scannerVersion=" + this.dUI84 + ")";
    }

    public final W7Cnq5 zDWsfFRp() {
        return this.ivfTYNl;
    }
}
