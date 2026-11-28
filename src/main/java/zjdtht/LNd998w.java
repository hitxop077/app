package zjdtht;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final float aXYSYCVY(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public final float eLbhX59K(float f10, float f11, float f12) {
        if (f10 == f11) {
            return 0.0f;
        }
        return (f12 - f10) / (f11 - f10);
    }

    public final float eszJ2B0a(float f10, float f11, float f12, float f13, float f14) {
        return aXYSYCVY(f10, f11, Math.max(0.0f, Math.min(1.0f, eLbhX59K(f12, f13, f14))));
    }
}
