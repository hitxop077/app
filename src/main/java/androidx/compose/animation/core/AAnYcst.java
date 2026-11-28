package androidx.compose.animation.core;

import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final VVpVRy eszJ2B0a = NUIvmoc.eszJ2B0a(Float.POSITIVE_INFINITY);
    public static final SFMiYa aXYSYCVY = NUIvmoc.aXYSYCVY(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final U080F eLbhX59K = NUIvmoc.eLbhX59K(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final VI3TfJlk zDWsfFRp = NUIvmoc.zDWsfFRp(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final VVpVRy ivfTYNl = NUIvmoc.eszJ2B0a(Float.NEGATIVE_INFINITY);
    public static final SFMiYa osx7Pl0E = NUIvmoc.aXYSYCVY(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final U080F dUI84 = NUIvmoc.eLbhX59K(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final VI3TfJlk oZ7qYn = NUIvmoc.zDWsfFRp(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static /* synthetic */ MY3jR aXYSYCVY(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.01f;
        }
        return eszJ2B0a(f10, f11);
    }

    public static final MY3jR eszJ2B0a(float f10, float f11) {
        return new MY3jR(Float.valueOf(f10), FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), Float.valueOf(f11), null, 8, null);
    }
}
