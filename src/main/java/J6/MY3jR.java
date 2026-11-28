package J6;

import android.graphics.Point;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final C0089MY3jR zDWsfFRp = new C0089MY3jR(null);
    public final int aXYSYCVY;
    public Point[] eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: renamed from: J6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0089MY3jR {
        public /* synthetic */ C0089MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(F0.MY3jR barcode) {
            Intrinsics.checkNotNullParameter(barcode, "barcode");
            String strELbhX59K = barcode.eLbhX59K();
            if (strELbhX59K == null) {
                return null;
            }
            return new MY3jR(strELbhX59K, barcode.aXYSYCVY(), barcode.eszJ2B0a());
        }

        public C0089MY3jR() {
        }
    }

    public MY3jR(String value, int i10, Point[] pointArr) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.eszJ2B0a = value;
        this.aXYSYCVY = i10;
        this.eLbhX59K = pointArr;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final Point[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31;
        Point[] pointArr = this.eLbhX59K;
        return iHashCode + (pointArr == null ? 0 : Arrays.hashCode(pointArr));
    }

    public String toString() {
        return "Barcode(value=" + this.eszJ2B0a + ", format=" + this.aXYSYCVY + ", cornerPoints=" + Arrays.toString(this.eLbhX59K) + ")";
    }
}
