package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VI3TfJlk {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends VI3TfJlk {
        public final String aXYSYCVY;
        public final p643v2.RFQ3AA8 eLbhX59K;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String clickId, p643v2.RFQ3AA8 extraInfo) {
            super(clickId, null);
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            this.aXYSYCVY = clickId;
            this.eLbhX59K = extraInfo;
            this.zDWsfFRp = "Onboarding";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Onboarding(clickId=" + this.aXYSYCVY + ", extraInfo=" + this.eLbhX59K + ")";
        }

        public final p643v2.RFQ3AA8 zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final String osx7Pl0E;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String messageId, String payeeId, String amount, String desc) {
            super(messageId, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(payeeId, "payeeId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.aXYSYCVY = messageId;
            this.eLbhX59K = payeeId;
            this.zDWsfFRp = amount;
            this.ivfTYNl = desc;
            this.osx7Pl0E = "PaymentCard";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl);
        }

        public int hashCode() {
            return (((((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
        }

        public final String ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "PaymentCard(messageId=" + this.aXYSYCVY + ", payeeId=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", desc=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends VI3TfJlk {
        public final String aXYSYCVY;
        public final p643v2.RFQ3AA8 eLbhX59K;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String clickId, p643v2.RFQ3AA8 extraInfo) {
            super(clickId, null);
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            this.aXYSYCVY = clickId;
            this.eLbhX59K = extraInfo;
            this.zDWsfFRp = "Bottombar";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "BottomBar(clickId=" + this.aXYSYCVY + ", extraInfo=" + this.eLbhX59K + ")";
        }

        public final p643v2.RFQ3AA8 zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String clickId) {
            super(clickId, null);
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            this.aXYSYCVY = clickId;
            this.eLbhX59K = "Profile";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.aXYSYCVY, ((N1vNRFSd) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Profile(clickId=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String dUI84;
        public final p643v2.RFQ3AA8 eLbhX59K;
        public final String ivfTYNl;
        public final String osx7Pl0E;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String clickId, p643v2.RFQ3AA8 extraInfo, String str, String str2, String str3) {
            super(clickId, null);
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
            this.aXYSYCVY = clickId;
            this.eLbhX59K = extraInfo;
            this.zDWsfFRp = str;
            this.ivfTYNl = str2;
            this.osx7Pl0E = str3;
            this.dUI84 = "SecondaryCentreCTA";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.dUI84;
        }

        public final String dUI84() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E);
        }

        public int hashCode() {
            int iHashCode = ((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.ivfTYNl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.osx7Pl0E;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public final p643v2.RFQ3AA8 ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "OnboardingSecondary(clickId=" + this.aXYSYCVY + ", extraInfo=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", note=" + this.ivfTYNl + ", textOnCtaForPulse=" + this.osx7Pl0E + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String messageId, String payeeId, String amount, String desc, String str, String str2) {
            super(messageId, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(payeeId, "payeeId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.aXYSYCVY = messageId;
            this.eLbhX59K = payeeId;
            this.zDWsfFRp = amount;
            this.ivfTYNl = desc;
            this.osx7Pl0E = str;
            this.dUI84 = str2;
            this.oZ7qYn = "SplitCard";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.oZ7qYn;
        }

        public final String dUI84() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84);
        }

        public int hashCode() {
            int iHashCode = ((((((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
            String str = this.osx7Pl0E;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.dUI84;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final String oZ7qYn() {
            return this.dUI84;
        }

        public final String osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return "SplitCard(messageId=" + this.aXYSYCVY + ", payeeId=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", desc=" + this.ivfTYNl + ", note=" + this.osx7Pl0E + ", splitId=" + this.dUI84 + ")";
        }

        public final String zDWsfFRp() {
            return this.ivfTYNl;
        }
    }

    public /* synthetic */ VI3TfJlk(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public abstract String aXYSYCVY();

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends VI3TfJlk {
        public final String aXYSYCVY;
        public final String eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String clickId) {
            super(clickId, null);
            Intrinsics.checkNotNullParameter(clickId, "clickId");
            this.aXYSYCVY = clickId;
            this.eLbhX59K = "SplitDetail";
        }

        @Override // Y2.VI3TfJlk
        public String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.aXYSYCVY, ((W7Cnq5) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "SplitDetail(clickId=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ W7Cnq5(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "" : str);
        }
    }

    public VI3TfJlk(String str) {
        this.eszJ2B0a = str;
    }
}
