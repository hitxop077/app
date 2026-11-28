package Q6;

import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final int aXYSYCVY;
    public final float eLbhX59K;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(byte[] pixels) {
            Intrinsics.checkNotNullParameter(pixels, "pixels");
            int i10 = 0;
            float f10 = 0.0f;
            int i11 = 0;
            for (byte b10 : pixels) {
                int i12 = b10 & UByte.MAX_VALUE;
                f10 += i12;
                if (i12 < 65) {
                    i11++;
                } else {
                    i10++;
                }
            }
            return new N1vNRFSd(i11, i10, (f10 / pixels.length) / 255.0f);
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(int i10, int i11, float f10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = f10;
    }

    public final int aXYSYCVY() {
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
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && Float.compare(this.eLbhX59K, n1vNRFSd.eLbhX59K) == 0;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "PixelMetadata(darkPixels=" + this.eszJ2B0a + ", lightPixels=" + this.aXYSYCVY + ", averageLuminance=" + this.eLbhX59K + ")";
    }
}
