package p771zf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: zf.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2398AAnYcst extends AAnYcst {
        public static final C2398AAnYcst eszJ2B0a = new C2398AAnYcst();

        public C2398AAnYcst() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C2398AAnYcst);
        }

        public int hashCode() {
            return -1530307172;
        }

        public String toString() {
            return "CommonPayInitiated";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends AAnYcst {
        public final String aXYSYCVY;
        public final Af.MY3jR eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String txnId, String status, Af.MY3jR source, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = txnId;
            this.aXYSYCVY = status;
            this.eLbhX59K = source;
            this.zDWsfFRp = str;
            this.ivfTYNl = str2;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final Af.MY3jR eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && this.eLbhX59K == gU39Hcg.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, gU39Hcg.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.ivfTYNl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "SseFullOrTerminalFinalObserved(txnId=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", source=" + this.eLbhX59K + ", responseCode=" + this.zDWsfFRp + ", message=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends AAnYcst {
        public static final HicDZW eszJ2B0a = new HicDZW();

        public HicDZW() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HicDZW);
        }

        public int hashCode() {
            return 487885784;
        }

        public String toString() {
            return "SseReceived";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String txnId, String status, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(txnId, "txnId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = txnId;
            this.aXYSYCVY = status;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zDWsfFRp;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SseSummarySuccessObserved(txnId=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", responseCode=" + this.eLbhX59K + ", message=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public final boolean aXYSYCVY;
        public final String eszJ2B0a;

        public LNd998w(String str, boolean z10) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = z10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "PayClicked(correlationTxnId=" + this.eszJ2B0a + ", benchmarkEnabled=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends AAnYcst {
        public final boolean aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String reason, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = z10;
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Lx1jI)) {
                return false;
            }
            Lx1jI lx1jI = (Lx1jI) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && this.aXYSYCVY == lx1jI.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "SseTransportFailed(reason=" + this.eszJ2B0a + ", retryable=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final String eszJ2B0a;

        public MY3jR(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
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
            return "CommonPayAcknowledged(respCode=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AAnYcst {
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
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
            return "PollingErrorObserved(errorCode=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "DebitAborted(reason=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AAnYcst {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        public W7Cnq5() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof W7Cnq5);
        }

        public int hashCode() {
            return -163047206;
        }

        public String toString() {
            return "ShadowLaneCapReached";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AAnYcst {
        public static final XbU7b eszJ2B0a = new XbU7b();

        public XbU7b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof XbU7b);
        }

        public int hashCode() {
            return -2122527500;
        }

        public String toString() {
            return "PollingTimeoutObserved";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
