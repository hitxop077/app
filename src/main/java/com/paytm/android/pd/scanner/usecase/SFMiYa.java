package com.paytm.android.pd.scanner.usecase;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class SFMiYa {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.aXYSYCVY, ((AAnYcst) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "BankQrDomain(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AXWzg4r) && Intrinsics.areEqual(this.aXYSYCVY, ((AXWzg4r) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "WhiteListedUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Bv3FS) && Intrinsics.areEqual(this.aXYSYCVY, ((Bv3FS) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "PaytmSmartLinkUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.aXYSYCVY, ((GU39Hcg) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "InStoreUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SFMiYa {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(String originalUrl, String correctedUrl, boolean z10, String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            Intrinsics.checkNotNullParameter(correctedUrl, "correctedUrl");
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = originalUrl;
            this.eLbhX59K = correctedUrl;
            this.zDWsfFRp = z10;
            this.ivfTYNl = qrData;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public String eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Gyx10a)) {
                return false;
            }
            Gyx10a gyx10a = (Gyx10a) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gyx10a.eLbhX59K) && this.zDWsfFRp == gyx10a.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, gyx10a.ivfTYNl);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode();
        }

        public String toString() {
            return "QRDataContainsUrl(originalUrl=" + this.aXYSYCVY + ", correctedUrl=" + this.eLbhX59K + ", isPaytmUrl=" + this.zDWsfFRp + ", qrData=" + this.ivfTYNl + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.aXYSYCVY, ((HicDZW) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "MiniAppUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JQAVH) && Intrinsics.areEqual(this.aXYSYCVY, ((JQAVH) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "NonWhiteListedUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof JmXmcSi) && Intrinsics.areEqual(this.aXYSYCVY, ((JmXmcSi) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "WhitelistedURISchema(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.aXYSYCVY, ((LNd998w) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "BlankQRData(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.aXYSYCVY, ((Lx1jI) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "PaytmDeeplink(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends SFMiYa {
        public final String aXYSYCVY;
        public final String eLbhX59K;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final String dUI84;
            public final String ivfTYNl;
            public final boolean oZ7qYn;
            public final boolean osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String qrData, String str, boolean z10, String str2, boolean z11) {
                super(qrData, str, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.zDWsfFRp = qrData;
                this.ivfTYNl = str;
                this.osx7Pl0E = z10;
                this.dUI84 = str2;
                this.oZ7qYn = z11;
            }

            public String aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final boolean eLbhX59K() {
                return this.oZ7qYn;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AAnYcst)) {
                    return false;
                }
                AAnYcst aAnYcst = (AAnYcst) obj;
                return Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && this.osx7Pl0E == aAnYcst.osx7Pl0E && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && this.oZ7qYn == aAnYcst.oZ7qYn;
            }

            public final String eszJ2B0a() {
                return this.dUI84;
            }

            public int hashCode() {
                int iHashCode = this.zDWsfFRp.hashCode() * 31;
                String str = this.ivfTYNl;
                int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
                String str2 = this.dUI84;
                return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.oZ7qYn);
            }

            public String toString() {
                return "PaytmQR(qrData=" + this.zDWsfFRp + ", qrId=" + this.ivfTYNl + ", isPaytmMerchant=" + this.osx7Pl0E + ", pa=" + this.dUI84 + ", vpaMatchesRegex=" + this.oZ7qYn + ")";
            }

            public final boolean zDWsfFRp() {
                return this.osx7Pl0E;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1095MY3jR extends MY3jR {
            public final String dUI84;
            public final String ivfTYNl;
            public final boolean oZ7qYn;
            public final boolean osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1095MY3jR(String qrData, String qrId, boolean z10, String str, boolean z11) {
                super(qrData, qrId, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                Intrinsics.checkNotNullParameter(qrId, "qrId");
                this.zDWsfFRp = qrData;
                this.ivfTYNl = qrId;
                this.osx7Pl0E = z10;
                this.dUI84 = str;
                this.oZ7qYn = z11;
            }

            public String aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final boolean eLbhX59K() {
                return this.oZ7qYn;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1095MY3jR)) {
                    return false;
                }
                C1095MY3jR c1095MY3jR = (C1095MY3jR) obj;
                return Intrinsics.areEqual(this.zDWsfFRp, c1095MY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, c1095MY3jR.ivfTYNl) && this.osx7Pl0E == c1095MY3jR.osx7Pl0E && Intrinsics.areEqual(this.dUI84, c1095MY3jR.dUI84) && this.oZ7qYn == c1095MY3jR.oZ7qYn;
            }

            public final String eszJ2B0a() {
                return this.dUI84;
            }

            public int hashCode() {
                int iHashCode = ((((this.zDWsfFRp.hashCode() * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
                String str = this.dUI84;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn);
            }

            public String toString() {
                return "NonAccPaytmQR(qrData=" + this.zDWsfFRp + ", qrId=" + this.ivfTYNl + ", isPaytmMerchant=" + this.osx7Pl0E + ", pa=" + this.dUI84 + ", vpaMatchesRegex=" + this.oZ7qYn + ")";
            }

            public final boolean zDWsfFRp() {
                return this.osx7Pl0E;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final String dUI84;
            public final String ivfTYNl;
            public final boolean oZ7qYn;
            public final boolean osx7Pl0E;
            public final String zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(String qrData, String str, boolean z10, String str2, boolean z11) {
                super(qrData, str, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.zDWsfFRp = qrData;
                this.ivfTYNl = str;
                this.osx7Pl0E = z10;
                this.dUI84 = str2;
                this.oZ7qYn = z11;
            }

            public String aXYSYCVY() {
                return this.zDWsfFRp;
            }

            public final boolean eLbhX59K() {
                return this.oZ7qYn;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RFQ3AA8)) {
                    return false;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                return Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && this.osx7Pl0E == rfq3aa8.osx7Pl0E && Intrinsics.areEqual(this.dUI84, rfq3aa8.dUI84) && this.oZ7qYn == rfq3aa8.oZ7qYn;
            }

            public final String eszJ2B0a() {
                return this.dUI84;
            }

            public int hashCode() {
                int iHashCode = this.zDWsfFRp.hashCode() * 31;
                String str = this.ivfTYNl;
                int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
                String str2 = this.dUI84;
                return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.oZ7qYn);
            }

            public String toString() {
                return "ThirdPartyQR(qrData=" + this.zDWsfFRp + ", qrId=" + this.ivfTYNl + ", isPaytmMerchant=" + this.osx7Pl0E + ", pa=" + this.dUI84 + ", vpaMatchesRegex=" + this.oZ7qYn + ")";
            }

            public final boolean zDWsfFRp() {
                return this.osx7Pl0E;
            }
        }

        public /* synthetic */ MY3jR(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        public MY3jR(String str, String str2) {
            super(str, null);
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.aXYSYCVY, ((N1vNRFSd) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "CopyMessage(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SFMiYa {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;
        public final boolean ivfTYNl;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(String qrData, boolean z10, String str, boolean z11) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
            this.eLbhX59K = z10;
            this.zDWsfFRp = str;
            this.ivfTYNl = z11;
        }

        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NUIvmoc)) {
                return false;
            }
            NUIvmoc nUIvmoc = (NUIvmoc) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && this.eLbhX59K == nUIvmoc.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp) && this.ivfTYNl == nUIvmoc.ivfTYNl;
        }

        public final String eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((this.aXYSYCVY.hashCode() * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            String str = this.zDWsfFRp;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl);
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "UPI(qrData=" + this.aXYSYCVY + ", isPaytmMerchant=" + this.eLbhX59K + AKXHYEfN.UqUmHC + this.zDWsfFRp + ", vpaMatchesRegex=" + this.ivfTYNl + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof O5Z56VT6) && Intrinsics.areEqual(this.aXYSYCVY, ((O5Z56VT6) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "VCard(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SFMiYa {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String ivfTYNl;
        public final boolean osx7Pl0E;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String deeplink, String str, boolean z10, String qrData, boolean z11) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = deeplink;
            this.eLbhX59K = str;
            this.zDWsfFRp = z10;
            this.ivfTYNl = qrData;
            this.osx7Pl0E = z11;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.osx7Pl0E;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && this.osx7Pl0E == rfq3aa8.osx7Pl0E;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.aXYSYCVY.hashCode() * 31;
            String str = this.eLbhX59K;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + this.ivfTYNl.hashCode()) * 31) + Boolean.hashCode(this.osx7Pl0E);
        }

        public String toString() {
            return "BharatQR(deeplink=" + this.aXYSYCVY + ", pa=" + this.eLbhX59K + ", isPaytmMerchant=" + this.zDWsfFRp + ", qrData=" + this.ivfTYNl + ", vpaMatchesRegex=" + this.osx7Pl0E + ")";
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.SFMiYa$SFMiYa, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1096SFMiYa extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1096SFMiYa(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1096SFMiYa) && Intrinsics.areEqual(this.aXYSYCVY, ((C1096SFMiYa) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "PlayStoreDeeplink(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U080F) && Intrinsics.areEqual(this.aXYSYCVY, ((U080F) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "PlayStoreUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SFMiYa {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(String qrData, boolean z10) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
            this.eLbhX59K = z10;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VI3TfJlk)) {
                return false;
            }
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && this.eLbhX59K == vI3TfJlk.eLbhX59K;
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.aXYSYCVY.hashCode() * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "ProprietaryQrV2(qrData=" + this.aXYSYCVY + ", isPaytmMerchant=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VVpVRy) && Intrinsics.areEqual(this.aXYSYCVY, ((VVpVRy) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "PaytmUrl(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.aXYSYCVY, ((W7Cnq5) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "EDCPOCReceipt(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SFMiYa {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.aXYSYCVY, ((XbU7b) obj).aXYSYCVY);
        }

        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "DynamicQR(qrData=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ SFMiYa(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public SFMiYa(String str) {
        this.eszJ2B0a = str;
    }
}
