package androidx.compose.material;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IGmZk {
    public static final IGmZk eszJ2B0a = new IGmZk();
    public static final androidx.compose.animation.core.CuakH3s9 aXYSYCVY = new androidx.compose.animation.core.CuakH3s9(0.0f, 0.0f, null, 7, null);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(125);

    public static /* synthetic */ Q5YIo zDWsfFRp(IGmZk iGmZk, Set set, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 10.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 10.0f;
        }
        return iGmZk.eLbhX59K(set, f10, f11);
    }

    public final float aXYSYCVY() {
        return eLbhX59K;
    }

    public final Q5YIo eLbhX59K(Set set, float f10, float f11) {
        if (set.size() <= 1) {
            return null;
        }
        Set set2 = set;
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) set2);
        Intrinsics.checkNotNull(fMaxOrNull);
        float fFloatValue = fMaxOrNull.floatValue();
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) set2);
        Intrinsics.checkNotNull(fMinOrNull);
        return new Q5YIo(fFloatValue - fMinOrNull.floatValue(), f10, f11);
    }

    public final androidx.compose.animation.core.CuakH3s9 eszJ2B0a() {
        return aXYSYCVY;
    }
}
