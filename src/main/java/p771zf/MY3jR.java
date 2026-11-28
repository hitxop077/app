package p771zf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Ignore(reason=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bv3FS)) {
                return false;
            }
            Bv3FS bv3FS = (Bv3FS) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "StopPolling(reason=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ GU39Hcg(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : str2, str3);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.eLbhX59K;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "ShowError(errorCode=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", txnId=" + this.eLbhX59K + ")";
        }

        public GU39Hcg(String str, String str2, String str3) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = str3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends MY3jR {
        public final String eszJ2B0a;

        public HicDZW(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ShowPollingTimer(txnId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "StartPolling(reason=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final boolean eszJ2B0a;

        public LNd998w(boolean z10) {
            super(null);
            this.eszJ2B0a = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && this.eszJ2B0a == ((LNd998w) obj).eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "RenderSseSummarySuccess(startPpsAnimation=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends MY3jR {
        public final String eszJ2B0a;

        public Lx1jI(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.eszJ2B0a, ((Lx1jI) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "StartSse(txnId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: zf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2399MY3jR extends MY3jR {
        public final String eszJ2B0a;

        public C2399MY3jR(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2399MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C2399MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "CancelPollingTimer(txnId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends MY3jR {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof N1vNRFSd);
        }

        public int hashCode() {
            return 1689143009;
        }

        public String toString() {
            return "RenderTerminalFinal";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 1964616476;
        }

        public String toString() {
            return "RenderSseFullPending";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VVpVRy)) {
                return false;
            }
            VVpVRy vVpVRy = (VVpVRy) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vVpVRy.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "StopSse(reason=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends MY3jR {
        public final String aXYSYCVY;
        public final Af.MY3jR eLbhX59K;
        public final Af.MY3jR eszJ2B0a;
        public final String zDWsfFRp;

        public W7Cnq5(Af.MY3jR mY3jR, String str, Af.MY3jR mY3jR2, String str2) {
            super(null);
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR2;
            this.zDWsfFRp = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return this.eszJ2B0a == w7Cnq5.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && this.eLbhX59K == w7Cnq5.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp);
        }

        public final Af.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Af.MY3jR mY3jR = this.eszJ2B0a;
            int iHashCode = (mY3jR == null ? 0 : mY3jR.hashCode()) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Af.MY3jR mY3jR2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (mY3jR2 == null ? 0 : mY3jR2.hashCode())) * 31;
            String str2 = this.zDWsfFRp;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ShadowLaneTerminalObserved(loserSource=" + this.eszJ2B0a + ", loserStatus=" + this.aXYSYCVY + ", winnerSource=" + this.eLbhX59K + ", txnId=" + this.zDWsfFRp + ")";
        }

        public final Af.MY3jR zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends MY3jR {
        public final String aXYSYCVY;
        public final Af.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Af.MY3jR winnerSource, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(winnerSource, "winnerSource");
            this.eszJ2B0a = winnerSource;
            this.aXYSYCVY = str;
        }

        public final Af.MY3jR aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ShadowLaneContinue(winnerSource=" + this.eszJ2B0a + ", txnId=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
