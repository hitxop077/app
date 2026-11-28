package androidx.compose.animation.core;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GJpNs6 {
    public static final Map aXYSYCVY;
    public static final fu36n3.HicDZW eszJ2B0a;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        eszJ2B0a = new fu36n3.HicDZW(0.5f, 0.5f, 0.5f, 0.5f);
        Wg91SLQ wg91SLQZPJpxWz = FjjWA4N.zPJpxWz(IntCompanionObject.INSTANCE);
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair = TuplesKt.to(wg91SLQZPJpxWz, fValueOf2);
        Pair pair2 = TuplesKt.to(FjjWA4N.oZ7qYn(fxz8mb.NUIvmoc.aXYSYCVY), fValueOf2);
        Pair pair3 = TuplesKt.to(FjjWA4N.dUI84(fxz8mb.SFMiYa.aXYSYCVY), fValueOf2);
        Pair pair4 = TuplesKt.to(FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), Float.valueOf(0.01f));
        Pair pair5 = TuplesKt.to(FjjWA4N.eLbhX59K(fu36n3.HicDZW.ivfTYNl), fValueOf);
        Pair pair6 = TuplesKt.to(FjjWA4N.zDWsfFRp(fu36n3.VVpVRy.aXYSYCVY), fValueOf);
        Pair pair7 = TuplesKt.to(FjjWA4N.aXYSYCVY(fu36n3.W7Cnq5.aXYSYCVY), fValueOf);
        Wg91SLQ wg91SLQIvfTYNl = FjjWA4N.ivfTYNl(fxz8mb.GU39Hcg.vo5p9AUA);
        Float fValueOf3 = Float.valueOf(0.1f);
        aXYSYCVY = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(wg91SLQIvfTYNl, fValueOf3), TuplesKt.to(FjjWA4N.osx7Pl0E(fxz8mb.JQAVH.aXYSYCVY), fValueOf3));
    }

    public static final int aXYSYCVY(IntCompanionObject intCompanionObject) {
        return 1;
    }

    public static final fu36n3.HicDZW dUI84(fu36n3.HicDZW.MY3jR mY3jR) {
        return eszJ2B0a;
    }

    public static final long eLbhX59K(fu36n3.W7Cnq5.MY3jR mY3jR) {
        return fu36n3.GU39Hcg.eszJ2B0a(0.5f, 0.5f);
    }

    public static final float eszJ2B0a(fxz8mb.GU39Hcg.MY3jR mY3jR) {
        return fxz8mb.GU39Hcg.qLLw0g(0.1f);
    }

    public static final long ivfTYNl(fxz8mb.SFMiYa.MY3jR mY3jR) {
        return fxz8mb.U080F.eszJ2B0a(1, 1);
    }

    public static final Map oZ7qYn() {
        return aXYSYCVY;
    }

    public static final long osx7Pl0E(fxz8mb.NUIvmoc.MY3jR mY3jR) {
        return fxz8mb.O5Z56VT6.eszJ2B0a(1, 1);
    }

    public static final long zDWsfFRp(fu36n3.VVpVRy.MY3jR mY3jR) {
        return fu36n3.SFMiYa.eszJ2B0a(0.5f, 0.5f);
    }
}
