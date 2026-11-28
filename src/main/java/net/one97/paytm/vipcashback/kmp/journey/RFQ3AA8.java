package net.one97.paytm.vipcashback.kmp.journey;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public final String aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String jAM6dcNA;
        public final String mTWLV;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String oyaOvpOs;
        public final String q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String id2, String imageUrl, String urlType, String source, String subtitle, String expiryDate, boolean z10, String accessibilityLabel, String layoutBgColor, String layoutBorderColor, String ctaText, String ctaDeeplink, String ctaUrlType, String ctaBgColor, String ctaTextColor, String ctaNewOffersImageUrl, String ctaShortDescription, String dateFormat, String customOfferTitle, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(urlType, "urlType");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
            Intrinsics.checkNotNullParameter(layoutBgColor, "layoutBgColor");
            Intrinsics.checkNotNullParameter(layoutBorderColor, "layoutBorderColor");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            Intrinsics.checkNotNullParameter(ctaDeeplink, "ctaDeeplink");
            Intrinsics.checkNotNullParameter(ctaUrlType, "ctaUrlType");
            Intrinsics.checkNotNullParameter(ctaBgColor, "ctaBgColor");
            Intrinsics.checkNotNullParameter(ctaTextColor, "ctaTextColor");
            Intrinsics.checkNotNullParameter(ctaNewOffersImageUrl, "ctaNewOffersImageUrl");
            Intrinsics.checkNotNullParameter(ctaShortDescription, "ctaShortDescription");
            Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
            Intrinsics.checkNotNullParameter(customOfferTitle, "customOfferTitle");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = imageUrl;
            this.eLbhX59K = urlType;
            this.zDWsfFRp = source;
            this.ivfTYNl = subtitle;
            this.osx7Pl0E = expiryDate;
            this.dUI84 = z10;
            this.oZ7qYn = accessibilityLabel;
            this.rjljd6i = layoutBgColor;
            this.zPJpxWz = layoutBorderColor;
            this.qLLw0g = ctaText;
            this.q1ORKN = ctaDeeplink;
            this.uTIfLNK0 = ctaUrlType;
            this.uYRSwDm = ctaBgColor;
            this.yxejkub = ctaTextColor;
            this.mTWLV = ctaNewOffersImageUrl;
            this.rJCQt16 = ctaShortDescription;
            this.jAM6dcNA = dateFormat;
            this.rtsRj = customOfferTitle;
            this.oyaOvpOs = str;
        }

        public final String aXYSYCVY() {
            return this.oyaOvpOs;
        }

        public final String dUI84() {
            return this.qLLw0g;
        }

        public final String eLbhX59K() {
            return this.uYRSwDm;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && this.dUI84 == aAnYcst.dUI84 && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aAnYcst.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, aAnYcst.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, aAnYcst.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, aAnYcst.yxejkub) && Intrinsics.areEqual(this.mTWLV, aAnYcst.mTWLV) && Intrinsics.areEqual(this.rJCQt16, aAnYcst.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, aAnYcst.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, aAnYcst.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, aAnYcst.oyaOvpOs);
        }

        public final String eszJ2B0a() {
            return this.oZ7qYn;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + Boolean.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31) + this.rJCQt16.hashCode()) * 31) + this.jAM6dcNA.hashCode()) * 31) + this.rtsRj.hashCode()) * 31;
            String str = this.oyaOvpOs;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.mTWLV;
        }

        public final String jAM6dcNA() {
            return this.ivfTYNl;
        }

        public final String mTWLV() {
            return this.zPJpxWz;
        }

        public final String oZ7qYn() {
            return this.yxejkub;
        }

        public final String osx7Pl0E() {
            return this.rJCQt16;
        }

        public final boolean oyaOvpOs() {
            return this.dUI84;
        }

        public final String q1ORKN() {
            return this.osx7Pl0E;
        }

        public final String qLLw0g() {
            return this.jAM6dcNA;
        }

        public final String rJCQt16() {
            return this.zDWsfFRp;
        }

        public final String rjljd6i() {
            return this.uTIfLNK0;
        }

        public final String rtsRj() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "ActiveStageItem(id=" + this.eszJ2B0a + ", imageUrl=" + this.aXYSYCVY + ", urlType=" + this.eLbhX59K + ", source=" + this.zDWsfFRp + ", subtitle=" + this.ivfTYNl + ", expiryDate=" + this.osx7Pl0E + ", isHaptic=" + this.dUI84 + ", accessibilityLabel=" + this.oZ7qYn + ", layoutBgColor=" + this.rjljd6i + ", layoutBorderColor=" + this.zPJpxWz + ", ctaText=" + this.qLLw0g + ", ctaDeeplink=" + this.q1ORKN + ", ctaUrlType=" + this.uTIfLNK0 + ", ctaBgColor=" + this.uYRSwDm + ", ctaTextColor=" + this.yxejkub + ", ctaNewOffersImageUrl=" + this.mTWLV + ", ctaShortDescription=" + this.rJCQt16 + ", dateFormat=" + this.jAM6dcNA + ", customOfferTitle=" + this.rtsRj + ", campaignId=" + this.oyaOvpOs + ')';
        }

        public final String uTIfLNK0() {
            return this.eszJ2B0a;
        }

        public final String uYRSwDm() {
            return this.aXYSYCVY;
        }

        public final String yxejkub() {
            return this.rjljd6i;
        }

        public final String zDWsfFRp() {
            return this.q1ORKN;
        }

        public final String zPJpxWz() {
            return this.rtsRj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String osx7Pl0E;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, String source, String expiryDate, String urlType, String customOfferTitle, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            Intrinsics.checkNotNullParameter(urlType, "urlType");
            Intrinsics.checkNotNullParameter(customOfferTitle, "customOfferTitle");
            this.eszJ2B0a = str;
            this.aXYSYCVY = source;
            this.eLbhX59K = expiryDate;
            this.zDWsfFRp = urlType;
            this.ivfTYNl = customOfferTitle;
            this.osx7Pl0E = str2;
        }

        public final String aXYSYCVY() {
            return this.ivfTYNl;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E);
        }

        public final String eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
            String str2 = this.osx7Pl0E;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final String osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public String toString() {
            return "InactiveCampaignTemplateItem(firstName=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ", expiryDate=" + this.eLbhX59K + ", urlType=" + this.zDWsfFRp + ", customOfferTitle=" + this.ivfTYNl + ", campaignId=" + this.osx7Pl0E + ')';
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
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
        public MY3jR(String offerTextOverride, String source, String subtitle, String expiryDate, String urlType, String activatedImageUrl, String interstitialDeeplink, String customOfferTitle, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(offerTextOverride, "offerTextOverride");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
            Intrinsics.checkNotNullParameter(urlType, "urlType");
            Intrinsics.checkNotNullParameter(activatedImageUrl, "activatedImageUrl");
            Intrinsics.checkNotNullParameter(interstitialDeeplink, "interstitialDeeplink");
            Intrinsics.checkNotNullParameter(customOfferTitle, "customOfferTitle");
            this.eszJ2B0a = offerTextOverride;
            this.aXYSYCVY = source;
            this.eLbhX59K = subtitle;
            this.zDWsfFRp = expiryDate;
            this.ivfTYNl = urlType;
            this.osx7Pl0E = activatedImageUrl;
            this.dUI84 = interstitialDeeplink;
            this.oZ7qYn = customOfferTitle;
            this.rjljd6i = str;
        }

        public final String aXYSYCVY() {
            return this.rjljd6i;
        }

        public final String dUI84() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.oZ7qYn;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i);
        }

        public final String eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31;
            String str = this.rjljd6i;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.dUI84;
        }

        public final String oZ7qYn() {
            return this.eLbhX59K;
        }

        public final String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final String rjljd6i() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "ActivatedCampaignTemplateItem(offerTextOverride=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ", subtitle=" + this.eLbhX59K + ", expiryDate=" + this.zDWsfFRp + ", urlType=" + this.ivfTYNl + ", activatedImageUrl=" + this.osx7Pl0E + ", interstitialDeeplink=" + this.dUI84 + ", customOfferTitle=" + this.oZ7qYn + ", campaignId=" + this.rjljd6i + ')';
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String id2, String imageUrl, String urlType, String customOfferTitle, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(urlType, "urlType");
            Intrinsics.checkNotNullParameter(customOfferTitle, "customOfferTitle");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = imageUrl;
            this.eLbhX59K = urlType;
            this.zDWsfFRp = customOfferTitle;
            this.ivfTYNl = str;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
            String str = this.ivfTYNl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "InactiveStageItem(id=" + this.eszJ2B0a + ", imageUrl=" + this.aXYSYCVY + ", urlType=" + this.eLbhX59K + ", customOfferTitle=" + this.zDWsfFRp + ", campaignId=" + this.ivfTYNl + ')';
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.kmp.journey.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2102RFQ3AA8 extends RFQ3AA8 {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2102RFQ3AA8(String id2, String imageUrl, String urlType, String customOfferTitle, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(urlType, "urlType");
            Intrinsics.checkNotNullParameter(customOfferTitle, "customOfferTitle");
            this.eszJ2B0a = id2;
            this.aXYSYCVY = imageUrl;
            this.eLbhX59K = urlType;
            this.zDWsfFRp = customOfferTitle;
            this.ivfTYNl = str;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2102RFQ3AA8)) {
                return false;
            }
            C2102RFQ3AA8 c2102rfq3aa8 = (C2102RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c2102rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c2102rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c2102rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, c2102rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, c2102rfq3aa8.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
            String str = this.ivfTYNl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "CompletedStageItem(id=" + this.eszJ2B0a + ", imageUrl=" + this.aXYSYCVY + ", urlType=" + this.eLbhX59K + ", customOfferTitle=" + this.zDWsfFRp + ", campaignId=" + this.ivfTYNl + ')';
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
