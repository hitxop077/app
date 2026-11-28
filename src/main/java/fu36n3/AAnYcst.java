package fu36n3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static /* synthetic */ long aXYSYCVY(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        return eszJ2B0a(f10, f11);
    }

    public static final long eszJ2B0a(float f10, float f11) {
        return MY3jR.aXYSYCVY((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }
}
