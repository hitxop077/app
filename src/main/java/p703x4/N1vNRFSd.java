package p703x4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p497q7.SFMiYa;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class N1vNRFSd {
    public final String aXYSYCVY;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public static final AAnYcst eLbhX59K = new AAnYcst();

        public AAnYcst() {
            super(0, "no_recent_payment", 1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -822639223;
        }

        public String toString() {
            return "NoRecentsError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends N1vNRFSd {
        public static final GU39Hcg eLbhX59K = new GU39Hcg();

        public GU39Hcg() {
            super(VI3TfJlk.pd_new_vpa_verify_failed, "incorrect_vpa", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GU39Hcg);
        }

        public int hashCode() {
            return 887604003;
        }

        public String toString() {
            return "VpaVerifyFailedError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends N1vNRFSd {
        public static final LNd998w eLbhX59K = new LNd998w();

        public LNd998w() {
            super(0, "invalid_number", 1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return -1865909615;
        }

        public String toString() {
            return "ShowEnterValidNumberToProceed";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public static final MY3jR eLbhX59K = new MY3jR();

        public MY3jR() {
            super(VI3TfJlk.pd_new_vpa_internet_error_title, SFMiYa.WEEX_GPS_STATUS_CODE_NO_INTERNET, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return 549044302;
        }

        public String toString() {
            return "NoInternetError";
        }
    }

    /* JADX INFO: renamed from: x4.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2331N1vNRFSd extends N1vNRFSd {
        public static final C2331N1vNRFSd eLbhX59K = new C2331N1vNRFSd();

        public C2331N1vNRFSd() {
            super(0, "invalid_number", 1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C2331N1vNRFSd);
        }

        public int hashCode() {
            return -1095090331;
        }

        public String toString() {
            return "ShowEnterValidNumberToSearch";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends N1vNRFSd {
        public static final RFQ3AA8 eLbhX59K = new RFQ3AA8();

        public RFQ3AA8() {
            super(VI3TfJlk.pd_new_contact_search_no_match, "exact_match_not_found", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 1560179876;
        }

        public String toString() {
            return "NoSearchMatchError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends N1vNRFSd {
        public static final W7Cnq5 eLbhX59K = new W7Cnq5();

        public W7Cnq5() {
            super(VI3TfJlk.pd_new_vpa_rate_limit_error, "vpa_rate_limit_exceeded", null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof W7Cnq5);
        }

        public int hashCode() {
            return -1576564708;
        }

        public String toString() {
            return "VpaRateLimitError";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends N1vNRFSd {
        public static final XbU7b eLbhX59K = new XbU7b();

        public XbU7b() {
            super(0, "enter_full_phonenumber", 1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof XbU7b);
        }

        public int hashCode() {
            return -1965992130;
        }

        public String toString() {
            return "ShowFullNumberToSearchInfo";
        }
    }

    public /* synthetic */ N1vNRFSd(int i10, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str);
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public N1vNRFSd(int i10, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
    }

    public /* synthetic */ N1vNRFSd(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10, str, null);
    }
}
