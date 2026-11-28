package zjdtht;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements zjdtht.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final float[] aXYSYCVY;
    public final float[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float aXYSYCVY(float f10, float[] fArr, float[] fArr2) {
            float f11;
            float f12;
            float f13;
            float fEszJ2B0a;
            float fAbs = Math.abs(f10);
            float fSignum = Math.signum(f10);
            int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
            if (iBinarySearch >= 0) {
                fEszJ2B0a = fArr2[iBinarySearch];
            } else {
                int i10 = -(iBinarySearch + 1);
                int i11 = i10 - 1;
                float f14 = 0.0f;
                if (i11 >= fArr.length - 1) {
                    float f15 = fArr[fArr.length - 1];
                    float f16 = fArr2[fArr.length - 1];
                    if (f15 == 0.0f) {
                        return 0.0f;
                    }
                    return f10 * (f16 / f15);
                }
                if (i11 == -1) {
                    f11 = fArr[0];
                    f13 = fArr2[0];
                    f12 = 0.0f;
                } else {
                    f14 = fArr[i11];
                    f11 = fArr[i10];
                    f12 = fArr2[i11];
                    f13 = fArr2[i10];
                }
                fEszJ2B0a = LNd998w.eszJ2B0a.eszJ2B0a(f12, f13, f14, f11, fAbs);
            }
            return fSignum * fEszJ2B0a;
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.eszJ2B0a = fArr;
        this.aXYSYCVY = fArr2;
    }

    @Override // zjdtht.MY3jR
    public float aXYSYCVY(float f10) {
        return eLbhX59K.aXYSYCVY(f10, this.eszJ2B0a, this.aXYSYCVY);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Arrays.equals(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Arrays.equals(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
    }

    @Override // zjdtht.MY3jR
    public float eszJ2B0a(float f10) {
        return eLbhX59K.aXYSYCVY(f10, this.aXYSYCVY, this.eszJ2B0a);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.eszJ2B0a) * 31) + Arrays.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb2.append(string);
        sb2.append(", toDpValues=");
        String string2 = Arrays.toString(this.aXYSYCVY);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(this)");
        sb2.append(string2);
        sb2.append('}');
        return sb2.toString();
    }
}
