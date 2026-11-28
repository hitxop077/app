package p355lh;

import C6.AAnYcst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final C1547MY3jR aXYSYCVY = new C1547MY3jR(null);
    public static final int eLbhX59K = 8;
    public AAnYcst eszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());

    /* JADX INFO: renamed from: lh.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1547MY3jR {
        public /* synthetic */ C1547MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1547MY3jR() {
        }
    }

    public final boolean aXYSYCVY(N1vNRFSd.MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst == null) {
            return false;
        }
        return aAnYcst.qLLw0g("PB_EDU_USED_" + feature.getLabel(), false, true);
    }

    public final void eLbhX59K(N1vNRFSd.MY3jR feature, long j10) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.nyeBEo("PB_EDU_SHOWTIME_" + feature.getLabel(), j10, true);
        }
    }

    public final long eszJ2B0a(N1vNRFSd.MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst == null) {
            return -1L;
        }
        return aAnYcst.rtsRj("PB_EDU_SHOWTIME_" + feature.getLabel(), -1L, true);
    }

    public final void zDWsfFRp(N1vNRFSd.MY3jR feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.eImdmIyv("PB_EDU_USED_" + feature.getLabel(), true, true);
        }
    }
}
