package j05nfv3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static float aXYSYCVY(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int eLbhX59K(float f10, int i10, int i11) {
        if (i10 == i11 || f10 <= 0.0f) {
            return i10;
        }
        if (f10 >= 1.0f) {
            return i11;
        }
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fEszJ2B0a = eszJ2B0a(((i10 >> 16) & 255) / 255.0f);
        float fEszJ2B0a2 = eszJ2B0a(((i10 >> 8) & 255) / 255.0f);
        float fEszJ2B0a3 = eszJ2B0a((i10 & 255) / 255.0f);
        float fEszJ2B0a4 = eszJ2B0a(((i11 >> 16) & 255) / 255.0f);
        float f12 = f11 + (((((i11 >> 24) & 255) / 255.0f) - f11) * f10);
        float fEszJ2B0a5 = fEszJ2B0a2 + ((eszJ2B0a(((i11 >> 8) & 255) / 255.0f) - fEszJ2B0a2) * f10);
        float fEszJ2B0a6 = fEszJ2B0a3 + (f10 * (eszJ2B0a((i11 & 255) / 255.0f) - fEszJ2B0a3));
        return (Math.round(aXYSYCVY(fEszJ2B0a + ((fEszJ2B0a4 - fEszJ2B0a) * f10)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(aXYSYCVY(fEszJ2B0a5) * 255.0f) << 8) | Math.round(aXYSYCVY(fEszJ2B0a6) * 255.0f);
    }

    public static float eszJ2B0a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }
}
