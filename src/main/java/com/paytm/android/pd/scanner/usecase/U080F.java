package com.paytm.android.pd.scanner.usecase;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class U080F {
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends U080F {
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

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "DynamicQR(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends U080F {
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
            return "VCard(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String qrData) {
            super(qrData, null);
            Intrinsics.checkNotNullParameter(qrData, "qrData");
            this.aXYSYCVY = qrData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "BlankQRData(qrData=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends U080F {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends RFQ3AA8 {
            public final String aXYSYCVY;
            public final String eLbhX59K;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(String deeplink, String qrData) {
                super(qrData, null);
                Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.aXYSYCVY = deeplink;
                this.eLbhX59K = qrData;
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

            public final String eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
            }

            public String toString() {
                return aOrlEQzSQza.HjOaLiUQ + this.aXYSYCVY + ", qrData=" + this.eLbhX59K + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Bv3FS extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Text(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PaytmUrl(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PlayStoreDeeplink(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class JQAVH extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PlayStoreUrl(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends RFQ3AA8 {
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
                return "InStoreUrl(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class Lx1jI extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "ProprietaryQrV2(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RFQ3AA8 {
            public final String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String qrData) {
                super(qrData, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.aXYSYCVY = qrData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MY3jR) && Intrinsics.areEqual(this.aXYSYCVY, ((MY3jR) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "BankQrDomain(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "MiniAppUrl(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.U080F$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1097RFQ3AA8 extends RFQ3AA8 {
            public final String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1097RFQ3AA8(String qrData) {
                super(qrData, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.aXYSYCVY = qrData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1097RFQ3AA8) && Intrinsics.areEqual(this.aXYSYCVY, ((C1097RFQ3AA8) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "EDCPOCReceipt(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class SFMiYa extends RFQ3AA8 {
            public final String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SFMiYa(String qrData) {
                super(qrData, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.aXYSYCVY = qrData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SFMiYa) && Intrinsics.areEqual(this.aXYSYCVY, ((SFMiYa) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "Url(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.scanner.usecase.U080F$RFQ3AA8$U080F, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1098U080F extends RFQ3AA8 {
            public final String aXYSYCVY;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1098U080F(String qrData) {
                super(qrData, null);
                Intrinsics.checkNotNullParameter(qrData, "qrData");
                this.aXYSYCVY = qrData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1098U080F) && Intrinsics.areEqual(this.aXYSYCVY, ((C1098U080F) obj).aXYSYCVY);
            }

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "WhitelistedURISchema(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class VVpVRy extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "UPI(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PaytmSmartLinkUrl(qrData=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends RFQ3AA8 {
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

            public int hashCode() {
                return this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "PaytmDeeplink(qrData=" + this.aXYSYCVY + ")";
            }
        }

        public /* synthetic */ RFQ3AA8(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public RFQ3AA8(String str) {
            super(str, null);
        }
    }

    public /* synthetic */ U080F(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public U080F(String str) {
        this.eszJ2B0a = str;
    }
}
