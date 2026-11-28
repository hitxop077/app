package Hj;

import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AXWzg4r {
    public static String aXYSYCVY = "com.facebook.orca";
    public static String eLbhX59K = "com.twitter.android";
    public static String eszJ2B0a = "com.facebook.katana";
    public static String ivfTYNl = "selected_acc_ref_id";
    public static String osx7Pl0E = "UPI_CC";
    public static String zDWsfFRp = "com.whatsapp";

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        DEBIT(Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_DEBIT),
        CREDIT(LwAUqfUpxBRxY.cHdg);

        private final String type;

        AAnYcst(String str) {
            this.type = str;
        }

        public String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        EMPTY_VPA,
        MAX_LENGTH_BREACH,
        ALPHANUMERIC_ERROR,
        INVALID_CHARS
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UPILITE' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        private static final /* synthetic */ MY3jR[] $VALUES;
        public static final MY3jR UPILITE;
        private final int accDisplayStringId;
        private final int nameDisplayStringId;
        private final String type;
        public static final MY3jR SAVINGS = new MY3jR(SDKConstants.SAVINGS, 0, SDKConstants.SAVINGS, p363lp.GU39Hcg.upi_savings_account_type_placeholder, p363lp.GU39Hcg.upi_savings_account_name);
        public static final MY3jR CURRENT = new MY3jR(SDKConstants.CURRENT, 1, SDKConstants.CURRENT, p363lp.GU39Hcg.upi_current_account_type_placeholder, p363lp.GU39Hcg.upi_current_account_name);
        public static final MY3jR DEFAULT = new MY3jR(p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, 2, "Default", p363lp.GU39Hcg.upi_default_account_type_placeholder, p363lp.GU39Hcg.upi_default_account_name);
        public static final MY3jR NRE = new MY3jR("NRE", 3, "NRE", p363lp.GU39Hcg.upi_nre_account_type_placeholder, p363lp.GU39Hcg.upi_nre_account_name);
        public static final MY3jR NRO = new MY3jR("NRO", 4, "NRO", p363lp.GU39Hcg.upi_nro_account_type_placeholder, p363lp.GU39Hcg.upi_nro_account_name);
        public static final MY3jR CREDIT = new MY3jR("CREDIT", 5, "CREDIT", p363lp.GU39Hcg.upi_credit_account_type_placeholder, p363lp.GU39Hcg.upi_credit_account_name);
        public static final MY3jR SOD = new MY3jR("SOD", 6, "SOD", p363lp.GU39Hcg.upi_sod_account_type_placeholder, p363lp.GU39Hcg.upi_sod_account_name);
        public static final MY3jR UOD = new MY3jR("UOD", 7, "UOD", p363lp.GU39Hcg.upi_uod_account_type_placeholder, p363lp.GU39Hcg.upi_uod_account_name);

        private static /* synthetic */ MY3jR[] $values() {
            return new MY3jR[]{SAVINGS, CURRENT, DEFAULT, NRE, NRO, CREDIT, SOD, UOD, UPILITE};
        }

        static {
            int i10 = p363lp.GU39Hcg.upi_lite;
            UPILITE = new MY3jR(SDKConstants.UPI_LITE_ACCOUNT_TYPE, 8, SDKConstants.UPI_LITE_ACCOUNT_TYPE, i10, i10);
            $VALUES = $values();
        }

        private MY3jR(String str, int i10, String str2, int i11, int i12) {
            super(str, i10);
            this.type = str2;
            this.accDisplayStringId = i11;
            this.nameDisplayStringId = i12;
        }

        public static MY3jR valueOf(String str) {
            return (MY3jR) Enum.valueOf(MY3jR.class, str);
        }

        public static MY3jR[] values() {
            return (MY3jR[]) $VALUES.clone();
        }

        public int getAccDisplayStringId() {
            return this.accDisplayStringId;
        }

        public int getNameDisplayStringId() {
            return this.nameDisplayStringId;
        }

        public String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        MONEY_TRANSFER(1),
        PAYTM_SIGNUP(2),
        UPI_ONBOARDING(3),
        AUTH_UPI_ONBOARDING(4);

        private final int getVal;

        RFQ3AA8(int i10) {
            this.getVal = i10;
        }

        public int getVal() {
            return this.getVal;
        }
    }

    public static MY3jR eszJ2B0a(String str) {
        for (MY3jR mY3jR : MY3jR.values()) {
            if (mY3jR.name().equals(str)) {
                return MY3jR.valueOf(str);
            }
        }
        return MY3jR.DEFAULT;
    }
}
