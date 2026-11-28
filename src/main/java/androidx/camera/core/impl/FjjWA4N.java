package androidx.camera.core.impl;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FjjWA4N {
    public static final FjjWA4N eszJ2B0a = new FjjWA4N();

    /* JADX WARN: Code duplicated, block: B:14:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    public static final boolean eLbhX59K(nuw20tz.AfGFIA dynamicRangeToTest, Set fullySpecifiedDynamicRanges) {
        Intrinsics.checkNotNullParameter(dynamicRangeToTest, "dynamicRangeToTest");
        Intrinsics.checkNotNullParameter(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.ivfTYNl()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        for (Object obj : fullySpecifiedDynamicRanges) {
            if (eszJ2B0a.zDWsfFRp(dynamicRangeToTest, (nuw20tz.AfGFIA) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean aXYSYCVY(nuw20tz.AfGFIA afGFIA, nuw20tz.AfGFIA afGFIA2) {
        wodoxfe.HicDZW.zPJpxWz(afGFIA2.ivfTYNl(), "Fully specified range is not actually fully specified.");
        int iAXYSYCVY = afGFIA.aXYSYCVY();
        if (iAXYSYCVY == 0) {
            return true;
        }
        int iAXYSYCVY2 = afGFIA2.aXYSYCVY();
        return (iAXYSYCVY == 2 && iAXYSYCVY2 != 1) || iAXYSYCVY == iAXYSYCVY2;
    }

    public final boolean eszJ2B0a(nuw20tz.AfGFIA afGFIA, nuw20tz.AfGFIA afGFIA2) {
        wodoxfe.HicDZW.zPJpxWz(afGFIA2.ivfTYNl(), "Fully specified range is not actually fully specified.");
        return afGFIA.eszJ2B0a() == 0 || afGFIA.eszJ2B0a() == afGFIA2.eszJ2B0a();
    }

    public final boolean zDWsfFRp(nuw20tz.AfGFIA afGFIA, nuw20tz.AfGFIA afGFIA2) {
        return eszJ2B0a(afGFIA, afGFIA2) && aXYSYCVY(afGFIA, afGFIA2);
    }
}
