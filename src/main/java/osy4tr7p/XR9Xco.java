package osy4tr7p;

import android.util.SparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XR9Xco {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum AAnYcst {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);

        private static final SparseArray<AAnYcst> valueMap;
        private final int value;

        AAnYcst(int i10) {
            this.value = i10;
        }

        public static AAnYcst forNumber(int i10) {
            return valueMap.get(i10);
        }

        public int getValue() {
            return this.value;
        }

        static {
            AAnYcst aAnYcst = UNKNOWN_MOBILE_SUBTYPE;
            AAnYcst aAnYcst2 = GPRS;
            AAnYcst aAnYcst3 = EDGE;
            AAnYcst aAnYcst4 = UMTS;
            AAnYcst aAnYcst5 = CDMA;
            AAnYcst aAnYcst6 = EVDO_0;
            AAnYcst aAnYcst7 = EVDO_A;
            AAnYcst aAnYcst8 = RTT;
            AAnYcst aAnYcst9 = HSDPA;
            AAnYcst aAnYcst10 = HSUPA;
            AAnYcst aAnYcst11 = HSPA;
            AAnYcst aAnYcst12 = IDEN;
            AAnYcst aAnYcst13 = EVDO_B;
            AAnYcst aAnYcst14 = LTE;
            AAnYcst aAnYcst15 = EHRPD;
            AAnYcst aAnYcst16 = HSPAP;
            AAnYcst aAnYcst17 = GSM;
            AAnYcst aAnYcst18 = TD_SCDMA;
            AAnYcst aAnYcst19 = IWLAN;
            AAnYcst aAnYcst20 = LTE_CA;
            SparseArray<AAnYcst> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, aAnYcst);
            sparseArray.put(1, aAnYcst2);
            sparseArray.put(2, aAnYcst3);
            sparseArray.put(3, aAnYcst4);
            sparseArray.put(4, aAnYcst5);
            sparseArray.put(5, aAnYcst6);
            sparseArray.put(6, aAnYcst7);
            sparseArray.put(7, aAnYcst8);
            sparseArray.put(8, aAnYcst9);
            sparseArray.put(9, aAnYcst10);
            sparseArray.put(10, aAnYcst11);
            sparseArray.put(11, aAnYcst12);
            sparseArray.put(12, aAnYcst13);
            sparseArray.put(13, aAnYcst14);
            sparseArray.put(14, aAnYcst15);
            sparseArray.put(15, aAnYcst16);
            sparseArray.put(16, aAnYcst17);
            sparseArray.put(17, aAnYcst18);
            sparseArray.put(18, aAnYcst19);
            sparseArray.put(19, aAnYcst20);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public abstract MY3jR aXYSYCVY(AAnYcst aAnYcst);

        public abstract MY3jR eLbhX59K(RFQ3AA8 rfq3aa8);

        public abstract XR9Xco eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17),
        NONE(-1);

        private static final SparseArray<RFQ3AA8> valueMap;
        private final int value;

        static {
            RFQ3AA8 rfq3aa8 = MOBILE;
            RFQ3AA8 rfq3aa9 = WIFI;
            RFQ3AA8 rfq3aa10 = MOBILE_MMS;
            RFQ3AA8 rfq3aa11 = MOBILE_SUPL;
            RFQ3AA8 rfq3aa12 = MOBILE_DUN;
            RFQ3AA8 rfq3aa13 = MOBILE_HIPRI;
            RFQ3AA8 rfq3aa14 = WIMAX;
            RFQ3AA8 rfq3aa15 = BLUETOOTH;
            RFQ3AA8 rfq3aa16 = DUMMY;
            RFQ3AA8 rfq3aa17 = ETHERNET;
            RFQ3AA8 rfq3aa18 = MOBILE_FOTA;
            RFQ3AA8 rfq3aa19 = MOBILE_IMS;
            RFQ3AA8 rfq3aa20 = MOBILE_CBS;
            RFQ3AA8 rfq3aa21 = WIFI_P2P;
            RFQ3AA8 rfq3aa22 = MOBILE_IA;
            RFQ3AA8 rfq3aa23 = MOBILE_EMERGENCY;
            RFQ3AA8 rfq3aa24 = PROXY;
            RFQ3AA8 rfq3aa25 = VPN;
            RFQ3AA8 rfq3aa26 = NONE;
            SparseArray<RFQ3AA8> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, rfq3aa8);
            sparseArray.put(1, rfq3aa9);
            sparseArray.put(2, rfq3aa10);
            sparseArray.put(3, rfq3aa11);
            sparseArray.put(4, rfq3aa12);
            sparseArray.put(5, rfq3aa13);
            sparseArray.put(6, rfq3aa14);
            sparseArray.put(7, rfq3aa15);
            sparseArray.put(8, rfq3aa16);
            sparseArray.put(9, rfq3aa17);
            sparseArray.put(10, rfq3aa18);
            sparseArray.put(11, rfq3aa19);
            sparseArray.put(12, rfq3aa20);
            sparseArray.put(13, rfq3aa21);
            sparseArray.put(14, rfq3aa22);
            sparseArray.put(15, rfq3aa23);
            sparseArray.put(16, rfq3aa24);
            sparseArray.put(17, rfq3aa25);
            sparseArray.put(-1, rfq3aa26);
        }

        RFQ3AA8(int i10) {
            this.value = i10;
        }

        public static RFQ3AA8 forNumber(int i10) {
            return valueMap.get(i10);
        }

        public int getValue() {
            return this.value;
        }
    }

    public static MY3jR eszJ2B0a() {
        return new VVpVRy.AAnYcst();
    }

    public abstract AAnYcst aXYSYCVY();

    public abstract RFQ3AA8 eLbhX59K();
}
