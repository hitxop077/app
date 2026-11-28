package net.one97.paytm.passbook.v2.home.ui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String aXYSYCVY;
        public final N1vNRFSd eLbhX59K;
        public final String eszJ2B0a;
        public final boolean zDWsfFRp;

        public /* synthetic */ AAnYcst(String str, String str2, N1vNRFSd n1vNRFSd, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : n1vNRFSd, (i10 & 8) != 0 ? false : z10);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final N1vNRFSd eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && this.zDWsfFRp == aAnYcst.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            N1vNRFSd n1vNRFSd = this.eLbhX59K;
            return ((iHashCode + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "CombinedBalance(available=" + this.eszJ2B0a + ", outstanding=" + this.aXYSYCVY + ", scratchCardInfo=" + this.eLbhX59K + ", isPreloaded=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String available, String outstanding, N1vNRFSd n1vNRFSd, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(available, "available");
            Intrinsics.checkNotNullParameter(outstanding, "outstanding");
            this.eszJ2B0a = available;
            this.aXYSYCVY = outstanding;
            this.eLbhX59K = n1vNRFSd;
            this.zDWsfFRp = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public LNd998w() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return 1923937306;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.ui.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1798MY3jR extends MY3jR {
        public final N1vNRFSd aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public /* synthetic */ C1798MY3jR(String str, N1vNRFSd n1vNRFSd, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? null : n1vNRFSd, (i10 & 4) != 0 ? false : z10);
        }

        public final N1vNRFSd aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1798MY3jR)) {
                return false;
            }
            C1798MY3jR c1798MY3jR = (C1798MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c1798MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c1798MY3jR.aXYSYCVY) && this.eLbhX59K == c1798MY3jR.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            return ((iHashCode + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "AvailableBalance(available=" + this.eszJ2B0a + ", scratchCardInfo=" + this.aXYSYCVY + ", isPreloaded=" + this.eLbhX59K + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1798MY3jR(String available, N1vNRFSd n1vNRFSd, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(available, "available");
            this.eszJ2B0a = available;
            this.aXYSYCVY = n1vNRFSd;
            this.eLbhX59K = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final String aXYSYCVY;
        public final long eLbhX59K;
        public final boolean eszJ2B0a;

        public N1vNRFSd(boolean z10, String scratchCardImageUrl, long j10) {
            Intrinsics.checkNotNullParameter(scratchCardImageUrl, "scratchCardImageUrl");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = scratchCardImageUrl;
            this.eLbhX59K = j10;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + Long.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "ScratchCardInfo(isScratchCardFound=" + this.eszJ2B0a + ", scratchCardImageUrl=" + this.aXYSYCVY + ", arrivedAtMillis=" + this.eLbhX59K + ")";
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
            return 181619126;
        }

        public String toString() {
            return "Idle";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
