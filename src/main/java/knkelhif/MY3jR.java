package knkelhif;

import android.util.Size;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.Ncz6mJ;
import kh5243.N1vNRFSd;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.AfGFIA;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface MY3jR {
    public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;
    public static final MY3jR aXYSYCVY = new C1501MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();

        /* JADX INFO: renamed from: knkelhif.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class C1500MY3jR extends BcXKTU {
            public C1500MY3jR(Size size, int i10) {
                super(size, i10);
            }

            @Override // androidx.camera.core.impl.BcXKTU
            public N1vNRFSd yxejkub() {
                N1vNRFSd n1vNRFSdMTWLV = SFMiYa.mTWLV(null);
                Intrinsics.checkNotNullExpressionValue(n1vNRFSdMTWLV, "immediateFuture(...)");
                return n1vNRFSdMTWLV;
            }
        }

        public final EzDLb.AAnYcst eszJ2B0a(Ncz6mJ ncz6mJ, Size resolution, AfGFIA dynamicRange) {
            Intrinsics.checkNotNullParameter(ncz6mJ, "<this>");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
            C1500MY3jR c1500MY3jR = new C1500MY3jR(resolution, ncz6mJ.getInputFormat());
            Class<?> surfaceClass = RFQ3AA8.Companion.aXYSYCVY(ncz6mJ).getSurfaceClass();
            if (surfaceClass != null) {
                c1500MY3jR.mTWLV(surfaceClass);
            }
            EzDLb.AAnYcst aAnYcstUTIfLNK0 = EzDLb.AAnYcst.jAM6dcNA(ncz6mJ, resolution).uTIfLNK0(c1500MY3jR, dynamicRange);
            Intrinsics.checkNotNullExpressionValue(aAnYcstUTIfLNK0, "addSurface(...)");
            return aAnYcstUTIfLNK0;
        }
    }

    /* JADX INFO: renamed from: knkelhif.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1501MY3jR implements MY3jR {
        @Override // knkelhif.MY3jR
        public boolean eszJ2B0a(EzDLb sessionConfig) {
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            return false;
        }
    }

    static EzDLb.AAnYcst aXYSYCVY(Ncz6mJ ncz6mJ, Size size, AfGFIA afGFIA) {
        return eszJ2B0a.eszJ2B0a(ncz6mJ, size, afGFIA);
    }

    boolean eszJ2B0a(EzDLb ezDLb);
}
