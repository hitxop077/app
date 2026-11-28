package p289jd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.passbook.PassbookAccountType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class VI3TfJlk {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends VI3TfJlk {
        public final String aXYSYCVY;
        public final PassbookAccountType eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String acNo, String ifsc, PassbookAccountType passbookAccountType) {
            super(null);
            Intrinsics.checkNotNullParameter(acNo, "acNo");
            Intrinsics.checkNotNullParameter(ifsc, "ifsc");
            Intrinsics.checkNotNullParameter(passbookAccountType, "passbookAccountType");
            this.eszJ2B0a = acNo;
            this.aXYSYCVY = ifsc;
            this.eLbhX59K = passbookAccountType;
        }

        @Override // p289jd.VI3TfJlk
        public Integer aXYSYCVY() {
            return null;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K;
        }

        @Override // p289jd.VI3TfJlk
        public int eszJ2B0a() {
            return 3;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public final PassbookAccountType ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "Upi(acNo=" + this.eszJ2B0a + ", ifsc=" + this.aXYSYCVY + ", passbookAccountType=" + this.eLbhX59K + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends VI3TfJlk {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String maskedAccNo) {
            super(null);
            Intrinsics.checkNotNullParameter(maskedAccNo, "maskedAccNo");
            this.eszJ2B0a = maskedAccNo;
        }

        @Override // p289jd.VI3TfJlk
        public Integer aXYSYCVY() {
            return 12;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        @Override // p289jd.VI3TfJlk
        public int eszJ2B0a() {
            return 3;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "UpiCreditCard(maskedAccNo=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends VI3TfJlk {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }

        @Override // p289jd.VI3TfJlk
        public Integer aXYSYCVY() {
            return null;
        }

        @Override // p289jd.VI3TfJlk
        public int eszJ2B0a() {
            return 5;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends VI3TfJlk {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }

        @Override // p289jd.VI3TfJlk
        public Integer aXYSYCVY() {
            return 10;
        }

        @Override // p289jd.VI3TfJlk
        public int eszJ2B0a() {
            return 3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends VI3TfJlk {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }

        @Override // p289jd.VI3TfJlk
        public Integer aXYSYCVY() {
            return 21;
        }

        @Override // p289jd.VI3TfJlk
        public int eszJ2B0a() {
            return 3;
        }
    }

    public /* synthetic */ VI3TfJlk(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Integer aXYSYCVY();

    public abstract int eszJ2B0a();

    public VI3TfJlk() {
    }
}
