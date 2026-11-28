package T1;

import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static volatile N1vNRFSd eLbhX59K;
    public final HashSet eszJ2B0a = new HashSet();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            N1vNRFSd n1vNRFSd;
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.eLbhX59K;
            if (n1vNRFSd2 != null) {
                return n1vNRFSd2;
            }
            synchronized (this) {
                n1vNRFSd = N1vNRFSd.eLbhX59K;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new N1vNRFSd();
                    N1vNRFSd.eLbhX59K = n1vNRFSd;
                }
            }
            return n1vNRFSd;
        }

        public MY3jR() {
        }
    }

    public final void eLbhX59K(String adsSelectionId) {
        Intrinsics.checkNotNullParameter(adsSelectionId, "adsSelectionId");
        this.eszJ2B0a.add(adsSelectionId);
    }

    public final boolean zDWsfFRp(String adsSelectionId) {
        Intrinsics.checkNotNullParameter(adsSelectionId, "adsSelectionId");
        return this.eszJ2B0a.contains(adsSelectionId);
    }
}
