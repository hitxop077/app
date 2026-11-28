package p663vn;

import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy aXYSYCVY(Map parameters, Set usedParameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(usedParameters, "usedParameters");
            Pair pairELbhX59K = eLbhX59K();
            VI3TfJlk vI3TfJlk = (VI3TfJlk) pairELbhX59K.component1();
            ((VI3TfJlk) pairELbhX59K.component2()).aXYSYCVY(eszJ2B0a(parameters, usedParameters));
            return vI3TfJlk;
        }

        public final Pair eLbhX59K() {
            Lx1jI lx1jI = new Lx1jI(null, 1, null);
            LNd998w lNd998w = new LNd998w(null, 1, null);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(null, 1, null);
            XbU7b xbU7b = new XbU7b(null, 1, null);
            lx1jI.aXYSYCVY(lNd998w);
            lNd998w.aXYSYCVY(rfq3aa8);
            rfq3aa8.aXYSYCVY(xbU7b);
            return new Pair(lx1jI, xbU7b);
        }

        public final VVpVRy eszJ2B0a(Map map, Set set) {
            return new AAnYcst(map, set, null, 4, null);
        }

        public MY3jR() {
        }
    }
}
