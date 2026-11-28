package androidx.compose.animation;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final float[] aXYSYCVY;
    public static final float[] eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int zDWsfFRp;

    /* JADX INFO: renamed from: androidx.compose.animation.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0311MY3jR {
        public final float aXYSYCVY;
        public final float eszJ2B0a;

        public C0311MY3jR(float f10, float f11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
        }

        public final float aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0311MY3jR)) {
                return false;
            }
            C0311MY3jR c0311MY3jR = (C0311MY3jR) obj;
            return Float.compare(this.eszJ2B0a, c0311MY3jR.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, c0311MY3jR.aXYSYCVY) == 0;
        }

        public final float eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "FlingResult(distanceCoefficient=" + this.eszJ2B0a + ", velocityCoefficient=" + this.aXYSYCVY + ')';
        }
    }

    static {
        float[] fArr = new float[101];
        aXYSYCVY = fArr;
        float[] fArr2 = new float[101];
        eLbhX59K = fArr2;
        ZQB7k.aXYSYCVY(fArr, fArr2, 100);
        zDWsfFRp = 8;
    }

    public final C0311MY3jR aXYSYCVY(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * fCoerceIn);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = aXYSYCVY;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float f18 = ((fCoerceIn - f14) * f17) + f16;
            f11 = f17;
            f12 = f18;
        }
        return new C0311MY3jR(f12, f11);
    }

    public final double eszJ2B0a(float f10, float f11) {
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) f11));
    }
}
