package net.one97.paytm.vipcashback.kmp.gmvstreak;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends HicDZW {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String rjljd6i;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String remainingValue, String offerTitle, String successTxnValue, String totalTxnValue, String imageUrl, String expiryDate, String ctaText, String ctaDeeplink, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(remainingValue, "remainingValue");
            Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
            Intrinsics.checkNotNullParameter(successTxnValue, "successTxnValue");
            Intrinsics.checkNotNullParameter(totalTxnValue, "totalTxnValue");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            Intrinsics.checkNotNullParameter(ctaDeeplink, "ctaDeeplink");
            this.eszJ2B0a = remainingValue;
            this.aXYSYCVY = offerTitle;
            this.eLbhX59K = successTxnValue;
            this.zDWsfFRp = totalTxnValue;
            this.ivfTYNl = imageUrl;
            this.osx7Pl0E = expiryDate;
            this.dUI84 = ctaText;
            this.oZ7qYn = ctaDeeplink;
            this.rjljd6i = str;
        }

        public final String aXYSYCVY() {
            return this.oZ7qYn;
        }

        public final String dUI84() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.dUI84;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i);
        }

        public final String eszJ2B0a() {
            return this.rjljd6i;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31;
            String str = this.rjljd6i;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public final String oZ7qYn() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public final String rjljd6i() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "InProgressCampaignTemplateItem(remainingValue=" + this.eszJ2B0a + ", offerTitle=" + this.aXYSYCVY + ", successTxnValue=" + this.eLbhX59K + ", totalTxnValue=" + this.zDWsfFRp + ", imageUrl=" + this.ivfTYNl + ", expiryDate=" + this.osx7Pl0E + ", ctaText=" + this.dUI84 + ", ctaDeeplink=" + this.oZ7qYn + ", campaignId=" + this.rjljd6i + ')';
        }

        public final String zDWsfFRp() {
            return this.osx7Pl0E;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends HicDZW {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String osx7Pl0E;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String name, String activatedImageUrl, String expiryDate, String ctaText, String ctaDeeplink, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(activatedImageUrl, "activatedImageUrl");
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            Intrinsics.checkNotNullParameter(ctaDeeplink, "ctaDeeplink");
            this.eszJ2B0a = name;
            this.aXYSYCVY = activatedImageUrl;
            this.eLbhX59K = expiryDate;
            this.zDWsfFRp = ctaText;
            this.ivfTYNl = ctaDeeplink;
            this.osx7Pl0E = str;
        }

        public final String aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
            String str = this.osx7Pl0E;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "ActivatedCampaignTemplateItem(name=" + this.eszJ2B0a + ", activatedImageUrl=" + this.aXYSYCVY + ", expiryDate=" + this.eLbhX59K + ", ctaText=" + this.zDWsfFRp + ", ctaDeeplink=" + this.ivfTYNl + ", campaignId=" + this.osx7Pl0E + ')';
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends HicDZW {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, String expiryDate, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            this.eszJ2B0a = str;
            this.aXYSYCVY = expiryDate;
            this.eLbhX59K = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str2 = this.eLbhX59K;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "InactiveCampaignTemplateItem(firstName=" + this.eszJ2B0a + ", expiryDate=" + this.aXYSYCVY + ", campaignId=" + this.eLbhX59K + ')';
        }
    }

    public /* synthetic */ HicDZW(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public HicDZW() {
    }
}
