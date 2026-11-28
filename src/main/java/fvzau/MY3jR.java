package fvzau;

import androidx.camera.core.impl.UjGBKKw;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import nuw20tz.IGmZk;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends j0ovot.AAnYcst {
    public static final C1374MY3jR rjljd6i = new C1374MY3jR(null);
    public static final AfGFIA zPJpxWz;
    public final AfGFIA dUI84;
    public final AAnYcst oZ7qYn;

    /* JADX INFO: renamed from: fvzau.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1374MY3jR {
        public /* synthetic */ C1374MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1374MY3jR() {
        }
    }

    static {
        AfGFIA SDR = AfGFIA.zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(SDR, "SDR");
        zPJpxWz = SDR;
    }

    public MY3jR(AfGFIA dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        this.dUI84 = dynamicRange;
        this.oZ7qYn = AAnYcst.DYNAMIC_RANGE;
    }

    @Override // j0ovot.AAnYcst
    public AAnYcst eLbhX59K() {
        return this.oZ7qYn;
    }

    public final AfGFIA osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.dUI84 + ')';
    }

    @Override // j0ovot.AAnYcst
    public boolean zDWsfFRp(UjGBKKw cameraInfoInternal, IGmZk sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        Set setAXYSYCVY = cameraInfoInternal.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(setAXYSYCVY, "getSupportedDynamicRanges(...)");
        BcXKTU.eszJ2B0a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setAXYSYCVY + ", this = " + this);
        if (!setAXYSYCVY.contains(this.dUI84)) {
            return false;
        }
        for (Sk4GIh sk4GIh : sessionConfig.qLLw0g()) {
            Set setETQUrp = sk4GIh.eTQUrp(cameraInfoInternal);
            BcXKTU.eszJ2B0a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setETQUrp + ", this = " + this + ", useCases = " + sk4GIh);
            if (setETQUrp != null && !setETQUrp.contains(this.dUI84)) {
                return false;
            }
        }
        return true;
    }
}
