package knkelhif;

import androidx.camera.core.impl.UjGBKKw;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.BcXKTU;
import nuw20tz.IGmZk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Set eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AAnYcst eLbhX59K(MY3jR mY3jR, IGmZk iGmZk, UjGBKKw ujGBKKw, axg8m1.RFQ3AA8 rfq3aa8, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                rfq3aa8 = new axg8m1.MY3jR(ujGBKKw);
            }
            return mY3jR.aXYSYCVY(iGmZk, ujGBKKw, rfq3aa8);
        }

        public final AAnYcst aXYSYCVY(IGmZk iGmZk, UjGBKKw cameraInfoInternal, axg8m1.RFQ3AA8 resolver) {
            Intrinsics.checkNotNullParameter(iGmZk, "<this>");
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            BcXKTU.eszJ2B0a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + iGmZk + ", lensFacing = " + cameraInfoInternal.eszJ2B0a());
            if (iGmZk.oZ7qYn().isEmpty() && iGmZk.dUI84().isEmpty()) {
                return null;
            }
            axg8m1.AAnYcst aAnYcstEszJ2B0a = resolver.eszJ2B0a(iGmZk);
            if (aAnYcstEszJ2B0a instanceof axg8m1.AAnYcst.MY3jR) {
                AAnYcst aAnYcstEszJ2B0a2 = ((axg8m1.AAnYcst.MY3jR) aAnYcstEszJ2B0a).eszJ2B0a();
                BcXKTU.eszJ2B0a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + aAnYcstEszJ2B0a2);
                return aAnYcstEszJ2B0a2;
            }
            if (aAnYcstEszJ2B0a instanceof axg8m1.AAnYcst.C0750AAnYcst) {
                throw new IllegalArgumentException("Feature group is not supported");
            }
            if (aAnYcstEszJ2B0a instanceof axg8m1.AAnYcst.RFQ3AA8) {
                throw new IllegalArgumentException(((axg8m1.AAnYcst.RFQ3AA8) aAnYcstEszJ2B0a).eszJ2B0a() + " is not supported");
            }
            if (!(aAnYcstEszJ2B0a instanceof axg8m1.AAnYcst.LNd998w)) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb2 = new StringBuilder();
            axg8m1.AAnYcst.LNd998w lNd998w = (axg8m1.AAnYcst.LNd998w) aAnYcstEszJ2B0a;
            sb2.append(lNd998w.aXYSYCVY());
            sb2.append(" must be added for ");
            sb2.append(lNd998w.eszJ2B0a());
            throw new IllegalArgumentException(sb2.toString());
        }

        public final AAnYcst eszJ2B0a(IGmZk iGmZk, UjGBKKw cameraInfoInternal) {
            Intrinsics.checkNotNullParameter(iGmZk, "<this>");
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            return eLbhX59K(this, iGmZk, cameraInfoInternal, null, 2, null);
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Set features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.eszJ2B0a = features;
    }

    public static final AAnYcst aXYSYCVY(IGmZk iGmZk, UjGBKKw ujGBKKw) {
        return aXYSYCVY.eszJ2B0a(iGmZk, ujGBKKw);
    }

    public final Set eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "ResolvedFeatureGroup(features=" + this.eszJ2B0a + ')';
    }
}
