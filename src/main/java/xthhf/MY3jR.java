package xthhf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static float aXYSYCVY(float f10, float f11, float f12, float f13, float f14, float f15) {
        return ivfTYNl(eszJ2B0a(f10, f11, f12, f13), eszJ2B0a(f10, f11, f14, f13), eszJ2B0a(f10, f11, f14, f15), eszJ2B0a(f10, f11, f12, f15));
    }

    public static boolean eLbhX59K(float f10, float f11, float f12) {
        return f10 + f12 >= f11;
    }

    public static float eszJ2B0a(float f10, float f11, float f12, float f13) {
        return (float) Math.hypot(f12 - f10, f13 - f11);
    }

    public static float ivfTYNl(float f10, float f11, float f12, float f13) {
        if (f10 > f11 && f10 > f12 && f10 > f13) {
            return f10;
        }
        if (f11 <= f12 || f11 <= f13) {
            return f12 > f13 ? f12 : f13;
        }
        return f11;
    }

    public static float zDWsfFRp(float f10, float f11, float f12) {
        return ((1.0f - f12) * f10) + (f12 * f11);
    }
}
