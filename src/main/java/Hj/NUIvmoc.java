package Hj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Hj.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.zPJpxWz();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: Hj.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.qLLw0g();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Hj.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.dUI84();
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: Hj.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.oZ7qYn();
        }
    });
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: Hj.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.rjljd6i();
        }
    });
    public static final String dUI84 = "bioAuthInviteVpa";
    public static final String oZ7qYn = "bioAuthInviteAccRefID";
    public static final String rjljd6i = "bankRefUrl";
    public static final Lazy zPJpxWz = LazyKt.lazy(new Function0() { // from class: Hj.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NUIvmoc.q1ORKN();
        }
    });
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        SINGLE_BANK(1),
        MULTI_BANK(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int val;

        AAnYcst(int i10) {
            this.val = i10;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final int getVal() {
            return this.val;
        }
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
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        private static final /* synthetic */ EnumEntries $ENTRIES;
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

        private static final /* synthetic */ MY3jR[] $values() {
            return new MY3jR[]{SAVINGS, CURRENT, DEFAULT, NRE, NRO, CREDIT, SOD, UOD, UPILITE};
        }

        static {
            int i10 = p363lp.GU39Hcg.upi_lite;
            UPILITE = new MY3jR(SDKConstants.UPI_LITE_ACCOUNT_TYPE, 8, SDKConstants.UPI_LITE_ACCOUNT_TYPE, i10, i10);
            MY3jR[] mY3jRArr$values = $values();
            $VALUES = mY3jRArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(mY3jRArr$values);
        }

        private MY3jR(String str, int i10, String str2, int i11, int i12) {
            super(str, i10);
            this.type = str2;
            this.accDisplayStringId = i11;
            this.nameDisplayStringId = i12;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public static MY3jR valueOf(String str) {
            return (MY3jR) Enum.valueOf(MY3jR.class, str);
        }

        public static MY3jR[] values() {
            return (MY3jR[]) $VALUES.clone();
        }

        public final int getAccDisplayStringId() {
            return this.accDisplayStringId;
        }

        public final int getNameDisplayStringId() {
            return this.nameDisplayStringId;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        MONEY_TRANSFER(1),
        PAYTM_SIGNUP(2),
        UPI_ONBOARDING(3),
        AUTH_UPI_ONBOARDING(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        RFQ3AA8(int i10) {
            this.value = i10;
        }

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static final String dUI84() {
        return "ACTIVE";
    }

    public static final String oZ7qYn() {
        return "Maximum number of retries exceeded";
    }

    public static final String q1ORKN() {
        return "upiBioAuthMax";
    }

    public static final String qLLw0g() {
        return "true";
    }

    public static final String rjljd6i() {
        return SDKConstants.PG_BIO_AUTH_REF;
    }

    public static final String zPJpxWz() {
        return SDKConstants.FALSE;
    }

    public final String jAM6dcNA() {
        return oZ7qYn;
    }

    public final String mTWLV() {
        return (String) aXYSYCVY.getValue();
    }

    public final String n84TFkA9() {
        return (String) zPJpxWz.getValue();
    }

    public final String oyaOvpOs() {
        return (String) eLbhX59K.getValue();
    }

    public final String rJCQt16() {
        return rjljd6i;
    }

    public final String rtsRj() {
        return dUI84;
    }

    public final String uTIfLNK0() {
        return (String) zDWsfFRp.getValue();
    }

    public final String uYRSwDm() {
        return (String) osx7Pl0E.getValue();
    }

    public final MY3jR yxejkub(String accType) {
        Intrinsics.checkNotNullParameter(accType, "accType");
        for (MY3jR mY3jR : MY3jR.values()) {
            if (Intrinsics.areEqual(mY3jR.name(), accType)) {
                return MY3jR.valueOf(accType);
            }
        }
        return MY3jR.DEFAULT;
    }
}
