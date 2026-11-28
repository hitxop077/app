package j0ovot;

import androidx.camera.core.impl.UjGBKKw;
import fvzau.LNd998w;
import fvzau.N1vNRFSd;
import fvzau.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.AfGFIA;
import nuw20tz.IGmZk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final AAnYcst eLbhX59K;
    public static final AAnYcst ivfTYNl;
    public static final AAnYcst osx7Pl0E;
    public static final AAnYcst zDWsfFRp;
    public final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: j0ovot.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(AAnYcst.aXYSYCVY(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: j0ovot.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1466AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fvzau.AAnYcst.values().length];
            try {
                iArr[fvzau.AAnYcst.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fvzau.AAnYcst.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[fvzau.AAnYcst.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[fvzau.AAnYcst.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        AfGFIA HLG_10_BIT = AfGFIA.osx7Pl0E;
        Intrinsics.checkNotNullExpressionValue(HLG_10_BIT, "HLG_10_BIT");
        eLbhX59K = new fvzau.MY3jR(HLG_10_BIT);
        zDWsfFRp = new RFQ3AA8(60, 60);
        ivfTYNl = new N1vNRFSd(N1vNRFSd.AAnYcst.PREVIEW);
        osx7Pl0E = new LNd998w(1);
    }

    public static final int aXYSYCVY(AAnYcst aAnYcst) {
        return aAnYcst.ivfTYNl(aAnYcst.eLbhX59K());
    }

    public abstract fvzau.AAnYcst eLbhX59K();

    public final int ivfTYNl(fvzau.AAnYcst aAnYcst) {
        int i10 = C1466AAnYcst.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean zDWsfFRp(UjGBKKw cameraInfoInternal, IGmZk sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        return true;
    }
}
